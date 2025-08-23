package com.ticket_package.ticket_project.controller;

import com.ticket_package.ticket_project.model.Screen;
import com.ticket_package.ticket_project.service.ScreenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/screens")
public class ScreenController {
    private final ScreenService screenService;
    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    // Define methods to handle requests related to screens
    @GetMapping
    public List<Screen> getAllScreens() {
        return screenService.getAllScreens();}

    @GetMapping("/{id}")
    public Screen getScreenByScreenId(@PathVariable Long id) {
        return screenService.getScreenById(id);
    }

    @PostMapping
    public Screen createScreen(@RequestBody Screen screen) {
        return screenService.createScreen(screen);
    }

    @PutMapping("/{id}")
    public Screen updateScreen(@PathVariable Long id, @RequestBody Screen updatedScreen) {
        updatedScreen.setId(id);
        return screenService.updateScreen(id, updatedScreen);
    }

    @DeleteMapping("/{id}")
    public void deleteScreen(@PathVariable Long id) {
        screenService.deleteScreen(id);}
}

