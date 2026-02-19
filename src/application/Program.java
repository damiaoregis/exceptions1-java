package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Reservation;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            System.out.println("Room Number: ");
            int roomNumber = sc.nextInt();

            System.out.println("Check-in date (dd/MM/yyyy): ");
            String checkInStr = sc.next();
            System.out.println("Check-out date (dd/MM/yyyy): ");
            String checkOutStr = sc.next();

            LocalDate checkIn = LocalDate.parse(checkInStr, fmt);
            LocalDate checkOut = LocalDate.parse(checkOutStr, fmt);

            Reservation reservation = new Reservation(roomNumber, checkIn, checkOut);
            System.out.println("Reservation: " + reservation);

            System.out.println();
            System.out.println("Enter data to update the reservation:");
            System.out.println("Check-in date (dd/MM/yyyy): ");
            checkInStr = sc.next();
            System.out.println("Check-out date (dd/MM/yyyy): ");
            checkOutStr = sc.next();

            checkIn = LocalDate.parse(checkInStr, fmt);
            checkOut = LocalDate.parse(checkOutStr, fmt);

            reservation.updateDates(checkIn, checkOut);

            System.out.println("Updated Reservation: " + reservation);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format");
        } 
        catch (model.excepitions.DomainException e) {
            System.out.println("Error in reservation: " + e.getMessage());
        }
        
        sc.close();
    }
}
