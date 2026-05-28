package com.atms.atms.Repository;

import com.atms.atms.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>
{
    public User findByEmailId(String emailId);
}
