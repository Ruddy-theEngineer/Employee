package com.example.employee.service;

import com.example.employee.model.Department;
import com.example.employee.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import 
java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public Department save(Department d) {
        return repo.save(d);
    }
    public List<Department> findAll() {
        return repo.findAll();
    }
}
