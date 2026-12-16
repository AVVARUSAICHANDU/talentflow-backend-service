package com.talentflow.controller;

import com.talentflow.dto.Requests.CreateInterviewRequest;
import com.talentflow.dto.Requests.UpdateInterviewOutcomeRequest;
import com.talentflow.model.Interview;
import com.talentflow.service.TalentFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/interviews")
public class InterviewController {
    private final TalentFlowService service;
    public InterviewController(TalentFlowService service) { this.service = service; }

    @GetMapping
    public List<Interview> list(@RequestParam(required = false) Long applicationId) {
        return service.listInterviews(applicationId);
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Interview schedule(@Valid @RequestBody CreateInterviewRequest req) { return service.scheduleInterview(req); }

    @PatchMapping("/{id}/outcome")
    public Interview updateOutcome(@PathVariable Long id, @Valid @RequestBody UpdateInterviewOutcomeRequest req) {
        return service.updateInterviewOutcome(id, req);
    }
}
