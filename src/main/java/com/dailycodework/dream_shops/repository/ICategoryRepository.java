package com.dailycodework.dream_shops.repository;

import com.dailycodework.dream_shops.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICategoryRepository extends JpaRepository<Category,Long> {

    Optional<Category> findByName(String name);}
