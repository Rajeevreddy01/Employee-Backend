package com.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.entity.Emp;
import com.crud.repository.EmpRepository;

@Service
public class EmpService {

    @Autowired
    private EmpRepository repo;

    // ADD
    public Emp addEmp(Emp e) {
        return repo.save(e);
    }

    // GET ALL
    public List<Emp> getAllEmps() {
        return repo.findAll();
    }

    // GET BY ID
    public Emp getEmpById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public Emp updateEmp(Long id, Emp e) {

        Emp existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(e.getName());
            existing.setDesg(e.getDesg());
            existing.setSalary(e.getSalary());

            return repo.save(existing);
        }

        return null;
    }

    // DELETE
    public void deleteEmp(long id) {
        repo.deleteById(id);
    }
}