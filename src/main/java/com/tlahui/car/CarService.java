package com.tlahui.car;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class CarService {

    private ICarDAO carDAO;

    public CarService(ICarDAO carDAO) {
        this.carDAO = carDAO;
    }

    public List<Car> getAvailableCars(List<Car> bookedCars){
        return carDAO.getCars()
                .stream()
                .filter(car -> !bookedCars.contains(car))
                .collect(Collectors.toList());
    }
    public List<Car> getAvailableElectricCars(List<Car> bookedCars){
        List<Car> availableCars = getAvailableCars(bookedCars);
        return availableCars
                .stream()
                .filter(c -> c.isElectric)
                .toList();
    }

    public Car getCarByID(UUID id){
        return carDAO.getCars().
                stream()
                .filter(c -> c.getId().equals(id)).findFirst()
                .orElse(null);

    }
}
