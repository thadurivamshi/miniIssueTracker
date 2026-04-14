package org.example.dto;

import org.example.model.IssueType;
import org.example.model.Severity;

/**
 * Request payload used to create a new issue.
 */
public class CreateIssueRequest {

    private String title;
    private String description;
    private String assignee;
    private IssueType issueType;
    private Severity severity;

    /**
     * Creates an empty create-issue request.
     */
    public CreateIssueRequest() {
    }

    /**
     * Creates a fully populated create-issue request.
     *
     * @param title issue title
     * @param description issue description
     * @param assignee issue assignee
     * @param issueType type of issue to create
     * @param severity bug severity (required only for BUG)
     */
    public CreateIssueRequest(String title, String description, String assignee, IssueType issueType, Severity severity) {
        this.title = title;
        this.description = description;
        this.assignee = assignee;
        this.issueType = issueType;
        this.severity = severity;
    }

    /**
     * Returns the issue title.
     *
     * @return issue title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the issue title.
     *
     * @param title issue title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the issue description.
     *
     * @return issue description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the issue description.
     *
     * @param description issue description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the assignee.
     *
     * @return issue assignee
     */
    public String getAssignee() {
        return assignee;
    }

    /**
     * Sets the assignee.
     *
     * @param assignee issue assignee
     */
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    /**
     * Returns the requested issue type.
     *
     * @return issue type
     */
    public IssueType getIssueType() {
        return issueType;
    }

    /**
     * Sets the issue type.
     *
     * @param issueType issue type
     */
    public void setIssueType(IssueType issueType) {
        this.issueType = issueType;
    }

    /**
     * Returns the requested severity.
     *
     * @return bug severity
     */
    public Severity getSeverity() {
        return severity;
    }

    /**
     * Sets the bug severity.
     *
     * @param severity bug severity
     */
    public void setSeverity(Severity severity) {
        this.severity = severity;
    }
}