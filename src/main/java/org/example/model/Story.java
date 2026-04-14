package org.example.model;

/**
 * Issue subtype representing a story.
 */
public class Story extends Issue {

    /**
     * Creates an empty story.
     */
    public Story() {
    }

    /**
     * Creates a story with base issue fields.
     *
     * @param issueId issue id
     * @param title title
     * @param description description
     * @param status status
     * @param assignee assignee
     */
    public Story(Long issueId, String title, String description, IssueStatus status, String assignee) {
        super(issueId, title, description, status, assignee);
    }

    /**
     * Returns a string representation of the story.
     *
     * @return story string
     */
    @Override
    public String toString() {
        return "Story{" +
                "issue=" + super.toString() +
                '}';
    }
}