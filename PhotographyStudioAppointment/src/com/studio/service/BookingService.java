package com.studio.service;

import com.studio.bean.Booking;
import com.studio.dao.*;
import com.studio.util.*;

import java.sql.Connection;
import java.util.Date;
import java.util.List;

public class BookingService {

    BookingDAO bookingDAO = new BookingDAO();
    CustomerDAO customerDAO = new CustomerDAO();

    public boolean createBooking(String customerID, Date shootDate,
                                 String startTime, String endTime,
                                 String packageType) throws Exception {

        if (customerID == null || customerID.trim().isEmpty())
            throw new ValidationException();

        if (startTime.compareTo(endTime) >= 0)
            throw new ValidationException();

        Connection con = DBUtil.getDBConnection();

        try {
            if (customerDAO.findCustomer(customerID, con) == null)
                return false;

            List<Booking> bookings =
                    bookingDAO.findBookingsForDate(shootDate, con);

            for (Booking b : bookings) {
                if (b.getStatus().equals("BOOKED")
                        && startTime.compareTo(b.getEndTime()) < 0
                        && endTime.compareTo(b.getStartTime()) > 0) {
                    throw new SlotAlreadyBookedException();
                }
            }

            Booking booking = new Booking();
            booking.setBookingID(bookingDAO.generateBookingID(con));
            booking.setCustomerID(customerID);
            booking.setShootDate(shootDate);
            booking.setStartTime(startTime);
            booking.setEndTime(endTime);
            booking.setPackageType(packageType);
            booking.setStatus("BOOKED");

            bookingDAO.recordBooking(booking, con);

            con.commit();
            return true;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.close();
        }
    }

    public boolean cancelBooking(int bookingID) throws Exception {

        if (bookingID <= 0)
            throw new ValidationException();

        Connection con = DBUtil.getDBConnection();

        try {
            boolean r = bookingDAO.updateBookingStatus(
                    bookingID, "CANCELLED", con);

            con.commit();
            return r;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.close();
        }
    }
}
