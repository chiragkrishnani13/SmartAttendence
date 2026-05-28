package com.atms.atms.Service;


import com.atms.atms.DTO.AttendanceDTO;
import com.atms.atms.DTO.AttendanceSessionDTO;
import com.atms.atms.ENUM.Status;
import com.atms.atms.Entities.Attendance;
import com.atms.atms.Entities.AttendanceSession;
import com.atms.atms.Entities.SubjectDetails;
import com.atms.atms.Entities.User;
import com.atms.atms.Repository.AttendanceMarkRepository;
import com.atms.atms.Repository.AttendanceSessionRepository;
import com.atms.atms.Repository.SubjectRepository;
import com.atms.atms.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AttendanceMarkService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    AttendanceSessionRepository attendanceSessionRepository;
    @Autowired
    SubjectRepository subjectRepository;
    @Autowired
    AttendanceMarkRepository attendanceMarkRepository;




    public void markattendance(Authentication authentication,Long sessionId){
        User user=userRepository.findByEmailId(authentication.getName());

        Attendance attendance=new Attendance();
//        attendanceDTO.setAttendanceSession(attendanceSessionDTO);
        AttendanceSession attendanceSession=attendanceSessionRepository.findById(sessionId).
                orElseThrow(()->new RuntimeException("Session is not started yet"));
        attendance.setAttendanceSession(attendanceSession);
        attendance.setStudent(user);


        attendance.setSubjectDetails(attendanceSession.getSubjectDetails());
        attendance.setStatus(Status.PRESENT);
        attendance.setTimestamp(LocalDateTime.now());
        attendanceMarkRepository.save(attendance);


    }

}
