package com.atms.atms.Repository;

import com.atms.atms.Entities.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceMarkRepository extends JpaRepository<Attendance,Long> {
}
