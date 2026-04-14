package org.example.service;

import java.util.List;
import org.example.dto.CreateIssueRequest;
import org.example.dto.UpdateIssueRequest;
import org.example.model.Issue;
import org.example.model.IssueStatus;

/**
 * Service contract for issue management operations.
 */
public interface IssueService {

    /**
     * Creates a new issue.
     *
     * @param request create request payload
     * @return created issue
     */
    Issue createIssue(CreateIssueRequest request);

    /**
     * Updates an existing issue.
     *
     * @param issueId target issue id
     * @param request update request payload
     * @return updated issue
     */
    Issue updateIssue(Long issueId, UpdateIssueRequest request);

    /**
     * Returns all tracked issues.
     *
     * @return all issues
     */
    List<Issue> getAllIssues();

    /**
     * Returns issues filtered by optional status and assignee.
     *
     * @param status optional status filter
     * @param assignee optional assignee filter
     * @return filtered issues
     */
    List<Issue> getIssuesByStatusAndAssignee(IssueStatus status, String assignee);
}