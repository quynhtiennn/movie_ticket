package com.ticket_package.ticket_project.service;

import com.ticket_package.ticket_project.model.Screen;
import com.ticket_package.ticket_project.repository.ScreenRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;

    public ScreenService(ScreenRepository screenRepository) {
        this.screenRepository = screenRepository;
    }

    public List<Screen> getAllScreens() {
        return screenRepository.findAll();
    }

    public Screen getScreenById(Long id) {
        return screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));
    }

    public Screen createScreen(Screen screen) {
        return screenRepository.save(screen);
    }

    public Screen updateScreen(Long id, Screen updatedScreen) {
        Screen existingScreen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        existingScreen.setName(updatedScreen.getName());
        existingScreen.setName(updatedScreen.getName());
        existingScreen.setCapacity(updatedScreen.getCapacity());
        existingScreen.setCinema(updatedScreen.getCinema());

        return screenRepository.save(existingScreen);
    }

    public void deleteScreen(Long id) {
        screenRepository.deleteById(id);
    }
}