package com.emp.emp_management.service;

import com.emp.emp_management.model.Emp;
import com.emp.emp_management.repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpService {

    @Autowired
    private EmpRepository repo;

    public  void register(Emp e)
    {
        repo.save(e);
    }

    public Emp login(String email,String password){

        return repo.findByEmailAndPassword(email,password);
    }

}
