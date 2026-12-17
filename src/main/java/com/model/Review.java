package com.model;

import com.audit.Auditable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Review extends Auditable{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne
private Product product;

@ManyToOne
private User user;

private int rating;
private String comment;
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public Product getProduct() {
    return product;
}
public void setProduct(Product product) {
    this.product = product;
}
public User getUser() {
    return user;
}
public void setUser(User user) {
    this.user = user;
}
public int getRating() {
    return rating;
}
public void setRating(int rating) {
    this.rating = rating;
}
public String getComment() {
    return comment;
}
public void setComment(String comment) {
    this.comment = comment;
}

}
