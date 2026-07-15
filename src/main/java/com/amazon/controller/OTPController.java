package com.amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.request.OTPRequest;
import com.amazon.request.VerifyOtpRequest;
import com.amazon.service.OTPService;

@RestController   // Controller + ResponseBody
@RequestMapping("otp")
public class OTPController 
{
	@Autowired
	OTPService otpService;
	
	@PostMapping("/generate")
	public String generateOtp(@RequestBody OTPRequest otpRequest)
	{
		String mobile=otpRequest.getMobile();
		String name=otpRequest.getName();
		int otp=otpService.saveOtp(mobile, name); 
		return "Your one time otp is : "+otp;
	}
	
	@PostMapping("/verify")
	public String verifyOtp(@RequestBody VerifyOtpRequest verifyOtpRequest)
	{
	    boolean status =otpService.verifyOtp(verifyOtpRequest.getMobile(), verifyOtpRequest.getOtp());
	           
	    if(status)
	    {
	        return "OTP Verified Successfully";
	    }

	    return "Invalid OTP";
	}
}
