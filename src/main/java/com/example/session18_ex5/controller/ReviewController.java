package com.example.session18_ex5.controller;

import com.example.session18_ex5.dto.ReviewRequest;
import com.example.session18_ex5.model.Review;
import com.example.session18_ex5.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/reviews")
    public ResponseEntity<?> addReview(@AuthenticationPrincipal UserDetails userDetails, @RequestBody ReviewRequest request) {
        try {
            Review review = reviewService.addReview(userDetails.getUsername(), request.getProductId(), request.getRating(), request.getComment());
            return ResponseEntity.ok(review);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/products/{id}/reviews")
    public ResponseEntity<List<Review>> getReviews(@PathVariable Long id) {
        List<Review> reviews = reviewService.getReviewsForProduct(id);
        return ResponseEntity.ok(reviews);
    }
}

