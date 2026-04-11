package org.example.jobportalsystem.repository;

import org.example.jobportalsystem.entity.Application;
import org.example.jobportalsystem.entity.User;
import org.example.jobportalsystem.entity.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    boolean existsByUserAndVacancy(User user, Vacancy vacancy);
    List<Application> findAllByUser(User user);
}
