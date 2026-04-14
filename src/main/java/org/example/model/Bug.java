package org.example.model;

/**
 * Issue subtype representing a bug.
 */
public class Bug extends Issue {

    private Severity severity;

    /**
     * Creates an empty bug.
     */
    public Bug() {
    }

    /**
     * Creates a bug with all required fields.
     *
     * @param issueId issue id
     * @param title title
     * @param description description
     * @param status status
     * @param assignee assignee
     * @param severity bug severity
     */
    public Bug(Long issueId, String title, String description, IssueStatus status, String assignee, Severity severity) {
        super(issueId, title, description, status, assignee);
        this.severity = severity;
    }

    /**
     * Returns bug severity.
     *
     * @return severity
     */
    public Severity getSeverity() {
        return severity;
    }

    /**
     * Sets bug severity.
     *
     * @param severity severity
     */
    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    /**
     * Returns a string representation of the bug.
     *
     * @return bug string
     */
    @Override
    public String toString() {
        return "Bug{" +
                "severity=" + severity +
                ", issue=" + super.toString() +
                '}';
    }
}