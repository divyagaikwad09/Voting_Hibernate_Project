package com.tka.sms.exceptionHandling;

public class DuplicateVoterIdException extends RuntimeException {
	public DuplicateVoterIdException(String message) {
		super(message);
	}
}
