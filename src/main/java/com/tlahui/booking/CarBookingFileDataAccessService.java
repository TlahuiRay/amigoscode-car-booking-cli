package com.tlahui.booking;

import com.tlahui.car.Car;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CarBookingFileDataAccessService implements ICarBookingDAO {
    private static final Path FILE_PATH = Path.of("src","main","java","com","tlahui","bookings.ser");

    @Override
    public List<CarBooking>  getCarBookings() {
        List<CarBooking> bookings = new ArrayList<>();

        try(FileInputStream fileInputStream = new FileInputStream(FILE_PATH.toFile());
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {
            while (true) {
                bookings.add((CarBooking) objectInputStream.readObject());
            }
        } catch (EOFException e) {
            //End of File
        } catch (FileNotFoundException e) {
            System.err.println("Bookings file was not found");
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error reading file", e);
        }
        return bookings;
    }

    @Override
    public void createBooking(CarBooking booking) {
        List<CarBooking> bookings = getCarBookings();

        try(FileOutputStream fileOutputStream = new FileOutputStream(FILE_PATH.toFile());
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {
            for (CarBooking carBooking : bookings)
                objectOutputStream.writeObject(carBooking);
            objectOutputStream.writeObject(booking); //We add the new booking at the end
        } catch (IOException e) {
            System.err.println("Error reading bookings file");
        }
    }

    @Override
    public boolean deleteBooking(CarBooking carBooking) {
        List<CarBooking> bookings = getCarBookings();

        try (FileOutputStream fileOutputStream = new FileOutputStream(FILE_PATH.toFile());
             ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {

            for (CarBooking booking : bookings) {
                if (booking != null && booking.equals(carBooking)) {
                    continue;
                }
                objectOutputStream.writeObject(booking);
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting booking ");
            return false;
        }
    }

    @Override
    public List<CarBooking>  getBookingByUser(UUID selectedUserID) {
        List<CarBooking> bookings = new ArrayList<>();
        getCarBookings()
                .stream()
                .filter(c -> c.getUser().getId().equals(selectedUserID))
                .forEach(bookings::add);
        return bookings;
    }

    @Override
    public List<Car> getAllBookedCars() {
        List<Car> bookedCars = new ArrayList<>();
        getCarBookings()
                .stream()
                .map(CarBooking::getCar)
                .forEach(bookedCars::add);

        return bookedCars;
    }
}
