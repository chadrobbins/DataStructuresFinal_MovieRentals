package com.cerobbins.movierentals.datastructures;

import java.util.LinkedList;

import com.cerobbins.movierentals.exceptions.QueueEmptyException;
import com.cerobbins.movierentals.exceptions.QueueEmptyExcetoin;
import com.cerobbins.movierentals.exceptions.StackEmptyException;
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

public class WaitlistQueue {

	private LinkedList<Customer> waitlist;
	
	/**
	 * Create a new Linked List Queue
	 */
	public WaitlistQueue() {
		waitlist = new LinkedList<>();
	}
	
	/**
	 * Checks if the queue is Empty
	 * @return If queue is empty
	 */
	public boolean isEmpty() {
		return waitlist.isEmpty();
	}

	/**
	 * Current number of items in the queue
	 * @return Returns number of elements in the queue
	 */
	public int size() {
		return waitlist.size();
	}

	/**
	 * 
	 * @return Returns element at head of queue
	 * @throws StackEmptyException
	 */
	public Customer peek() throws QueueEmptyException {
		if (waitlist.size() == 0) {
			throw new QueueEmptyException();
		}
		return waitlist.getFirst();
	}

	/**
	 * Removes and returns the front item
	 * @return Removes and returns element at head of queue
	 * @throws QueueEmptyException
	 */
	public Customer dequeue() throws QueueEmptyException {
		if (waitlist.size() == 0) {
			throw new QueueEmptyException();
		}
		return waitlist.removeFirst();
	}

	/**
	 * Adds item to tail of the queue
	 * 
	 * @param item at the tail of queue
	 * QueueFullException - not needed as there is not a fixed
	 * size of a LinkedList
	 */
	public void enqueue(Customer item) {
		if (item == null) throw new IllegalArgumentException("Customer is null");
		waitlist.addLast(item);
	}

	/**
	 * Prints queue
	 * 
	 * @return Returns list of queue items from head to tail one per line (eg Item1
	 *         Item2 Item3 ...)
	 * @throws QueueEmptyExcetoin if queue is empty, throws exception
	 */
	public String printQueue() throws QueueEmptyException {
		String queueString = new String();
		if (waitlist.size() == 0) {
			throw new QueueEmptyException();
		}
		queueString = waitlist.toString();
		return queueString;
	}

	@Override
	public String toString() {
		return "WaitlistQueue [waitlist=" + waitlist + "]";
	}


	
	
}

