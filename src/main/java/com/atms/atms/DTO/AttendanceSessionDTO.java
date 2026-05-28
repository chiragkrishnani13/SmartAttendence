package com.atms.atms.DTO;


import com.atms.atms.Entities.SubjectDetails;
import com.atms.atms.Entities.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Getter
@Setter
public class AttendanceSessionDTO {
    private Long sessionId;
    private Long subjectId;
    private User teacher;
    private LocalDateTime generatedAt;
    private LocalDateTime expiresAt;
    private String qrToken;
    private Integer active_yn;
}
