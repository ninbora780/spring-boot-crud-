package org.istad.m2restapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.istad.m2restapi.repository.CategoryRepository;
import org.istad.m2restapi.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    @Override
    public void updateCategoryIcon(Integer id, String icon) {
        if (!categoryRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found");
    }
        categoryRepository.updateCategoryIcon(id, icon);
   }
}
