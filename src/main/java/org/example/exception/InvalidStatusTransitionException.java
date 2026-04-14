package org.example.exception;

import org.example.model.IssueStatus;

/**
 * Thrown when an issue status transition violates the allowed workflow.
 */
public class InvalidStatusTransitionException extends RuntimeException {

    /**
     * Creates the exception for an invalid transition pair.
     *
     * @param currentStatus current issue status
     * @param requestedStatus requested target status
     */
    public InvalidStatusTransitionException(IssueStatus currentStatus, IssueStatus requestedStatus) {
        super("Invalid status transition from " + currentStatus + " to " + requestedStatus);
    }
}