package org.example.controller;

import java.util.List;
import java.util.NoSuchElementException;
import org.example.dto.CreateIssueRequest;
import org.example.dto.UpdateIssueRequest;
import org.example.exception.InvalidStatusTransitionException;
import org.example.model.Issue;
import org.example.model.IssueStatus;
import org.example.service.IssueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * REST controller for issue lifecycle operations.
 */
@RestController
@RequestMapping("/issues")
public class IssueController {

    private final IssueService issueService;

    /**
     * Creates a controller with the issue service dependency.
     *
     * @param issueService service used to process issue operations
     */
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    /**
     * Creates a new issue from request payload.
     *
     * @param request issue creation request
     * @return created issue with HTTP 201 status
     */
    @PostMapping
    public ResponseEntity<Issue> createIssue(@RequestBody CreateIssueRequest request) {
        try {
            Issue createdIssue = issueService.createIssue(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdIssue);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
    }

    /**
     * Updates an existing issue.
     *
     * @param issueId target issue identifier
     * @param request update payload
     * @return updated issue
     */
    @PutMapping("/{issueId}")
    public ResponseEntity<Issue> updateIssue(@PathVariable Long issueId, @RequestBody UpdateIssueRequest request) {
        try {
            Issue updatedIssue = issueService.updateIssue(issueId, request);
            return ResponseEntity.ok(updatedIssue);
        } catch (NoSuchElementException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
        } catch (InvalidStatusTransitionException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
    }

    /**
     * Returns all issues in the store.
     *
     * @return list of all issues
     */
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    /**
     * Returns issues filtered by status and/or assignee.
     *
     * @param status optional status filter
     * @param assignee optional assignee filter
     * @return filtered issues
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Issue>> getIssuesByStatusAndAssignee(
            @RequestParam(required = false) IssueStatus status,
            @RequestParam(required = false) String assignee) {
        return ResponseEntity.ok(issueService.getIssuesByStatusAndAssignee(status, assignee));
    }
}