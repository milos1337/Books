package com.milosh.books.exception;

public class NoSuchBookExistsException extends RuntimeException {

    public NoSuchBookExistsException() {}

    public NoSuchBookExistsException(String msg) {
        super(msg);
    }
}
