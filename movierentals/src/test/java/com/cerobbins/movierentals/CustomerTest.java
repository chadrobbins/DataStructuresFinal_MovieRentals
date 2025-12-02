package com.cerobbins.movierentals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.cerobbins.movierentals.model.Customer;

public class CustomerTest {

	@Test
	void testCreateCustomerNoArgs() {
		// ARRANGE
		Customer customer = new Customer();
		// ACT

		// ASSERT
		assertEquals("Customer [name=null, phone=null, id=0, email=null]", customer.toString());

	}

	@Test
	void testCreateCustomerWithArgs() {
		// ARRANGE
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// ACT

		// ASSERT
		assertEquals(
				"Customer [name=Test Name, phone=555-111-0123, id=" + customer.getID() + ", email=email@email.com]",
				customer.toString());
	}

	@Test
	void testGetName() {
		// ARRANGE
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// ACT

		// ASSERT
		assertEquals("Test Name", customer.getName());
	}

	@Test
	void testSetName() {
		// ARRANGE
		Customer customer = new Customer();
		// ACT
		customer.setName("Test");
		// ASSERT
		assertEquals(customer.getName(), "Test");
	}

	@Test
	void testSetNameThrowsException() throws IllegalArgumentException {
		// ARRANGE
		Customer customer = new Customer();
		// ACT

		// ASSERT
		assertThrows(IllegalArgumentException.class, () -> customer.setName(null));
	}

	@Test
	void testGetPhone() {
		// ARRANGE
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// ACT

		// ASSERT
		assertEquals("555-111-0123", customer.getPhone());

	}

	@Test
	void testSetPhone() {
		// ARRANGE
		Customer customer = new Customer();
		// ACT
		customer.setPhone("555-111-2232");
		// ASSERT
		assertEquals("555-111-2232", customer.getPhone());
	}

	@Test
	void testSetPhoneThrowsException() throws IllegalArgumentException {
		// ARRANGE
		Customer customer = new Customer();
		// ACT

		// ASSERT
		assertThrows(IllegalArgumentException.class, () -> customer.setPhone(null));

	}

	@Test
	void testSetIDInRange() {
		// ARRANGE
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// ACT

		// ASSERT
		assertTrue(customer.getID() > 100000 && customer.getID() < 999999);

	}

	@Test
	void testGetEmail() {
		// ARRANGE
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// ACT

		// ASSERT
		assertEquals("email@email.com", customer.getEmail());
	}

	@Test
	void testSetEmail() {
		// ARRANGE
		Customer customer = new Customer();
		// ACT
		customer.setEmail("email@email.com");
		// ASSERT
		assertEquals("email@email.com", customer.getEmail());
	}

	@Test
	void testGetEmailThrowsException() throws IllegalArgumentException {
		// ARRANGE
		Customer customer = new Customer();
		// ACT

		// ASSERT
		assertThrows(IllegalArgumentException.class, () -> customer.setEmail(null));
	}

	@Test
	void testToString() {
		// ARRANGE
		Customer customer = new Customer("Test Name", "555-111-0123", "email@email.com");
		// ACT

		// ASSERT
		assertEquals(
				"Customer [name=Test Name, phone=555-111-0123, id=" + customer.getID() + ", email=email@email.com]",
				customer.toString());

	}

}
