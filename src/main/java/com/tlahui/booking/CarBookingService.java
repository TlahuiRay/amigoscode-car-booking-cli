package com.tlahui.booking;

import com.tlahui.car.Car;

import java.util.List;
import java.util.UUID;

public class CarBookingService {

    private final ICarBookingDAO carBookingService;

    public CarBookingService(ICarBookingDAO carBookingService) {
        this.carBookingService = carBookingService;
    }

    public List<CarBooking>  getAllBookings(){
        return carBookingService.getCarBookings();
    }

    public void bookACar(CarBooking booking){
        carBookingService.createBooking(booking);
    }

    public CarBooking getCarBookingByID(UUID id){
        return carBookingService.getCarBookings()
                .stream()
                .filter(c -> c.getBookingId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void deleteBooking(CarBooking carBooking){
        carBookingService.deleteBooking(carBooking);
    }

    public List<CarBooking>  getCarBookingByUser(UUID selectedUserID) {
        return carBookingService.getBookingByUser(selectedUserID);
    }

    public List<Car> getAllBookedCars() {
        return carBookingService.getAllBookedCars();
    }
}
