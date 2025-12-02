package com.cerobbins.movierentals.model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import com.cerobbins.movierentals.datastructures.WaitlistQueue;
import com.cerobbins.movierentals.exceptions.QueueEmptyException;

/**
 * Represents a single movie title in inventory and manages copy counts + a
 * waitlist (queue) of customers when out of stock
 * 
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 * 
 */

public class Movie {

	private int id;
	private String title;
	private String genre;
	private int releaseYear;
	private int totalCopies;
	private int availableCopies;
	private WaitlistQueue waitlist = new WaitlistQueue();
	private static final Set<Integer> usedIds = new HashSet<>();

	/**
	 * Default no-arg constructor
	 */
	public Movie() {

	}

	/**
	 * Constructor
	 * 
	 * @param id
	 * @param title
	 * @param genre
	 * @param releaseYear
	 * @param totalCopies
	 */
	public Movie(String title, String genre, int releaseYear, int totalCopies) {
		this.id = setID();
		this.title = title;
		this.genre = genre;
		this.releaseYear = releaseYear;
		this.totalCopies = totalCopies;

		if (totalCopies < 0) {
			throw new IllegalArgumentException("Total copies cannot be negative");
		}

		availableCopies = totalCopies;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the genre
	 */
	public String getGenre() {
		return genre;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @param genre the genre to set
	 */
	public void setGenre(String genre) {
		this.genre = genre;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the releaseYear
	 */
	public int getReleaseYear() {
		return releaseYear;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @param releaseYear the releaseYear to set
	 */
	public void setReleaseYear(int releaseYear) {
		this.releaseYear = releaseYear;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the totalCopies
	 */
	public int getTotalCopies() {
		return totalCopies;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @param totalCopies the totalCopies to set
	 */
	public void setTotalCopies(int totalCopies) {
		this.totalCopies = totalCopies;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the id
	 */
	public int getId() {
		return id;
	}

	/**
	 * 
	 * @return id - random 8 digit unique code
	 */
	private int setID() {
		Random rand = new Random();
		int uniqID;
		do {
			uniqID = 10000000 + rand.nextInt(90000000);
		} while (usedIds.contains(uniqID));
		return uniqID;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the availableCopies
	 */
	public int getAvailableCopies() {
		return availableCopies;
	}

	/**
	 * Big-O: O(1)
	 * 
	 * @return the waitlist
	 * @throws QueueEmptyException
	 */
	public String getWaitlist() throws QueueEmptyException {
		return waitlist.printQueue();

	}

	/**
	 * 
	 * @return true if copies are available
	 */
	public boolean hasAvailCopy() {
		return (availableCopies > 0);
	}

	/**
	 * 
	 * @param customer
	 * @return
	 */
	public boolean requestRental(Customer customer) {
		if (availableCopies > 0) {
			availableCopies--;
			return true;
		} else {
			waitlist.enqueue(customer);
			return false;
		}
	}
	
	/**
	 * Return a movie to the linkedList
	 */
	public void returnMovie() {
		availableCopies++;
	}

	@Override
	public String toString() {
		return "Movie [id=" + id + ", title=" + title + ", genre=" + genre + ", releaseYear=" + releaseYear
				+ ", totalCopies=" + totalCopies + ", availableCopies=" + availableCopies + ", waitlist=" + waitlist
				+ "]\n";
	}
	
	

}
