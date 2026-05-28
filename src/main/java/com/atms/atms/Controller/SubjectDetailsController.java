package com.atms.atms.Controller;


import com.atms.atms.DTO.SubjectDTO;
import com.atms.atms.Service.TeacherDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class SubjectDetailsController {
    @Autowired
    private TeacherDetails teacherDetails;

    @PostMapping("/addSubject")
    public ResponseEntity<?> addSubject(@RequestBody SubjectDTO subjectDTO, Authentication authentication) {
        try {
            teacherDetails.enterDetails(subjectDTO, authentication);
            return ResponseEntity.ok().body("Subject Added Successfully");
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
