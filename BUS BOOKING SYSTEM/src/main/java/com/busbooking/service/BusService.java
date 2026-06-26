package com.busbooking.service;

import com.busbooking.entity.Bus;
import com.busbooking.repository.BusRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public List<Bus> searchBuses(String from, String to) {
        return busRepository.findByFromCityAndToCity(from, to);
    }

    public Bus addBus(Bus bus) {
        return busRepository.save(bus);
    }
}
