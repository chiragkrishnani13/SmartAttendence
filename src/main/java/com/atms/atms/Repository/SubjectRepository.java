package com.atms.atms.Repository;

import com.atms.atms.Entities.SubjectDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<SubjectDetails,Long> {
}
