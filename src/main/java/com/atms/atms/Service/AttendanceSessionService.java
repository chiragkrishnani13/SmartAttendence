package com.atms.atms.Service;

import com.atms.atms.DTO.AttendanceSessionDTO;
import com.atms.atms.Entities.AttendanceSession;
import com.atms.atms.Entities.SubjectDetails;
import com.atms.atms.Entities.User;
import com.atms.atms.Repository.AttendanceSessionRepository;
import com.atms.atms.Repository.SubjectRepository;
import com.atms.atms.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class AttendanceSessionService {
    @Autowired
    private AttendanceSessionRepository attendanceSessionRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    public void createSession(Authentication authentication, AttendanceSessionDTO attendanceSessionDTO){
        User user=userRepository.findByEmailId(authentication.getName());
        SubjectDetails subjectDetails=subjectRepository
                .findById(attendanceSessionDTO.getSubjectId())
                .orElseThrow(()->new RuntimeException("subject not found"));
        AttendanceSession attendanceSession=new AttendanceSession();
        attendanceSession.setTeacher(user);

        attendanceSession.setSubjectDetails(subjectDetails);

        attendanceSession.setGeneratedAt(LocalDateTime.now());
        attendanceSession.setExpiresAt(
                LocalDateTime.now().plusMinutes(1)
        );
        attendanceSession.setActive_yn(1);
        attendanceSession.setQrToken(
                UUID.randomUUID().toString()
        );
        attendanceSessionRepository.save(attendanceSession);


    }

}
