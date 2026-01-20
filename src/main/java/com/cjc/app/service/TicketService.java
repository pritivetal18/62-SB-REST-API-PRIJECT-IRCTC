package com.cjc.app.service;
import com.cjc.app.entity.PassengerForm;
import com.cjc.app.entity.Ticket;


public interface TicketService {

	String bookTicket(PassengerForm passenger);


	Ticket getTicket(String pnrNo);




}
