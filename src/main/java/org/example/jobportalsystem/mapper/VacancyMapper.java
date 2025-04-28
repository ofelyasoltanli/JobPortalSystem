package org.example.jobportalsystem.mapper;

import org.example.jobportalsystem.dto.request.VacancyRequest;
import org.example.jobportalsystem.dto.response.VacancyResponse;
import org.example.jobportalsystem.entity.Category;
import org.example.jobportalsystem.entity.Employer;
import org.example.jobportalsystem.entity.Vacancy;
import org.example.jobportalsystem.repo.CategoryRepository;
import org.example.jobportalsystem.repo.EmployerRepository;
import org.springframework.stereotype.Component;

@Component
public class VacancyMapper {

    private CategoryRepository categoryRepository;
    private EmployerRepository employerRepository;

    public VacancyMapper(CategoryRepository categoryRepository, EmployerRepository employerRepository) {
        this.categoryRepository = categoryRepository;
        this.employerRepository = employerRepository;
    }

    //VacancyRequest -> Vacancy
    public Vacancy toEntity(VacancyRequest request) {
        if (request == null) {
            return null;
        }
        Vacancy vacancy = new Vacancy();
        vacancy.setName(request.getName());
        vacancy.setDescription(request.getDescription());
        vacancy.setEndDate(request.getEndDate());
        vacancy.setStartDate(request.getStartDate());
        vacancy.setEmail(request.getEmail());

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            vacancy.setCategory(category);
        }

        if (request.getEmployerId() != null) {
            Employer employer = employerRepository.findById(request.getEmployerId())
                    .orElseThrow(() -> new RuntimeException("Employer not found"));
            vacancy.setEmployer(employer);
        }

        return vacancy;
    }

    public VacancyResponse toResponse(Vacancy vacancy) {
        if (vacancy == null) {
            return null;
        }
        VacancyResponse response = new VacancyResponse();
        response.setId(vacancy.getId());
        response.setName(vacancy.getName());
        response.setDescription(vacancy.getDescription());
        response.setEmail(vacancy.getEmail());
        response.setStartDate(vacancy.getStartDate());
        response.setEndDate(vacancy.getEndDate());

        if (vacancy.getCategory() != null) {
            response.setCategoryName(vacancy.getCategory().getCategoryName());
        }

        if (vacancy.getEmployer() != null) {
            response.setEmployerName(vacancy.getEmployer().getName());
        }
        return response;
    }

    public void updateEntiy(Vacancy vacancy, VacancyRequest request) {
        if (request == null) {
            return;
        }
        vacancy.setName(request.getName());
        vacancy.setEmail(request.getEmail());
        vacancy.setEndDate(request.getEndDate());
        vacancy.setStartDate(request.getStartDate());
        vacancy.setDescription(request.getDescription());

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            vacancy.setCategory(category);
        }

        if (request.getEmployerId() != null) {
            Employer employer = employerRepository.findById(request.getEmployerId())
                    .orElseThrow(() -> new RuntimeException("Employer not found"));
            vacancy.setEmployer(employer);
        }
    }
}
