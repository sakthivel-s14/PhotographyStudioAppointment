package com.studio.app;
import com.studio.service.BookingService;
import com.studio.util.SlotAlreadyBookedException;
import com.studio.util.ValidationException;
import java.util.Date;
import java.util.Scanner;
public class StudioMain {
    public static void main(String[] args) {
        BookingService bookingService = new BookingService();
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("\nCreating new booking...");
            boolean bookingResult = bookingService.createBooking(
                    "CUST1002",          
                    new Date(),      
                    "16:00",             
                    "18:00",            
                    "WEDDING"            
            );
            if (bookingResult)
                System.out.println("BOOKING SUCCESS");
            else
                System.out.println("BOOKING FAILED");
        } catch (SlotAlreadyBookedException e) {
            System.out.println("SLOT ERROR : " + e);
        } catch (ValidationException e) {
            System.out.println("VALIDATION ERROR : " + e);
        } catch (Exception e) {
            System.out.println("SYSTEM ERROR");
            e.printStackTrace();
        }
        try {
            System.out.println("\nCancelling booking...");
            boolean cancelResult = bookingService.cancelBooking(510004); 
            if (cancelResult)
                System.out.println("CANCEL SUCCESS");
            else
                System.out.println("CANCEL FAILED");
        } catch (ValidationException e) {
            System.out.println("VALIDATION ERROR : " + e);
        } catch (Exception e) {
            System.out.println("SYSTEM ERROR");
            e.printStackTrace();
        }
        sc.close();
    }
}
