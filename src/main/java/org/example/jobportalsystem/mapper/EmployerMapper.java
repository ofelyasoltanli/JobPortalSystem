package org.example.jobportalsystem.mapper;

import org.example.jobportalsystem.dto.request.EmployerRequest;
import org.example.jobportalsystem.dto.response.EmployerResponse;
import org.example.jobportalsystem.entity.Employer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployerMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "vacancies",ignore = true)
    Employer toEntity (EmployerRequest request);

    EmployerResponse toResponse (Employer employer);
}
