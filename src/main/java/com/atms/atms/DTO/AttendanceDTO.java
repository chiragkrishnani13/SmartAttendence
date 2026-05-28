package com.atms.atms.DTO;

import com.atms.atms.ENUM.Status;
import com.atms.atms.Entities.AttendanceSession;
import com.atms.atms.Entities.SubjectDetails;
import com.atms.atms.Entities.User;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AttendanceDTO {

    private Long attendanceId;
    private User student;
    private AttendanceSession attendanceSession;
    private SubjectDetails subjectDetails;
    private LocalDateTime timestamp;
    private Status status;


}
