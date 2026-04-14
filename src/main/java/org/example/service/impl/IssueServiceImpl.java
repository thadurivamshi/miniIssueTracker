package org.example.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.example.dto.CreateIssueRequest;
import org.example.dto.UpdateIssueRequest;
import org.example.exception.InvalidStatusTransitionException;
import org.example.model.Bug;
import org.example.model.Issue;
import org.example.model.IssueStatus;
import org.example.model.IssueType;
import org.example.model.Story;
import org.example.service.IssueService;
import org.springframework.stereotype.Service;

/**
 * In-memory implementation of {@link IssueService}.
 */
@Service
public class IssueServiceImpl implements IssueService {

    private final Map<Long, Issue> issueStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * Creates a new issue as BUG or STORY based on request type.
     *
     * @param request create request payload
     * @return created issue instance
     */
    @Override
    public Issue createIssue(CreateIssueRequest request) {
        Long issueId = idGenerator.getAndIncrement();

        IssueType issueType = request.getIssueType();
        if (issueType == null) {
            throw new IllegalArgumentException("Issue type is required and must be either BUG or STORY");
        }

        Issue issue;
        if (issueType == IssueType.BUG) {
            if (request.getSeverity() == null) {
                throw new IllegalArgumentException("Severity is required for BUG issues");
            }
            issue = new Bug(
                    issueId,
                    request.getTitle(),
                    request.getDescription(),
                    IssueStatus.OPEN,
                    request.getAssignee(),
                    request.getSeverity());
        } else if (issueType == IssueType.STORY) {
            issue = new Story(
                    issueId,
                    request.getTitle(),
                    request.getDescription(),
                    IssueStatus.OPEN,
                    request.getAssignee());
        } else {
            throw new IllegalArgumentException("Unsupported issue type. Only BUG and STORY are allowed");
        }

        issueStore.put(issueId, issue);
        return issue;
    }

    /**
     * Updates mutable fields of an issue and validates status transitions.
     *
     * @param issueId issue id to update
     * @param request update request payload
     * @return updated issue
     */
    @Override
    public Issue updateIssue(Long issueId, UpdateIssueRequest request) {
        Issue existingIssue = issueStore.get(issueId);
        if (existingIssue == null) {
            throw new NoSuchElementException("Issue not found with id: " + issueId);
        }

        if (request.getDescription() == null && request.getStatus() == null && request.getAssignee() == null) {
            throw new IllegalArgumentException("At least one of description, status, or assignee must be provided");
        }

        if (request.getDescription() != null) {
            existingIssue.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            IssueStatus currentStatus = existingIssue.getStatus();
            IssueStatus requestedStatus = request.getStatus();
            if (!isValidStatusTransition(currentStatus, requestedStatus)) {
                throw new InvalidStatusTransitionException(currentStatus, requestedStatus);
            }
            existingIssue.setStatus(requestedStatus);
        }
        if (request.getAssignee() != null) {
            existingIssue.setAssignee(request.getAssignee());
        }

        return existingIssue;
    }

    /**
     * Returns all issues from the in-memory store.
     *
     * @return all issues
     */
    @Override
    public List<Issue> getAllIssues() {
        return new ArrayList<>(issueStore.values());
    }

    /**
     * Returns issues filtered by optional status and assignee values.
     *
     * @param status optional status filter
     * @param assignee optional assignee filter
     * @return filtered issues
     */
    @Override
    public List<Issue> getIssuesByStatusAndAssignee(IssueStatus status, String assignee) {
        return issueStore.values()
                .stream()
                .filter(issue -> status == null || issue.getStatus() == status)
                .filter(issue -> assignee == null || assignee.isBlank() || assignee.equalsIgnoreCase(issue.getAssignee()))
                .toList();
    }

    /**
     * Validates whether a requested status transition is allowed.
     *
     * @param currentStatus current status
     * @param requestedStatus requested target status
     * @return true when transition is allowed
     */
    private boolean isValidStatusTransition(IssueStatus currentStatus, IssueStatus requestedStatus) {
        if (currentStatus == requestedStatus) {
            return true;
        }

        return (currentStatus == IssueStatus.OPEN && requestedStatus == IssueStatus.IN_PROGRESS)
                || (currentStatus == IssueStatus.IN_PROGRESS && requestedStatus == IssueStatus.CLOSED);
    }
}