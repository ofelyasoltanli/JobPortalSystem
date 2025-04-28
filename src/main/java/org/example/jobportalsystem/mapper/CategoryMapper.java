package org.example.jobportalsystem.mapper;

import org.example.jobportalsystem.dto.request.CategoryRequest;
import org.example.jobportalsystem.dto.response.CategoryResponse;
import org.example.jobportalsystem.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "vacancies",ignore = true)
    Category toEntity(CategoryRequest categoryRequest);

    CategoryResponse toResponse(Category category);
}
