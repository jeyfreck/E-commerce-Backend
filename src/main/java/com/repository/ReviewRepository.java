package com.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.model.Product;
import com.model.Review;
import com.model.User;

public interface  ReviewRepository extends JpaRepository<Review, Long> {

List<Review> findByProduct(Product product);
Optional<Review> findByProductAndUser(Product product, User user);
}
