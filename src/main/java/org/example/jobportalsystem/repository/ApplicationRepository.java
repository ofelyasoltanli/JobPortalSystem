package org.example.jobportalsystem.repository;

import org.example.jobportalsystem.entity.Application;
import org.example.jobportalsystem.entity.User;
import org.example.jobportalsystem.entity.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    boolean existsByUserAndVacancy(User user, Vacancy vacancy);
    List<Application> findAllByUser(User user);
}
