package com.cerobbins.movierentals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.cerobbins.movierentals.datastructures.MovieLinkedList;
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
public class MovieListTest {

	@Test
	void createLinkedList() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		// Act
		
		// Assert
		assertTrue(myList.isEmpty());
	}
	
	@Test
	void testIsEmptyTrue() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		// Act
		
		// Assert
		assertTrue(myList.isEmpty());
	}
	
	@Test
	void testIsEmptyFalse() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2015, 22);
		// Act
		myList.insertSort(movieTest);
		// Assert
		assertFalse(myList.isEmpty());
	}
	
	@Test
	void testIsFullFalse() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		// Act
		
		// Assert
		assertFalse(myList.isFull());
	}
	
	@Test
	void testSizeEmpty() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		// Act
		int expect = 0;
		// Assert
		assertEquals(expect, myList.size());
	}
	
	@Test
	void testSizeAddData() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest3);
		myList.insertSort(movieTest2);
		myList.insertSort(movieTest);
		int expect = 3;
		// Assert
		assertEquals(expect, myList.size());
	}
	
	
	
	@Test
	void testInsertSortOrdered() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest);
		myList.insertSort(movieTest2);
		myList.insertSort(movieTest3);
		
		List<Movie> actual = myList.toList();
		// Assert
		assertEquals(movieTest3, actual.get(2));
	}
	
	@Test
	void testInsertSortOutOfOrder() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest3);
		myList.insertSort(movieTest);
		myList.insertSort(movieTest2);
		
		List<Movie> actual = myList.toList();
		// Assert
		assertEquals(movieTest, actual.get(0));
	}
	
	@Test
	void testInsertSortNull() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		// Act
		myList.insertSort(null);
		// Assert
		assertEquals(0, myList.size());
		assertNull(myList.findTitle("Test"));
		
	}
	
	@Test
	void testRemoveTitle() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest3);
		myList.insertSort(movieTest);
		myList.insertSort(movieTest2);
		
		// Assert
		assertTrue(myList.removeTitle("Avatar"));
		assertEquals(2, myList.size());
	}
	
	@Test
	void testRemoveTitleNull() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		// Act
		myList.removeTitle(null);
		// Assert
		assertEquals(0, myList.size());
		assertNull(myList.findTitle("Test"));
	}
	
	@Test
	void testRemoveTitleNotInList() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest3);
		myList.insertSort(movieTest);
		myList.insertSort(movieTest2);
		
		// Assert
		assertFalse(myList.removeTitle("Wicked"));
		assertEquals(3, myList.size());
	}
	
	@Test
	void testFindTitle() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest3);
		myList.insertSort(movieTest);
		myList.insertSort(movieTest2);
		
		// Assert
		assertEquals(movieTest, myList.findTitle("Avatar"));
		assertEquals(3, myList.size());
	}
	
	@Test
	void testFindTitleNotInList() {
		// Arrange
		MovieLinkedList myList = new MovieLinkedList();
		Movie movieTest = new Movie("Avatar", "SciFi", 2008, 10);
		Movie movieTest2 = new Movie("Barbie", "Comedy", 2023, 22);
		Movie movieTest3 = new Movie("Frankenstein", "Horror", 2025, 50);
		// Act
		myList.insertSort(movieTest3);
		myList.insertSort(movieTest);
		myList.insertSort(movieTest2);
		
		// Assert
		assertNull(myList.findTitle("Wicked"));
		assertEquals(3, myList.size());
	}
	
	
}
