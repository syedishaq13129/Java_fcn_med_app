package com.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;

@Controller
public class MovieController {
    
    @GetMapping("/movies")
    public String movies(Model model) {
        List<Map<String, String>> movies = Arrays.asList(
            Map.of("title", "Action Hero", "file", "action_hero.mp4", "genre", "Action"),
            Map.of("title", "Love Story", "file", "love_story.mp4", "genre", "Romance"),
            Map.of("title", "Space Odyssey", "file", "space_odyssey.mp4", "genre", "Sci-Fi"),
            Map.of("title", "Funny Times", "file", "funny_times.mp4", "genre", "Comedy")
        );
        model.addAttribute("movies", movies);
        return "movies";
    }
}
