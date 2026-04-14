package org.example.dto;

import org.example.model.IssueStatus;

/**
 * Request payload used to update an existing issue.
 */
public class UpdateIssueRequest {

    private String description;
    private IssueStatus status;
    private String assignee;

    /**
     * Creates an empty update request.
     */
    public UpdateIssueRequest() {
    }

    /**
     * Creates a fully populated update request.
     *
     * @param description new description
     * @param status new status
     * @param assignee new assignee
     */
    public UpdateIssueRequest(String description, IssueStatus status, String assignee) {
        this.description = description;
        this.status = status;
        this.assignee = assignee;
    }

    /**
     * Returns the new description.
     *
     * @return updated description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the new description.
     *
     * @param description updated description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the requested status.
     *
     * @return updated status
     */
    public IssueStatus getStatus() {
        return status;
    }

    /**
     * Sets the requested status.
     *
     * @param status updated status
     */
    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    /**
     * Returns the updated assignee.
     *
     * @return updated assignee
     */
    public String getAssignee() {
        return assignee;
    }

    /**
     * Sets the updated assignee.
     *
     * @param assignee updated assignee
     */
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }
}