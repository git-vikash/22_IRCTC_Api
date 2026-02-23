package com.example.demo;

public class Ticket {

	private String trainNum;
	private String name;
	private String doj;
	private String from;
	private String to;
	private String ticketNum;
	private String status;
	public String getTrainNum() {
		return trainNum;
	}
	public void setTrainNum(String trainNum) {
		this.trainNum = trainNum;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getTicketNum() {
		return ticketNum;
	}
	public void setTicketNum(String ticketNum) {
		this.ticketNum = ticketNum;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Ticket(String trainNum, String name, String doj, String from, String to, String ticketNum, String status) {
		super();
		this.trainNum = trainNum;
		this.name = name;
		this.doj = doj;
		this.from = from;
		this.to = to;
		this.ticketNum = ticketNum;
		this.status = status;
	}
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Ticket [trainNum=" + trainNum + ", name=" + name + ", doj=" + doj + ", from=" + from + ", to=" + to
				+ ", ticketNum=" + ticketNum + ", status=" + status + "]";
	}
	
	
}
