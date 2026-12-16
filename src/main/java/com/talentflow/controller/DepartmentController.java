package com.talentflow.controller;

import com.talentflow.dto.Requests.CreateDepartmentRequest;
import com.talentflow.model.Department;
import com.talentflow.service.TalentFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    private final TalentFlowService service;
    public DepartmentController(TalentFlowService service) { this.service = service; }

    @GetMapping
    public List<Department> list() { return service.listDepartments(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Department create(@Valid @RequestBody CreateDepartmentRequest req) { return service.createDepartment(req); }

    @GetMapping("/{id}")
    public Department get(@PathVariable Long id) { return service.getDepartment(id); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteDepartment(id); }
}
