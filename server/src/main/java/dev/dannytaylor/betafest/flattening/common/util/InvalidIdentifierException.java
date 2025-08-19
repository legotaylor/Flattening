package dev.dannytaylor.betafest.flattening.common.util;

public class InvalidIdentifierException extends RuntimeException {
	public InvalidIdentifierException(String message) {
		super(message);
	}
	public InvalidIdentifierException(String message, Throwable throwable) {
		super(message, throwable);
	}
}
