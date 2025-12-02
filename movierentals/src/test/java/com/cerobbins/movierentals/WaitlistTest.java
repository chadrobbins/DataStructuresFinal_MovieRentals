
package com.cerobbins.movierentals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.cerobbins.movierentals.datastructures.WaitlistQueue;
import com.cerobbins.movierentals.exceptions.QueueEmptyException;
import com.cerobbins.movierentals.model.Customer;

/**
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */
public class WaitlistTest {

	@Test
	void testCreateWaitlistQueue() {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		// Act
		// Assert
		assertTrue(customerQueue.isEmpty());

	}

	@Test
	void testIsEmptyTrue() {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		// Act
		// Assert
		assertTrue(customerQueue.isEmpty());
	}

	@Test
	void testIsEmptyFalse() {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		Customer customer = new Customer();
		Customer customer2 = new Customer();
		// Act
		customerQueue.enqueue(customer);
		customerQueue.enqueue(customer2);
		// Assert
		assertFalse(customerQueue.isEmpty());
	}

	@Test
	void testEnqueue() throws QueueEmptyException {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		Customer customer = new Customer();
		Customer customer2 = new Customer();
		// Act
		customerQueue.enqueue(customer);
		customerQueue.enqueue(customer2);
		// Assert
		assertEquals(customer, customerQueue.peek());
	}

	@Test
	void testDeWaitlistQueue() throws QueueEmptyException {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		Customer customer = new Customer();
		Customer customer2 = new Customer();
		Customer customer3 = new Customer();
		// Act
		customerQueue.enqueue(customer);
		customerQueue.enqueue(customer2);
		customerQueue.enqueue(customer3);
		customerQueue.dequeue();
		// Assert
		assertEquals(customer2, customerQueue.peek());

	}

	@Test
	void testDeWaitlistQueueEmptyException() throws QueueEmptyException {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		// Act
		// Assert
		assertThrows(QueueEmptyException.class, () -> customerQueue.peek());
	}

	@Test
	void testSizeNotZero() {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		Customer customer = new Customer();
		Customer customer2 = new Customer();
		Customer customer3 = new Customer();
		int expected = 3;
		// Act
		customerQueue.enqueue(customer);
		customerQueue.enqueue(customer2);
		customerQueue.enqueue(customer3);
		// Assert
		assertEquals(expected, customerQueue.size());
	}

	@Test
	void testPeek() throws QueueEmptyException {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		Customer customer = new Customer();
		Customer customer2 = new Customer();
		Customer customer3 = new Customer();
		// Act
		customerQueue.enqueue(customer);
		customerQueue.enqueue(customer2);
		customerQueue.enqueue(customer3);
		customerQueue.dequeue();
		// Assert
		assertEquals(customer2, customerQueue.peek());
	}

	@Test
	void testPeekEmptyException() {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		// Act

		// Assert
		assertThrows(QueueEmptyException.class, () -> customerQueue.peek());
	}

	@Test
	void testPrintWaitlistQueue() throws QueueEmptyException {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		Customer customer = new Customer("Test1", "Phone1", "Email1");
		Customer customer2 = new Customer("Test2", "Phone2", "Email2");
		String expected = "[Customer [name=Test1, phone=Phone1, id=" + customer.getID()
				+ ", email=Email1], Customer [name=Test2, phone=Phone2, id=" + customer2.getID() + ", email=Email2]]";
		// Act
		customerQueue.enqueue(customer);
		customerQueue.enqueue(customer2);
		// Assert
		assertEquals(expected, customerQueue.printQueue());
	}

	@Test
	void testPrintWaitlistQueueEmptyException() {
		// Arrange
		WaitlistQueue customerQueue = new WaitlistQueue();
		// Act

		// Assert
		assertThrows(QueueEmptyException.class, () -> customerQueue.peek());

	}
}
