package com.cerobbins.movierentals.gui.model;

/**
 * 
 * Frame to add a new movie to the catalog
 * 
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.cerobbins.movierentals.datastructures.MovieLinkedList;
import com.cerobbins.movierentals.datastructures.WaitlistQueue;
import com.cerobbins.movierentals.gui.MovieApp;
import com.cerobbins.movierentals.model.Movie;
import com.cerobbins.movierentals.serviceclasses.TransactionHistory;

import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AddMovieFrame extends JFrame {

	private JPanel contentPane;
	private JTextField movieTitleInput;
	private JTextField genreInput;
	private JTextField yearInput;

	/**
	 * Create the frame.
	 */
	public AddMovieFrame(MovieLinkedList movieList, WaitlistQueue waitlist, TransactionHistory txnHistory) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[] { 0, 0, 0, 0, 0, 0, 0 };
		gbl_contentPane.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_contentPane.columnWeights = new double[] { 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, Double.MIN_VALUE };
		gbl_contentPane.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPane.setLayout(gbl_contentPane);

		// Button to go back to MovieApp.java "Home"
		JButton homeBtn = new JButton("Home");
		homeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddMovieFrame.this.dispose();
			}
		});
		GridBagConstraints gbc_homeBtn = new GridBagConstraints();
		gbc_homeBtn.insets = new Insets(0, 0, 5, 5);
		gbc_homeBtn.gridx = 2;
		gbc_homeBtn.gridy = 1;
		contentPane.add(homeBtn, gbc_homeBtn);

		JLabel addMovieHeader = new JLabel("Add Movie to Inventory");
		GridBagConstraints gbc_addMovieHeader = new GridBagConstraints();
		gbc_addMovieHeader.insets = new Insets(0, 0, 5, 5);
		gbc_addMovieHeader.gridx = 3;
		gbc_addMovieHeader.gridy = 1;
		contentPane.add(addMovieHeader, gbc_addMovieHeader);

		JLabel titleLbl = new JLabel("Movie Title: ");
		titleLbl.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_titleLbl = new GridBagConstraints();
		gbc_titleLbl.anchor = GridBagConstraints.EAST;
		gbc_titleLbl.insets = new Insets(0, 0, 5, 5);
		gbc_titleLbl.gridx = 2;
		gbc_titleLbl.gridy = 2;
		contentPane.add(titleLbl, gbc_titleLbl);

		movieTitleInput = new JTextField();
		GridBagConstraints gbc_movieTitleInput = new GridBagConstraints();
		gbc_movieTitleInput.insets = new Insets(0, 0, 5, 5);
		gbc_movieTitleInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_movieTitleInput.gridx = 3;
		gbc_movieTitleInput.gridy = 2;
		contentPane.add(movieTitleInput, gbc_movieTitleInput);
		movieTitleInput.setColumns(10);

		JLabel genreLbl = new JLabel("Genre: ");
		genreLbl.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_genreLbl = new GridBagConstraints();
		gbc_genreLbl.anchor = GridBagConstraints.EAST;
		gbc_genreLbl.insets = new Insets(0, 0, 5, 5);
		gbc_genreLbl.gridx = 2;
		gbc_genreLbl.gridy = 3;
		contentPane.add(genreLbl, gbc_genreLbl);

		genreInput = new JTextField();
		GridBagConstraints gbc_genreInput = new GridBagConstraints();
		gbc_genreInput.insets = new Insets(0, 0, 5, 5);
		gbc_genreInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_genreInput.gridx = 3;
		gbc_genreInput.gridy = 3;
		contentPane.add(genreInput, gbc_genreInput);
		genreInput.setColumns(10);

		JLabel releaseYearLbl = new JLabel("Release Year: ");
		releaseYearLbl.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_releaseYearLbl = new GridBagConstraints();
		gbc_releaseYearLbl.anchor = GridBagConstraints.EAST;
		gbc_releaseYearLbl.insets = new Insets(0, 0, 5, 5);
		gbc_releaseYearLbl.gridx = 2;
		gbc_releaseYearLbl.gridy = 4;
		contentPane.add(releaseYearLbl, gbc_releaseYearLbl);

		yearInput = new JTextField();
		GridBagConstraints gbc_yearInput = new GridBagConstraints();
		gbc_yearInput.insets = new Insets(0, 0, 5, 5);
		gbc_yearInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_yearInput.gridx = 3;
		gbc_yearInput.gridy = 4;
		contentPane.add(yearInput, gbc_yearInput);
		yearInput.setColumns(10);

		JLabel totalCopiesLbl = new JLabel("Total Copies: ");
		totalCopiesLbl.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_totalCopiesLbl = new GridBagConstraints();
		gbc_totalCopiesLbl.insets = new Insets(0, 0, 5, 5);
		gbc_totalCopiesLbl.gridx = 2;
		gbc_totalCopiesLbl.gridy = 5;
		contentPane.add(totalCopiesLbl, gbc_totalCopiesLbl);

		JSpinner copiesInput = new JSpinner();
		GridBagConstraints gbc_copiesInput = new GridBagConstraints();
		gbc_copiesInput.insets = new Insets(0, 0, 5, 5);
		gbc_copiesInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_copiesInput.gridx = 3;
		gbc_copiesInput.gridy = 5;
		contentPane.add(copiesInput, gbc_copiesInput);

		/**
		 * Clear button to clear all text fields
		 */
		JButton clearBtn = new JButton("Clear");
		clearBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				movieTitleInput.setText("");
				genreInput.setText("");
				yearInput.setText("");
				copiesInput.setValue(0);
			}
		});
		GridBagConstraints gbc_clearBtn = new GridBagConstraints();
		gbc_clearBtn.insets = new Insets(0, 0, 5, 5);
		gbc_clearBtn.gridx = 2;
		gbc_clearBtn.gridy = 6;
		contentPane.add(clearBtn, gbc_clearBtn);

		/**
		 * Submit button to build a movie with the gathered input above build Movie
		 * object, add to MovieLinkedList by insertSort
		 */
		JButton submitBtn = new JButton("Submit to Inventory");
		submitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					String title = movieTitleInput.getText().trim();
					String genre = genreInput.getText().trim();
					String yearText = yearInput.getText().trim();
					int copies = (Integer) copiesInput.getValue();

					// Validate if Title has entered text
					if (title.isEmpty()) {
						JOptionPane.showMessageDialog(AddMovieFrame.this, "Title is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						movieTitleInput.requestFocus();
						return;
					}

					// Validate if Genre has entered text
					if (genre.isEmpty()) {
						JOptionPane.showMessageDialog(AddMovieFrame.this, "Genre is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						genreInput.requestFocus();
						return;
					}

					// Validate if year has entered text and valid year
					if (yearText.isEmpty()) {
						JOptionPane.showMessageDialog(AddMovieFrame.this, "Year is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						yearInput.requestFocus();
						return;
					}
					// Validate if year has a numeric value
					int year;
					try {
						year = Integer.parseInt(yearText);
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(AddMovieFrame.this, "Year must be Numeric Value.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						yearInput.requestFocus();
						return;
					}
					// Validate if year is within a reasonable range
					int currentYear = Integer.parseInt(yearText);
					if (currentYear <= 1000 || currentYear >= 9999) {
						JOptionPane.showMessageDialog(AddMovieFrame.this, "Valid Year (YYYY) is required.",
								"Validation", JOptionPane.WARNING_MESSAGE);
						yearInput.requestFocus();
						return;
					}

					/**
					 * Validate if there are actually any copies being entered must be above 0 or
					 * transaction is not necessary
					 */
					if (copies <= 0) {
						JOptionPane.showMessageDialog(AddMovieFrame.this, "Copies must be greater than 0.",
								"Validation", JOptionPane.WARNING_MESSAGE);
						movieTitleInput.requestFocus();
						return;
					}

					// Create Movie Object
					Movie movie = new Movie(title, genre, year, copies);

					movieList.insertSort(movie);

					// ------REMOVE: THIS IS JUST FOR TESTING---------
					System.out.println("Movie Added! Current List: " + movieList.toList());

				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(AddMovieFrame.this, "Could not add Movie: " + ex.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		GridBagConstraints gbc_submitBtn = new GridBagConstraints();
		gbc_submitBtn.insets = new Insets(0, 0, 5, 5);
		gbc_submitBtn.gridx = 3;
		gbc_submitBtn.gridy = 6;
		contentPane.add(submitBtn, gbc_submitBtn);
	}

}
