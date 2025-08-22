package com.ticket_package.ticket_project.repository;

import com.ticket_package.ticket_project.model.Cinema;
import com.ticket_package.ticket_project.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
}