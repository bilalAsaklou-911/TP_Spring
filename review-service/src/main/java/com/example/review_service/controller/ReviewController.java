package com.example.review_service.controller;

import com.example.review_service.model.Review;
import com.example.review_service.repository.ReviewRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController	
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewRepository repository;

    public ReviewController(ReviewRepository repository) {
        this.repository = repository;
    }

    
    @GetMapping
    public List<Review> getAllReviews() {
        return repository.findAll();
    }


    @GetMapping("/product/{productId}")
    public List<Review> getReviewsByProduct(@PathVariable String productId) {
        return repository.findByProductId(productId);
    }


    @PostMapping
    public ResponseEntity<Review> addReview(@Valid @RequestBody Review review) {
        Review saved = repository.save(review);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
