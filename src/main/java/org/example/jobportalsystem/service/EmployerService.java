package org.example.jobportalsystem.service;

import lombok.RequiredArgsConstructor;
import org.example.jobportalsystem.dto.request.EmployerRequest;
import org.example.jobportalsystem.dto.response.EmployerResponse;
import org.example.jobportalsystem.entity.Employer;
import org.example.jobportalsystem.mapper.EmployerMapper;
import org.example.jobportalsystem.repository.EmployerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployerService {

    private final EmployerRepository employerRepository;
    private final EmployerMapper employerMapper;

    public EmployerResponse create(EmployerRequest request) {
        Employer employer = employerMapper.toEntity(request);
        return employerMapper.toResponse(employerRepository.save(employer));
    }

    public EmployerResponse getById(Long id) {
        Employer employer = employerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        return employerMapper.toResponse(employer);
    }

    public List<EmployerResponse> getAll() {
        return employerRepository.findAll()
                .stream()
                .map(employerMapper::toResponse)
                .collect(Collectors.toList());
    }

    public EmployerResponse update(Long id, EmployerRequest request) {
        Employer employer = employerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        employer.setName(request.getName());
        return employerMapper.toResponse(employerRepository.save(employer));
    }

    public void delete(Long id) {
        if (!employerRepository.existsById(id)) {
            throw new RuntimeException("Employer not found");
        }
        employerRepository.deleteById(id);
    }
}
