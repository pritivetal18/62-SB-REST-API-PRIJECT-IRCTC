package com.cjc.app.serviceimpl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.cjc.app.entity.PassengerForm;
import com.cjc.app.entity.Ticket;
import com.cjc.app.repository.TicketRepository;
import com.cjc.app.service.TicketService;

@Service
public class TicketServiceImpl implements TicketService{
	
	@Value("$spring.mail.username")
	private String from;
	
    private JavaMailSender mailSender; 
	
	private TicketRepository ticketRepository;
	
	public TicketServiceImpl(JavaMailSender mailSender, TicketRepository ticketRepository) {
		super();
		this.mailSender = mailSender;
		this.ticketRepository = ticketRepository;
	}

	@Override
	public String bookTicket(PassengerForm passenger) {
		
	Ticket ticket=new Ticket();
	
	ticket.setFullName(passenger.getFullName());
	ticket.setMobilNo(passenger.getMobilNo());
	ticket.setEmailId(passenger.getEmailId());
	ticket.setAge(passenger.getAge());
	ticket.setGender(passenger.getGender());
	ticket.setAdharNo(passenger.getAdharNo());
	ticket.setTrainName(passenger.getTrainName());
	ticket.setTrainNumber(passenger.getTrainNumber());
	ticket.setSource(passenger.getSource());
	ticket.setDestination(passenger.getDestination());
	
	ticket.setCost(generateRandomCost());
	ticket.setPnrNo(genraterandomPnr());
	
	Ticket dbTicket = ticketRepository.save(ticket);
	
	//send mail to passenger...
	
	SimpleMailMessage mail = new SimpleMailMessage();
	mail.setFrom(from);
	mail.setTo(ticket.getEmailId());
	mail.setSubject("Train ticket booking..");
	mail.setText("Hi, "+ticket.getFullName()+ " /n Your tarin ticket book successfully..");
	
	mailSender.send(mail);
	
	 
		return dbTicket.getPnrNo();
	}

	private String genraterandomPnr() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		 String pnr = "PNR";

		 for (int i = 0; i < 6; i++) {
		     int index = (int) (Math.random() * chars.length());
		     pnr += chars.charAt(index);
		 }

		return pnr;
	}

	private Double generateRandomCost() {
		double cost = 200 + (2000 - 200) * Math.random();
		cost = Math.round(cost * 100.0) / 100.0;
		return cost;
	}


	@Override
	public Ticket getTicket(String pnrNo) {
		 Ticket ticket = ticketRepository.findByPnrNo(pnrNo);
		return ticket;
	}
	

}
