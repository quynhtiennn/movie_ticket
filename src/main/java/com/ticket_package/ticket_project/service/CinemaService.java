package com.ticket_package.ticket_project.service;

import com.ticket_package.ticket_project.model.Cinema;
import com.ticket_package.ticket_project.model.City;
import com.ticket_package.ticket_project.model.User;
import com.ticket_package.ticket_project.repository.CinemaRepository;
import com.ticket_package.ticket_project.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {

    private final CinemaRepository cinemaRepository;

    public CinemaService(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }

    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }

    public Cinema getCinemaById(Long id) {
        return cinemaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinema not found"));
    }

    public Cinema createCinema(Cinema cinema) {
        return cinemaRepository.save(cinema);
    }

    public Cinema updateCinema(Long id, Cinema updatedCinema) {
        Cinema existingCinema = cinemaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinema not found"));

        existingCinema.setName(updatedCinema.getName());
        existingCinema.setAddress(updatedCinema.getAddress());
        existingCinema.setCity(updatedCinema.getCity());
        existingCinema.setScreens(updatedCinema.getScreens());

        return cinemaRepository.save(existingCinema);
    }

    public void deleteCinema(Long id) {
        cinemaRepository.deleteById(id);
    }
}