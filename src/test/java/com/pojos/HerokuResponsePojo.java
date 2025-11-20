package com.pojos;

import java.io.Serializable;

public class HerokuResponsePojo implements Serializable {
	private int bookingid;
	private BookingPojo booking;


	public HerokuResponsePojo() {
	}

	public HerokuResponsePojo(int bookingid, BookingPojo booking) {
		this.bookingid = bookingid;
		this.booking = booking;
	}

	public void setBookingid(int bookingid){
		this.bookingid = bookingid;
	}

	public int getBookingid(){
		return bookingid;
	}

	public void setBooking(BookingPojo booking){
		this.booking = booking;
	}

	public BookingPojo getBooking(){
		return booking;
	}

	@Override
 	public String toString(){
		return 
			"{" +
			"bookingid = '" + bookingid + '\'' + 
			",booking = '" + booking + '\'' + 
			"}";
		}
}