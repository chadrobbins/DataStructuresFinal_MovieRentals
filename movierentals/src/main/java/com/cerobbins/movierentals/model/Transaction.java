
package com.cerobbins.movierentals.model;

import java.time.LocalDateTime;

import com.cerobbins.movierentals.serviceclasses.TransactionHistory;

/**
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */
public class Transaction {

	public enum Type {
		RENT, RETURN, AUTO_ASSIGN_FROM_WAITLIST
	}

	private final Type type;
	private final int movieID;
	private final String movieTitle;
	private final String custName;
	private final Integer customerId;
	private final LocalDateTime timeStamp;
	

	/**
	 * @param type       - Transaction type
	 * @param movieID    - movie ID
	 * @param custName   - Customer name
	 * @param movieTile  - movie Title
	 * @param customerId - customer ID
	 * @param timeStamp  - time when the transaction occurred
	 */
	public Transaction(Type type, int movieID, String movieTitle, String custName, Integer customerId, LocalDateTime timeStamp) {

		if (type == null)
			throw new IllegalArgumentException("Type cannot be null");
		if (timeStamp == null)
			throw new IllegalArgumentException("TimeStamp cannot be null");
		if (movieTitle == null || movieTitle.trim().isEmpty())
			throw new IllegalArgumentException("Movie Title cannot be null");
		if ((type == Type.RENT || type == Type.AUTO_ASSIGN_FROM_WAITLIST) && customerId == null) {
			if (customerId == null)
				throw new IllegalArgumentException("Customer ID needed for " + type);
		}

		this.type = type;
		this.movieID = movieID;
		this.movieTitle = movieTitle;
		this.custName = custName;
		this.customerId = customerId;
		this.timeStamp = timeStamp;
	}

	// Factory Methods

	/**
	 * Rent a movie
	 * 
	 * @param movieId
	 * @param movieTitle
	 * @param customerId
	 * @return Transaction object
	 */
	public static Transaction rent(Movie movie, Customer customer) {
		return new Transaction(Type.RENT, movie.getId(), movie.getTitle(), customer.getName(), customer.getID(), LocalDateTime.now());
	
	}

	/**
	 * Return a movie
	 * 
	 * @param movieId
	 * @param movieTitle
	 * @return Transaction object
	 */
	public static Transaction returnMovie(Movie movie, Customer customer) {
		movie.returnMovie();
		return new Transaction(Type.RETURN, movie.getId(), movie.getTitle(), customer.getName(), customer.getID(), LocalDateTime.now());
	}

	/**
	 * Put on a waitlist
	 * 
	 * @param movieId
	 * @param movieTitle
	 * @param customerId
	 * @return Transaction object
	 */
	public static Transaction autoAssigned(Movie movie, Customer customer) {
		return new Transaction(Type.AUTO_ASSIGN_FROM_WAITLIST, movie.getId(), movie.getTitle(), customer.getName(), customer.getID(),
				LocalDateTime.now());
	}

	// Getters

	/**
	 * @return the type
	 */
	public Type getType() {
		return type;
	}

	/**
	 * @return the movieID
	 */
	public int getMovieID() {
		return movieID;
	}

	/**
	 * @return the movieTitle
	 */
	public String getMovieTitle() {
		return movieTitle;
	}

	/**
	 * @return the customerId
	 */
	public Integer getCustomerId() {
		return customerId;
	}
	
	/**
	 * 
	 * @return customerName
	 */
	public String getCustomerName() {
		return custName;
	}

	/**
	 * @return the timeStamp
	 */
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}

	@Override
	public String toString() {
		return "Transaction [type=" + type + ", movieID=" + movieID + ", movieTitle=" + movieTitle + ", custName="
				+ custName + ", customerId=" + customerId + ", timeStamp=" + timeStamp + "]";
	}

}
