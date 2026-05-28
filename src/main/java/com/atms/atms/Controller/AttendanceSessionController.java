package com.atms.atms.Controller;

import com.atms.atms.DTO.AttendanceSessionDTO;
import com.atms.atms.Service.AttendanceSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AttendanceSessionController {
    @Autowired
    AttendanceSessionService attendanceSessionService;
    @PostMapping("/createSession")
    public ResponseEntity<?> createSession(Authentication authentication, @RequestBody AttendanceSessionDTO attendanceSessionDTO){
        try{
            attendanceSessionService.createSession(authentication,attendanceSessionDTO);
            return ResponseEntity.ok().body(Map.of("Attendance Session Created","body"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("Some error occured",e));
        }
    }
}
