package com.buildsmart.projectmanager.repository;

import com.buildsmart.projectmanager.entity.User;
import com.buildsmart.projectmanager.entity.UserRole;
import com.buildsmart.projectmanager.entity.DepartmentCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUserId(String userId);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUserId(String userId);
    
    boolean existsByEmail(String email);
    
    List<User> findByRole(UserRole role);
    
    List<User> findByDepartmentCode(DepartmentCode departmentCode);
    
    List<User> findByIsActiveTrue();
}
