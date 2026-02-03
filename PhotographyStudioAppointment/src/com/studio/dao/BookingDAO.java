package com.studio.dao;

import com.studio.bean.Booking;
import java.sql.*;
import java.util.*;

public class BookingDAO {

    public int generateBookingID(Connection con) throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
                "SELECT NVL(MAX(BOOKING_ID),510000)+1 FROM BOOKING_TBL");
        rs.next();
        return rs.getInt(1);
    }

    public boolean recordBooking(Booking b, Connection con) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO BOOKING_TBL VALUES (?,?,?,?,?,?,?)");

        ps.setInt(1, b.getBookingID());
        ps.setString(2, b.getCustomerID());
        ps.setDate(3, new java.sql.Date(b.getShootDate().getTime()));
        ps.setString(4, b.getStartTime());
        ps.setString(5, b.getEndTime());
        ps.setString(6, b.getPackageType());
        ps.setString(7, b.getStatus());

        return ps.executeUpdate() > 0;
    }

    public boolean updateBookingStatus(int id, String status, Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "UPDATE BOOKING_TBL SET STATUS=? WHERE BOOKING_ID=?");

        ps.setString(1, status);
        ps.setInt(2, id);

        return ps.executeUpdate() > 0;
    }

    public List<Booking> findBookingsForDate(java.util.Date d, Connection con)
            throws Exception {

        List<Booking> list = new ArrayList<>();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM BOOKING_TBL WHERE SHOOT_DATE=?");

        ps.setDate(1, new java.sql.Date(d.getTime()));
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Booking b = new Booking();
            b.setBookingID(rs.getInt(1));
            b.setStartTime(rs.getString(4));
            b.setEndTime(rs.getString(5));
            b.setStatus(rs.getString(7));
            list.add(b);
        }
        return list;
    }
}
