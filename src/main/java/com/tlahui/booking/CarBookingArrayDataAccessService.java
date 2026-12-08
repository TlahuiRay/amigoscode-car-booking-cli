package com.tlahui.booking;

import com.tlahui.car.Car;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CarBookingArrayDataAccessService implements ICarBookingDAO {
    private static List<CarBooking> bookings = new ArrayList<>();

    @Override
    public List<CarBooking>  getCarBookings() {
        return bookings;
    }

    @Override
    public void createBooking(CarBooking booking) {
        bookings.add(booking);
    }

    @Override
    public boolean deleteBooking(CarBooking carBooking) {
        if(bookings.remove(carBooking))
            return true;
        return false;
    }

    @Override
    public List<CarBooking>  getBookingByUser(UUID selectedUserID) {
        return bookings
                .stream()
                .filter(b -> b.getUser().getId().equals(selectedUserID))
                .toList();

    }

    @Override
    public List<Car> getAllBookedCars() {
        return bookings
                .stream()
                .map(CarBooking::getCar)
                .toList();

    }
}