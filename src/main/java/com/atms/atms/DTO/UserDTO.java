package com.atms.atms.DTO;

import com.atms.atms.ENUM.Department;
import com.atms.atms.ENUM.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UserDTO {

    // Common Fields

    private String fullName;
    private String emailId;
    private String password;
    private String phone;
    private Department department;
    private Role role;
    // STUDENT ONLY
    private String rollNumber;
    private Integer semester;
    // TEACHER ONLY
    private String employeeId;

}