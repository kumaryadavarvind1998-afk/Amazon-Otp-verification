package com.amazon.service;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazon.entity.OTPEntity;
import com.amazon.repository.OTPRepository;

@Service
public class OTPService
{
	@Autowired
	OTPRepository otpRepository;
	
	public int saveOtp(String mobile,String name)
	{
		OTPEntity entity=new OTPEntity();
		entity.setOtp(generatedOtp());
		entity.setStatus("Active");
		entity.setMobile(mobile);
		entity.setName(name);
		
		OTPEntity response=otpRepository.save(entity);
		
		if(response.getId()>0)
		{
			System.out.println("Otp saved successfully....");
		}
		else 
		{
			System.out.println("Unable to save the Otp");
		}
		
		return response.getOtp();
	}
	
	private int generatedOtp()
	{
		SecureRandom random = new SecureRandom();

        int otp = 100000 + random.nextInt(900000);

        System.out.println("Generated OTP: " + otp);
		return otp;
	}
	
	//Verfication of OTP
	
	public boolean verifyOtp(String mobile, int otp)
	{
	    OTPEntity entity = otpRepository.findByMobile(mobile);

	    if(entity == null)
	    {
	        return false;
	    }
	    
	    System.out.println("Database OTP : " + entity.getOtp());
        System.out.println("Entered OTP : " + otp);

	    return entity.getOtp() == otp;
	}
}
