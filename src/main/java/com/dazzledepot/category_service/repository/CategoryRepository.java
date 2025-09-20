package com.dazzledepot.category_service.repository;

import com.dazzledepot.category_service.model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoryRepository extends MongoRepository<Category, String> {
}