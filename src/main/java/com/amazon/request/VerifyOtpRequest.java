package com.amazon.request;

public class VerifyOtpRequest 
{
	private String mobile;
	private int otp;
	
	public String getMobile() 
	{
		return mobile;
	}
	
	public void setMobile(String mobile)
	{
		this.mobile = mobile;
	}
	
	public int getOtp()
	{
		return otp;
	}
	
	public void setOtp(int otp) 
	{
		this.otp = otp;
	}
	
	
}
