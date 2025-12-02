
package com.cerobbins.movierentals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.cerobbins.movierentals.exceptions.QueueEmptyException;
import com.cerobbins.movierentals.model.Customer;
import com.cerobbins.movierentals.model.Movie;

/**
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */

public class MovieTest {

	@Test
	void testCreateMovie() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		// ACT

		// ASSERT
		assertEquals("Test Title", movieTest.getTitle());

	}

	@Test
	void testAvailableCopies() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		// ACT

		// ASSERT
		assertTrue(movieTest.hasAvailCopy());

	}

	@Test
	void testNoAvailableCopies() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 2);
		Customer customer = new Customer();
		// ACT
		movieTest.requestRental(customer);
		movieTest.requestRental(customer);
		// ASSERT
		assertFalse(movieTest.hasAvailCopy());

	}

	@Test
	void testGetTitle() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		// ACT
		movieTest.getTitle();
		// ASSERT
		assertEquals("Test Title", movieTest.getTitle());
	}

	@Test
	void testSetTitle() {
		// ARRANGE
		Movie movieTest = new Movie();
		// ACT
		movieTest.setTitle("Test Title");
		// ASSERT
		assertEquals("Test Title", movieTest.getTitle());

	}

	@Test
	void testGetReleaseYear() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		// ACT
		movieTest.setGenre("Drama");
		// ASSERT
		assertEquals("Drama", movieTest.getGenre());

	}

	@Test
	void testSetReleaseYear() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		// ACT
		movieTest.setReleaseYear(2025);
		// ASSERT
		assertEquals(2025, movieTest.getReleaseYear());

	}

	@Test
	void testSetIdInRange() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		// ACT

		// ASSERT
		assertEquals(true, (movieTest.getId() > 10000000 && movieTest.getId() < 99999999));

	}

	@Test
	void testGetWaitlist() throws QueueEmptyException {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 0);
		Customer customer = new Customer("Test Name", "Test Phone", "Test Email");
		// ACT
		movieTest.requestRental(customer);

		// ASSERT
		assertEquals("[Customer [name=Test Name, phone=Test Phone, id=" + customer.getID() + ", email=Test Email]]",
				movieTest.getWaitlist());

	}

	@Test
	void testRequestRental() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 22);
		Customer customer = new Customer();
		// ACT

		// ASSERT
		assertTrue(movieTest.requestRental(customer));

	}

	@Test
	void testZeroCopiesLeft() {
		// ARRANGE
		Movie movieTest = new Movie("Test Title", "Test Genre", 2015, 2);
		Customer customer = new Customer();
		// ACT
		movieTest.requestRental(customer);
		movieTest.requestRental(customer);
		// ASSERT
		assertFalse(movieTest.hasAvailCopy());
	}

}
