package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Override
    public void run(String... args) {
        // Load users
        userRepository.save(new User("syedishaq13129"));
        userRepository.save(new User("saraswathy56295"));
        userRepository.save(new User("tanmay12345"));
        userRepository.save(new User("varunesh099987"));
        userRepository.save(new User("meenal88712"));
        
        // Load movies
        movieRepository.save(new Movie("Action Hero", "Action", "action_hero.mp4", "action_hero_thumb.jpg"));
        movieRepository.save(new Movie("Love Story", "Romance", "love_story.mp4", "love_story_thumb.jpg"));
        movieRepository.save(new Movie("Space Odyssey", "Sci-Fi", "space_odyssey.mp4", "space_odyssey_thumb.jpg"));
        movieRepository.save(new Movie("Funny Times", "Comedy", "funny_times.mp4", "funny_times_thumb.jpg"));
    }
}
