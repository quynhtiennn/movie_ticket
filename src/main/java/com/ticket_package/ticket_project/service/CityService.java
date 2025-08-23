package com.ticket_package.ticket_project.service;

import com.ticket_package.ticket_project.model.Cinema;
import com.ticket_package.ticket_project.model.City;
import com.ticket_package.ticket_project.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    public City getCityById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));
    }

    public City createCity(City city) {
        return cityRepository.save(city);
    }

    public City updateCity(Long id, City city) {
        City existingCity = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));

        for (Cinema cinema : existingCity.getCinemas()) {
            cinema.setCity(city);
        }
        existingCity.setName(city.getName());
        existingCity.setCinemas(city.getCinemas());
        return cityRepository.save(existingCity);
    }

    public void deleteCity(Long id) {
        cityRepository.deleteById(id);
    }
}