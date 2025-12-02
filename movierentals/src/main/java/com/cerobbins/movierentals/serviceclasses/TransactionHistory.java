
package com.cerobbins.movierentals.serviceclasses;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import com.cerobbins.movierentals.model.Transaction;

/**
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */
public class TransactionHistory {

	private List<Transaction> entries = new ArrayList<>();

	/**
	 * Creates a new transaction and adds to record
	 * @param transaction
	 */
	public Transaction record(Transaction transaction) {
		if (transaction == null)
			throw new IllegalArgumentException("Transaction cannot be null");
		entries.add(transaction);
		return transaction;
	}

	/**
	 * Returns all transactions as an unmodifiable list
	 * @return Entire collection of transactions
	 */
	public List<Transaction> allHistory() {
		return entries;
	}
	
	/**
	 * Returns the amount of transactions
	 * @return int size of list of transactions
	 */
	public int size() {
		return entries.size();
	}
	
	/**
	 * Returns all the transactions for a specific movie
	 * @param movieId
	 * @return
	 */
	public List<Transaction> movieHistory(int movieId) {
		List<Transaction> result = new ArrayList<>();
		for(Transaction transaction : entries) {
			if(transaction.getMovieID() == movieId) {
				result.add(transaction);
			}
		}
		
		return result;
	}
	
	/**
	 * Returns all the transactions for a specific customer
	 * @param customerId
	 * @return
	 */
	public List<Transaction> customerHistory(String name) {
		List<Transaction> result = new ArrayList<>();
		for (Transaction transaction : entries) {
			if(transaction.getCustomerId() != null && transaction.getCustomerName() == name) {
				result.add(transaction);
			}
		}
		return result;
	}

	@Override
	public String toString() {
		return "TransactionHistory size()=" + size() + "allHistory()=" + allHistory();
	}
	
	
}
