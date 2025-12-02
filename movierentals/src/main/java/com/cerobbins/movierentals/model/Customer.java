
package com.cerobbins.movierentals.model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */
public class Customer {

	private String name;
	private String phone;
	private int id;
	private String email;
	private static final Set<Integer> usedIds = new HashSet<>();
	
	/**
	 * default no-arg constructor
	 */
	public Customer() {
	}

	/**
	 * @param name
	 * @param phone
	 * @param id
	 * @param email
	 */
	public Customer(String name, String phone, String email) {
		this.name = name;
		this.phone = phone;
		this.email = email;
		id = setID();
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) throws IllegalArgumentException {
		if(name == null) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		
		this.name = name;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @param phone the phone to set
	 */
	public void setPhone(String phone) throws IllegalArgumentException {
		if(phone == null) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		this.phone = phone;
	}

	/**
	 * @return the id
	 */
	public int getID() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public int setID() {
		Random rand = new Random();
		int uniqID;
		do {
			uniqID = 100000 + rand.nextInt(900000);
		} while (usedIds.contains(uniqID));
		return uniqID;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) throws IllegalArgumentException{
		if(email == null) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		
		this.email = email;
	}

	@Override
	public String toString() {
		return "Customer [name=" + name + ", phone=" + phone + ", id=" + id + ", email=" + email + "]";
	}
	
	
	
}
