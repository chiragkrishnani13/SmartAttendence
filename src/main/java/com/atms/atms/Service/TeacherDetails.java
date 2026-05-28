package com.atms.atms.Service;


import com.atms.atms.DTO.SubjectDTO;
import com.atms.atms.Entities.SubjectDetails;
import com.atms.atms.Entities.User;
import com.atms.atms.Repository.SubjectRepository;
import com.atms.atms.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class TeacherDetails {
    @Autowired
    UserRepository userRepository;
    @Autowired
    SubjectRepository teacherRepository;
    public void enterDetails(SubjectDTO subjectDTO, Authentication authentication){
        User user=userRepository.findByEmailId(authentication.getName());
        SubjectDetails sd=new SubjectDetails();
        sd.setSemester(subjectDTO.getSemester());
        sd.setDepartment(subjectDTO.getDepartment());
        sd.setTeacher(user);
        sd.setSubjectName(subjectDTO.getSubjectName());
        sd.setSubjectCode(subjectDTO.getSubjectCode());

        teacherRepository.save(sd);
    }
}
