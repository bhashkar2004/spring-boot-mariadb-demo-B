package com.example.department.controller;

import com.example.department.entity.Department;
import com.example.department.repository.DepartmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentRepository repository;
    public DepartmentController(DepartmentRepository repository) { this.repository = repository; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Department create(@RequestBody Department request) { return repository.save(request); }
    @GetMapping public List<Department> findAll() { return repository.findAll(); }
    @GetMapping("/{id}")
    public Department findById(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found: " + id)); }
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department request) {
        Department current = findById(id);
        current.setName(request.getName());
        current.setCode(request.getCode());
        current.setDescription(request.getDescription());
        return repository.save(current);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found: " + id); repository.deleteById(id); }
}
