package com.mycompany.main.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender;
	
	public String sendOtpEmail(String toEmail) {
		
		String otp = String.format("%04d", new Random().nextInt(9999));
		SimpleMailMessage mail = new SimpleMailMessage();
		
		mail.setTo(toEmail);
		mail.setSubject("Your login otp:");
		mail.setText("Your OTP is "+otp);
		
		mailSender.send(mail);

		return otp;
	}
}
