package com.joke.SpringJokeApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jokes")
public class JokeController {

    @Autowired
    private JokeService jokeService;

    // Fetch from API and save to DB
    @PostMapping("/fetch")
    public JokeEntity fetchAndSaveJoke() {
        return jokeService.fetchAndSaveJoke();
    }

    // Get jokes by type (e.g., "single", "twopart")
    @GetMapping("/type/{type}")
    public List<JokeEntity> getJokesByType(@PathVariable String type) {
        return jokeService.findByType(type);
    }
}
