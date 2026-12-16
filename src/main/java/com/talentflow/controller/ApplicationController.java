package com.talentflow.controller;

import com.talentflow.dto.Requests.CreateApplicationRequest;
import com.talentflow.dto.Requests.UpdateStatusRequest;
import com.talentflow.model.Application;
import com.talentflow.service.TalentFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
public class ApplicationController {
    private final TalentFlowService service;
    public ApplicationController(TalentFlowService service) { this.service = service; }

    @GetMapping
    public List<Application> list(@RequestParam(required = false) Long jobId, @RequestParam(required = false) String status) {
        return service.listApplications(jobId, status);
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Application create(@Valid @RequestBody CreateApplicationRequest req) { return service.createApplication(req); }

    @GetMapping("/{id}")
    public Application get(@PathVariable Long id) { return service.getApplication(id); }

    @PatchMapping("/{id}/status")
    public Application transition(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest req) {
        return service.transitionApplicationStatus(id, req.status());
    }
}
