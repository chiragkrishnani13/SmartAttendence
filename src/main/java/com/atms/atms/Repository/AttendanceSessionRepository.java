package com.atms.atms.Repository;

import com.atms.atms.Entities.Attendance;
import com.atms.atms.Entities.AttendanceSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceSessionRepository extends JpaRepository<AttendanceSession,Long> {
}
