package com.crud.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*;
import com.crud.entity.Emp;
import com.crud.service.EmpService;
@RestController
@RequestMapping("/api/emp")
@CrossOrigin(origins = "https://employee-frontend-6h93.onrender.com/")
public class EmpController {
    @Autowired
    private EmpService service;
    // CREATE
    @PostMapping("/add")
    public Emp add(@RequestBody Emp e) {
        return service.addEmp(e);
    }
    // READ ALL
    @GetMapping
    public List<Emp> getAll() {
        return service.getAllEmps();
    }
    // READ ONE (New: useful for 'Edit' forms)
    @GetMapping("/{id}")
    public Emp getById(@PathVariable Long id) {
        return service.getEmpById(id);
    }
    // UPDATE (New: standard CRUD requirement)
    @PutMapping("/update/{id}")
    public Emp update(@PathVariable Long id, @RequestBody Emp e) {
        return service.updateEmp(id, e);
    }
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable long id) {
        service.deleteEmp(id);
        return ResponseEntity.ok("Employee Deleted Successfully");
    }
}