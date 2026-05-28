package com.atms.atms.Controller;


import com.atms.atms.DTO.AttendanceDTO;
import com.atms.atms.DTO.AttendanceSessionDTO;
import com.atms.atms.Entities.AttendanceSession;
import com.atms.atms.Service.AttendanceMarkService;
import com.atms.atms.Service.AttendanceSessionService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AttendanceController {
    @Autowired
    AttendanceMarkService attendanceMarkService;
    @PostMapping("/markAttendance/{sessionId}")
    public ResponseEntity<?>markAttendance(Authentication authentication,@PathVariable(name = "sessionId") Long sessionId){
        try{
            attendanceMarkService.markattendance(authentication,sessionId);
            return ResponseEntity.ok().body("Attendance Session Created Successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("Some error occured",e));
        }
    }
}
