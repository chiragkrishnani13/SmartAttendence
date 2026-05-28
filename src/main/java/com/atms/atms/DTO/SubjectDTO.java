package com.atms.atms.DTO;

import com.atms.atms.ENUM.Department;
import com.atms.atms.Entities.User;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class SubjectDTO {
    private String subjectName;
    private String subjectCode;
    private Department department;
    private User teacher;
    private Integer semester;

}
