package com.emp.emp_management.repository;

import com.emp.emp_management.model.Emp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpRepository extends JpaRepository<Emp, Long> {

    Emp findByEmailAndPassword(String email , String password);
}
