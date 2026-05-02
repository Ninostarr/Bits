package com.library.exception;

/**
 * Thrown when a duplicate entry violates a unique constraint.
 */
public class DuplicateEntryException extends RuntimeException {
    public DuplicateEntryException(String message) {
        super(message);
    }
}
