package org.example.jobportalsystem.repository;

import org.example.jobportalsystem.entity.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployerRepository extends JpaRepository<Employer, Long> {
}
