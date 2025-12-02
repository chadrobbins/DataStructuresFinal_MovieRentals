
package com.cerobbins.movierentals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.cerobbins.movierentals.model.Customer;
import com.cerobbins.movierentals.model.Movie;
import com.cerobbins.movierentals.model.Transaction;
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
public class TransactionHistoryTest {

	@Test
	public void testNewRecord() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		TransactionHistory newRecord = new TransactionHistory();

		// Act
		newRecord.record(Transaction.rent(myMovie, customer));
		List<Transaction> result = newRecord.movieHistory(myMovie.getId());
		// Assert
		assertEquals(1, result.size());

	}

	@Test
	public void testNewRecordThrowsNull() {
		// Arrange
		TransactionHistory newRecord = new TransactionHistory();
		// Act

		// Assert
		assertThrows(IllegalArgumentException.class, () -> newRecord.record(null));

	}

	@Test
	public void testSizeEmpty() {
		// Arrange
		TransactionHistory newRecord = new TransactionHistory();
		// Act

		// Assert
		assertEquals(0, newRecord.size());
	}

	@Test
	public void testSizeWithData() {
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		TransactionHistory newRecord = new TransactionHistory();

		// Act
		newRecord.record(Transaction.rent(myMovie, customer));
		List<Transaction> result = newRecord.movieHistory(myMovie.getId());
		// Assert
		assertEquals(1, result.size());

	}

	@Test
	public void testMovieHistoryRepeatedCustomer() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		Customer customer1 = new Customer("Chad Robbins", "555-123-4566", "chad@email.com");
		Customer customer2 = new Customer("John Doe", "123-456-7890", "john@email.com");
		TransactionHistory newRecord = new TransactionHistory();

		// Act
		newRecord.record(Transaction.rent(myMovie, customer));
		newRecord.record(Transaction.rent(myMovie, customer2));
		newRecord.record(Transaction.rent(myMovie, customer1));
		newRecord.record(Transaction.rent(myMovie, customer2));
		List<Transaction> result = newRecord.movieHistory(myMovie.getId());
		// Assert
		assertEquals(4, result.size());

	}

	@Test
	public void testMovieHistoryMultipleCustomers() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		Customer customer1 = new Customer("Chad Robbins", "555-123-4566", "chad@email.com");
		Customer customer2 = new Customer("John Doe", "123-456-7890", "john@email.com");
		TransactionHistory newRecord = new TransactionHistory();

		// Act
		newRecord.record(Transaction.rent(myMovie, customer));
		newRecord.record(Transaction.rent(myMovie, customer1));
		newRecord.record(Transaction.rent(myMovie, customer2));
		List<Transaction> result = newRecord.movieHistory(myMovie.getId());
		// Assert
		assertEquals(3, result.size());

	}

	@Test
	public void testCustomerHistoryMultipleMovies() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Movie myMovie1 = new Movie("Wicked", "Musical", 2024, 22);
		Movie myMovie2 = new Movie("Avatar", "Scifi", 2008, 22);
		Movie myMovie3 = new Movie("Frankenstein", "Horror", 2025, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		TransactionHistory newRecord = new TransactionHistory();

		// Act
		newRecord.record(Transaction.rent(myMovie, customer));
		newRecord.record(Transaction.rent(myMovie1, customer));
		newRecord.record(Transaction.rent(myMovie2, customer));
		newRecord.record(Transaction.rent(myMovie3, customer));
		List<Transaction> result = newRecord.customerHistory(customer.getName());
		// Assert
		assertEquals(4, result.size());

	}

	@Test
	public void testCustomerHistoryRepeatedMovie() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Movie myMovie1 = new Movie("Wicked", "Musical", 2024, 22);
		Movie myMovie2 = new Movie("Avatar", "Scifi", 2008, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		TransactionHistory newRecord = new TransactionHistory();

		// Act
		newRecord.record(Transaction.rent(myMovie, customer));
		newRecord.record(Transaction.rent(myMovie1, customer));
		newRecord.record(Transaction.rent(myMovie2, customer));
		newRecord.record(Transaction.rent(myMovie1, customer));
		List<Transaction> result = newRecord.customerHistory(customer.getName());
		// Assert
		assertEquals(4, result.size());

	}

}
