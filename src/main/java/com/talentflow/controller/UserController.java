package com.talentflow.controller;

import com.talentflow.dto.Requests.CreateUserRequest;
import com.talentflow.dto.Requests.UpdateUserRoleRequest;
import com.talentflow.model.User;
import com.talentflow.service.TalentFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final TalentFlowService service;
    public UserController(TalentFlowService service) { this.service = service; }

    @GetMapping
    public List<User> list() { return service.listUsers(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody CreateUserRequest req) { return service.createUser(req); }

    @GetMapping("/{id}")
    public User get(@PathVariable Long id) { return service.getUser(id); }

    @PatchMapping("/{id}/role")
    public User updateRole(@PathVariable Long id, @Valid @RequestBody UpdateUserRoleRequest req) {
        return service.updateUserRole(id, req.role());
    }
}
