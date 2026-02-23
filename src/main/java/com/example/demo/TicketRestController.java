package com.example.demo;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicketRestController {

	@Autowired
	private TicketService service;
	
	@PostMapping("/book")
	public ResponseEntity<Ticket> bookTicket(@RequestBody Passenger p) {
		Ticket t=service.bookTicket(p);
		
		return new ResponseEntity<Ticket>(t, HttpStatus.CREATED);
	}
	
	@GetMapping("/tickets")
	public ResponseEntity<Collection<Ticket>> getAllTickets(){
		Collection<Ticket> list=service.getAllTickets();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
}
