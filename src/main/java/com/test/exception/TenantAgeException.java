package com.test.exception;

public class TenantAgeException extends RuntimeException 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public TenantAgeException (String msg)
	{
		super(msg);
	}
}
