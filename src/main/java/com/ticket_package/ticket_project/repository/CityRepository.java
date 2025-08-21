package com.ticket_package.ticket_project.repository;

import com.ticket_package.ticket_project.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {

}