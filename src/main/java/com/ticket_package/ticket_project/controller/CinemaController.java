package com.ticket_package.ticket_project.controller;

import com.ticket_package.ticket_project.model.Cinema;
import com.ticket_package.ticket_project.service.CinemaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cinemas")
public class CinemaController {
    private final CinemaService cinemaService;
    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    // Define methods to handle requests related to cinemas
    @GetMapping
    public List<Cinema> getAllCinemas() {
        return cinemaService.getAllCinemas();}

    @GetMapping("/{id}")
    public Cinema getCinemaByCinemaId(@PathVariable Long id) {
        return cinemaService.getCinemaById(id);
    }

    @PostMapping
    public Cinema createCinema(@RequestBody Cinema cinema) {
        return cinemaService.createCinema(cinema);
    }

    @PutMapping("/{id}")
    public Cinema updateCinema(@PathVariable Long id, @RequestBody Cinema updatedCinema) {
        updatedCinema.setId(id);
        return cinemaService.updateCinema(id, updatedCinema);
    }

    @DeleteMapping("/{id}")
    public void deleteCinema(@PathVariable Long id) {
        cinemaService.deleteCinema(id);}
}

