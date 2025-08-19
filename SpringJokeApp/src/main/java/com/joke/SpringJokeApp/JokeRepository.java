package com.joke.SpringJokeApp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JokeRepository extends JpaRepository<JokeEntity, Long> {
    
    // Find jokes by category
    List<JokeEntity> findByCategory(String category);
    
    // Find jokes by language
    List<JokeEntity> findByLang(String lang);
    
    // Optional: Find jokes by type (single/twopart)
    List<JokeEntity> findByType(String type);
}
