package com.cerobbins.movierentals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.cerobbins.movierentals.model.Customer;
import com.cerobbins.movierentals.model.Movie;
import com.cerobbins.movierentals.model.Transaction;

/**
 * @author chadrobbins - cerobbins@dmacc.edu Nov 8, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */

public class TransactionTest {

	@Test
	void testNewTransactionRent() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer();
		// Act
		Transaction myTransaction = Transaction.rent(myMovie, customer);
		// Assert
		assertEquals(Transaction.Type.RENT, myTransaction.getType());
		assertNotNull(myTransaction.getTimeStamp());
	}

	@Test
	void testNewRentMovie() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.rent(myMovie, customer);
		// Assert
		assertEquals(Transaction.Type.RENT, myTransaction.getType());
		assertNotNull(myTransaction.getTimeStamp());
	}

	@Test
	void testReturnMovie() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.returnMovie(myMovie, customer);
		// Assert
		assertEquals(Transaction.Type.RETURN, myTransaction.getType());
		assertNotNull(myTransaction.getTimeStamp());

	}

	@Test
	void testAutoAssignedWaitlist() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertEquals(Transaction.Type.AUTO_ASSIGN_FROM_WAITLIST, myTransaction.getType());
		assertNotNull(myTransaction.getTimeStamp());
	}

	@Test
	void testGetType() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertEquals(Transaction.Type.AUTO_ASSIGN_FROM_WAITLIST, myTransaction.getType());
	}

	@Test
	void testGetMovieId() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertNotNull(myTransaction.getMovieID());
	}

	@Test
	void testGetMovieTitle() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertEquals("Test Title", myTransaction.getMovieTitle());
	}

	@Test
	void testGetCustomerID() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertNotNull(myTransaction.getCustomerId());
	}
	
	@Test
	void testGetCustomerName() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertNotNull(myTransaction.getCustomerName());
	}

	@Test
	void testGetTimeStamp() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		// Assert
		assertNotNull(myTransaction.getTimeStamp());
	}

	@Test
	void testToString() {
		// Arrange
		Movie myMovie = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// Act
		Transaction myTransaction = Transaction.autoAssigned(myMovie, customer);
		String expected = "Transaction [type=AUTO_ASSIGN_FROM_WAITLIST, movieID=" + myTransaction.getMovieID()
				+ ", movieTitle=Test Title, custName=Test Name, customerId=" + myTransaction.getCustomerId() + ", timeStamp="
				+ myTransaction.getTimeStamp() + "]";
		// Assert
		assertEquals(expected, myTransaction.toString());
	}
}
