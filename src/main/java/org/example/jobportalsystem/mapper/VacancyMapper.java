package org.example.jobportalsystem.mapper;

import org.example.jobportalsystem.dto.request.VacancyRequest;
import org.example.jobportalsystem.dto.response.VacancyResponse;
import org.example.jobportalsystem.entity.Vacancy;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface VacancyMapper {

    // VacancyRequest -> Vacancy
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true) // manually set later
    @Mapping(target = "employer", ignore = true) // manually set later
    Vacancy toEntity(VacancyRequest request);

    // Vacancy -> VacancyResponse
    @Mapping(source = "category.categoryName", target = "categoryName")
    @Mapping(source = "employer.name", target = "employerName")
    VacancyResponse toResponse(Vacancy vacancy);

    // Update existing Vacancy entity from request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "employer", ignore = true)
    void updateEntity(@MappingTarget Vacancy vacancy, VacancyRequest request);
}

