package com.ticket_package.ticket_project.repository;

import com.ticket_package.ticket_project.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScreenRepository extends JpaRepository<Screen, Long> {
}