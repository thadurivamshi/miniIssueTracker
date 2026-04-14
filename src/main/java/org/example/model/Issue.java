package org.example.model;

/**
 * Base model representing common issue fields.
 */
public class Issue {

    private Long issueId;
    private String title;
    private String description;
    private IssueStatus status;
    private String assignee;

    /**
     * Creates an empty issue.
     */
    public Issue() {
    }

    /**
     * Creates a fully populated issue.
     *
     * @param issueId issue identifier
     * @param title issue title
     * @param description issue description
     * @param status issue status
     * @param assignee assigned owner
     */
    public Issue(Long issueId, String title, String description, IssueStatus status, String assignee) {
        this.issueId = issueId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.assignee = assignee;
    }

    /**
     * Returns the issue id.
     *
     * @return issue id
     */
    public Long getIssueId() {
        return issueId;
    }

    /**
     * Sets the issue id.
     *
     * @param issueId issue id
     */
    public void setIssueId(Long issueId) {
        this.issueId = issueId;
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
     * Returns the current issue status.
     *
     * @return issue status
     */
    public IssueStatus getStatus() {
        return status;
    }

    /**
     * Sets the issue status.
     *
     * @param status issue status
     */
    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    /**
     * Returns the assignee.
     *
     * @return assignee name
     */
    public String getAssignee() {
        return assignee;
    }

    /**
     * Sets the assignee.
     *
     * @param assignee assignee name
     */
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    /**
     * Returns a human-readable representation of the issue.
     *
     * @return issue string
     */
    @Override
    public String toString() {
        return "Issue{" +
                "issueId=" + issueId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", assignee='" + assignee + '\'' +
                '}';
    }
}