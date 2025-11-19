package com.example.The.Green.Corner.Services;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.example.The.Green.Corner.Entity.ContactUs;
import com.example.The.Green.Corner.Repository.ContactUsRepository;

@Service
public class ContactusService {

	@Autowired
	private ContactUsRepository contactUsRepository;
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	public ContactUs createContact(ContactUs contactUs) {
		return contactUsRepository.save(contactUs);
	}
	
	public List<ContactUs> getAllMessages() {
		return contactUsRepository.findAll();
	}
	
	public Optional<ContactUs> findById(int id) {
		Optional<ContactUs> opt = contactUsRepository.findById(id);
		return opt;
	}

	public ContactUs updateMessage(int id, ContactUs updated) {
        Optional<ContactUs> opt = contactUsRepository.findById(id);
        if (opt.isPresent()) {
            ContactUs exist = opt.get();
            exist.setName(updated.getName());
            exist.setEmail(updated.getEmail());
            exist.setSubject(updated.getSubject());
            exist.setMessage(updated.getMessage());
            return contactUsRepository.save(exist);
        }
        return null;
    }
	 
	 public String deleteMessage(int id) {
		 if (contactUsRepository.existsById(id)) {
			contactUsRepository.deleteById(id);
			return "Contact message deleted Successfully";
		}
		 return "Contact message not found";
	 }
	 
	 public void sendEmail(String to, String subject, String text) {
	        SimpleMailMessage message = new SimpleMailMessage();
	        message.setTo(to);
	        message.setSubject(subject);
	        message.setText(text);
	        javaMailSender.send(message);
	    }
}
