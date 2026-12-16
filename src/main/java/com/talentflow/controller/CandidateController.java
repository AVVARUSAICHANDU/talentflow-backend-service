package com.talentflow.controller;

import com.talentflow.dto.Requests.CandidateRequest;
import com.talentflow.model.Candidate;
import com.talentflow.service.TalentFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    private final TalentFlowService service;
    public CandidateController(TalentFlowService service) { this.service = service; }

    @GetMapping
    public List<Candidate> list(@RequestParam(required = false) String email) { return service.listCandidates(email); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Candidate create(@Valid @RequestBody CandidateRequest req) { return service.createCandidate(req); }

    @GetMapping("/{id}")
    public Candidate get(@PathVariable Long id) { return service.getCandidate(id); }

    @PutMapping("/{id}")
    public Candidate update(@PathVariable Long id, @Valid @RequestBody CandidateRequest req) {
        return service.updateCandidate(id, req);
    }
}
