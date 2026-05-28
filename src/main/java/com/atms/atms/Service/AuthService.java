package com.atms.atms.Service;

import com.atms.atms.DTO.UserDTO;
import com.atms.atms.ENUM.Role;
import com.atms.atms.Entities.User;
import com.atms.atms.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserRepository userRepository;

    public void userdetails(UserDTO userDTO){

        User user = new User();

        // COMMON FIELDS

        user.setFullName(userDTO.getFullName());

        user.setEmailId(userDTO.getEmailId());

        user.setPassword(
                passwordEncoder.encode(userDTO.getPassword())
        );

        user.setDepartment(userDTO.getDepartment());

        user.setPhone(userDTO.getPhone());

        user.setRole(userDTO.getRole());

        // STUDENT

        if(userDTO.getRole() == Role.STUDENT){

            user.setRollNumber(userDTO.getRollNumber());

            user.setSemester(userDTO.getSemester());
        }

        // TEACHER

        if(userDTO.getRole() == Role.TEACHER){

            user.setEmployeeId(userDTO.getEmployeeId());
        }

        userRepository.save(user);
    }
}