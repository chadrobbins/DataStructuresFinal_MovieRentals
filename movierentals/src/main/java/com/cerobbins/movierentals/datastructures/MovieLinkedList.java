
package com.cerobbins.movierentals.datastructures;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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
public class MovieLinkedList {

	// Attributes
	private MovieNode head;
	private int size;

	// Head/front of type Node
	private class MovieNode {
		Movie data;
		MovieNode next;

		MovieNode(Movie data) {
			this.data = data;
		}
	}

	// Constructors
	public MovieLinkedList() {
		size = 0;
	}

	// Methods

	/**
	 * Comparator for
	 */
	private static final Comparator<Movie> BY_TITLE = Comparator.comparing(movie -> {
		String title = (movie.getTitle() == null) ? "" : movie.getTitle();
		return title.toLowerCase();
	});


	/**
	 * Checks if the List is full
	 * 
	 * Big-O: O(1)
	 * 
	 * @return if list is full
	 */
	public boolean isFull() {
		return false;
	}

	/**
	 * Checks if the List is empty
	 * 
	 * Big-O: O(1)
	 * 
	 * @return if list is empty
	 */
	public boolean isEmpty() {
		return (size == 0);
	}

	/**
	 * 
	 * @return size of linked list
	 */
	public int size() {
		return size;
	}

	/**
	 * Insertion sort algarithm to sort movies in alphabetical order
	 * 
	 * Big-O: O(n)
	 * 
	 * @param inMovie
	 */
	public void insertSort(Movie inMovie) {
		if (inMovie == null)
			return;
		
		MovieNode node = new MovieNode(inMovie);

		if (head == null || BY_TITLE.compare(inMovie, head.data) <= 0) {
			node.next = head;
			head = node;
			size++;
			return;
		}

		MovieNode currentNode = head;
		while (currentNode.next != null && BY_TITLE.compare(inMovie, currentNode.next.data) > 0) {
			currentNode = currentNode.next;

		}
		
		node.next = currentNode.next;
		currentNode.next = node;
		size++;
	}

	/**
	 * Finds the first movie with a matching title
	 * 
	 * Big-O: O(n)
	 * 
	 * @param inTitle
	 * @return null if no matching title found.
	 */
	public Movie findTitle(String inTitle) {
		if (inTitle == null)
			return null;
		String movieTitle = inTitle.toLowerCase();
		MovieNode currentNode = head;
		while (currentNode != null) {
			String curr = currentNode.data.getTitle();
			if (curr != null && curr.toLowerCase().equals(movieTitle))
				return currentNode.data;
			currentNode = currentNode.next;
		}
		return null;
	}

	/**
	 * Removes the first movie with the inputted title Returns true if removed;
	 * falsse if not found
	 * 
	 * Big-O: O(n)
	 * 
	 * @param inTitle
	 * @return
	 */
	public boolean removeTitle(String inTitle) {
		if (head == null)
			return false;
		if (inTitle == null)
			return false;

		// Head match
		if (equalsIgnoreCaseSafe(head.data.getTitle(), inTitle)) {
			head = head.next;
			size--;
			return true;
		}

		// Interior match
		MovieNode currentNode = head;
		while (currentNode.next != null) {
			if (equalsIgnoreCaseSafe(currentNode.next.data.getTitle(), inTitle)) {
				currentNode.next = currentNode.next.next;
				size--;
				return true;
			}
			currentNode = currentNode.next;
		}
		return false;
	}

	/**
	 * Compares two strings and ignores the case
	 * 
	 * @param compareA
	 * @param compareB
	 * @return
	 */
	private boolean equalsIgnoreCaseSafe(String compareA, String compareB) {
		if (compareA == null || compareB == null)
			return false;
		return compareA.equalsIgnoreCase(compareB);
	}

	

	/**
	 * Return as a Array list to help with testing
	 * 
	 * @return List of Movies
	 */
	public List<Movie> toList() {
		List<Movie> out = new ArrayList<>(size);
		MovieNode currentNode = head;
		while (currentNode != null) {
			out.add(currentNode.data);
			currentNode = currentNode.next;
		}
		return out;
	}
	
	

}
