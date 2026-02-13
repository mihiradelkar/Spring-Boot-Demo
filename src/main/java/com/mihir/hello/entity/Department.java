package com.mihir.hello.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long departmentId;
    @NotBlank(message = "Department name is mandatory")
    private String departmentName;
    @NotBlank private String departmentAddress;
    @Length(max = 4, min = 3, message = "Department code should be between 3 and 4 characters")
    private String departmentCode;
}
