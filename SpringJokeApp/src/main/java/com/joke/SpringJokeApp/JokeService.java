package com.joke.SpringJokeApp;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class JokeService {

    private final RestTemplate restTemplate;
    private final JokeRepository jokeRepository;

    public JokeService(RestTemplate restTemplate, JokeRepository jokeRepository) {
        this.restTemplate = restTemplate;
        this.jokeRepository = jokeRepository;
    }

    public JokeEntity fetchAndSaveJoke() {
        String url = "https://v2.jokeapi.dev/joke/Any";
        JokeResponse response = restTemplate.getForObject(url, JokeResponse.class);

        if (response == null || response.isError()) {
            throw new RuntimeException("Failed to fetch joke.");
        }

        JokeEntity joke = new JokeEntity();
        joke.setCategory(response.getCategory());
        joke.setType(response.getType());
        joke.setJoke(response.getJoke());
        joke.setSetup(response.getSetup());
        joke.setDelivery(response.getDelivery());

        if (response.getFlags() != null) {
            joke.setReligious(response.getFlags().isReligious());
            joke.setPolitical(response.getFlags().isPolitical());
        }

        joke.setSafe(response.isSafe());
        joke.setLang(response.getLang());

        return jokeRepository.save(joke);
    }

    public List<JokeEntity> findByType(String type) {
        return jokeRepository.findByType(type);
    }
}
