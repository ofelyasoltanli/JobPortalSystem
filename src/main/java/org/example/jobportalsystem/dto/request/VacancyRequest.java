package org.example.jobportalsystem.dto.request;


import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class VacancyRequest {
     String name;
     String description;
     String startDate;
     String endDate;
     String email;
     Long categoryId;
     Long employerId;
}
