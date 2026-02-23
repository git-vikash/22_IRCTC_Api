package com.example.demo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class TicketServiceImpl implements TicketService {

	Map<Integer, Ticket> db=new HashMap<>();
	
	@Override
	public Ticket bookTicket(Passenger p) {
		Ticket t=new Ticket();
		
		BeanUtils.copyProperties(p, t);
		
		Random rand=new Random();
		Integer number=rand.nextInt(100);
		t.setTicketNum(number.toString());
		
		t.setStatus("CONFIRMED");
		db.put(number, t);
		return t;
	}

	@Override
	public Collection<Ticket> getAllTickets() {
		
		return db.values();
	}

}
