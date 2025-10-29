package edu.sc.csce747.MeetingPlanner;

public class TimeConflictException extends Exception {

	private static final long serialVersionUID = 8147822812157714367L;

	public TimeConflictException() {
		
	}

	public TimeConflictException(String message) {
		super(message);
		
	}

	public TimeConflictException(Throwable cause) {
		super(cause);
	
	}

	public TimeConflictException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public TimeConflictException(String message, Throwable cause,
			boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}
}
