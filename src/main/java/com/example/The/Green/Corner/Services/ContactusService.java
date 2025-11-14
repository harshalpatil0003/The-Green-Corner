package com.example.The.Green.Corner.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.The.Green.Corner.Entity.ContactUs;
import com.example.The.Green.Corner.Repository.ContactUsRepository;

@Service
public class ContactusService {

	@Autowired
	private ContactUsRepository contactUsRepository;
	
	public ContactUs createContact(ContactUs contactUs) {
		return contactUsRepository.save(contactUs);
	}
}
