package com.cerobbins.movierentals.gui.model;

/**
 * 
 * Rent Movie Frame to check out a movie from the catelog
 * 
 * @author chadrobbins - cerobbins@dmacc.edu Nov 1, 2025 OS: macOS 15.6.1 IDE:
 *         Eclipse 4.20.0 Copyright : This is my own original work based on
 *         specifications issued by our instructor Academic Honesty: I attest
 *         that this is my original work. I have not used unauthorized source
 *         code, either modified or unmodified, nor used generative AI as a
 *         final draft. I have not given other fellow student(s) access to my
 *         program.
 */

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.cerobbins.movierentals.datastructures.MovieLinkedList;
import com.cerobbins.movierentals.datastructures.WaitlistQueue;
import com.cerobbins.movierentals.gui.MovieApp;
import com.cerobbins.movierentals.model.Customer;
import com.cerobbins.movierentals.model.Movie;
import com.cerobbins.movierentals.model.Transaction;
import com.cerobbins.movierentals.serviceclasses.TransactionHistory;

import java.awt.GridBagLayout;
import javax.swing.JButton;
import java.awt.GridBagConstraints;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Insets;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ReturnMovieFrame extends JFrame {

	private JPanel contentPane;
	private JTextField movieTitleInput;
	private JTextField custNameInput;


	/**
	 * Create the frame.
	 */
	public ReturnMovieFrame(MovieLinkedList movieList, WaitlistQueue waitlist, TransactionHistory txnHistory) {

		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 188);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[] { 0, 0, 126, 119, 113, 70, 0 };
		gbl_contentPane.rowHeights = new int[] { 0, 0, 0, 0, 0, 0 };
		gbl_contentPane.columnWeights = new double[] { 0.0, 0.0, 1.0, 0.0, 1.0, 1.0, Double.MIN_VALUE };
		gbl_contentPane.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPane.setLayout(gbl_contentPane);

		// Button to go back to MovieApp.java "Home"
		JButton homeBtn = new JButton("Home");
		homeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReturnMovieFrame.this.dispose();
			}
		});
		GridBagConstraints gbc_homeBtn = new GridBagConstraints();
		gbc_homeBtn.insets = new Insets(0, 0, 5, 5);
		gbc_homeBtn.gridx = 1;
		gbc_homeBtn.gridy = 0;
		contentPane.add(homeBtn, gbc_homeBtn);

		JLabel returnHeader = new JLabel("Return Movie");
		GridBagConstraints gbc_returnHeader = new GridBagConstraints();
		gbc_returnHeader.gridwidth = 2;
		gbc_returnHeader.insets = new Insets(0, 0, 5, 5);
		gbc_returnHeader.gridx = 2;
		gbc_returnHeader.gridy = 0;
		contentPane.add(returnHeader, gbc_returnHeader);

		JLabel movieTitleLbl = new JLabel("Movie Title: ");
		GridBagConstraints gbc_movieTitleLbl = new GridBagConstraints();
		gbc_movieTitleLbl.anchor = GridBagConstraints.EAST;
		gbc_movieTitleLbl.insets = new Insets(0, 0, 5, 5);
		gbc_movieTitleLbl.gridx = 1;
		gbc_movieTitleLbl.gridy = 2;
		contentPane.add(movieTitleLbl, gbc_movieTitleLbl);

		movieTitleInput = new JTextField();
		GridBagConstraints gbc_movieTitleInput = new GridBagConstraints();
		gbc_movieTitleInput.insets = new Insets(0, 0, 5, 5);
		gbc_movieTitleInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_movieTitleInput.gridx = 2;
		gbc_movieTitleInput.gridy = 2;
		contentPane.add(movieTitleInput, gbc_movieTitleInput);
		movieTitleInput.setColumns(10);

		JButton submitBtn = new JButton("Submit");
		submitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String title = movieTitleInput.getText().trim();
				String custName = custNameInput.getText().trim();

				try {
					// Validate if Title has entered text
					if (title.isEmpty()) {
						JOptionPane.showMessageDialog(ReturnMovieFrame.this, "Title is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						movieTitleInput.requestFocus();
						return;
					}
					// Validate if CustomerName has entered text
					if (custName.isEmpty()) {
						JOptionPane.showMessageDialog(ReturnMovieFrame.this, "Customer Name is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						custNameInput.requestFocus();
						return;
					}

					// Create Movie Object by Title
					Movie movie = new Movie();
					Customer cust = new Customer();

					// Find the Movie title
					if (movieList.findTitle(title) != null) {
						movie = movieList.findTitle(title);
						// Create the Transaction
						txnHistory.record(Transaction.returnMovie(movie, cust));
					} else {
						JOptionPane.showMessageDialog(ReturnMovieFrame.this,
								"Could not find a Movie Title by that name.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						return;
					}

					// ------REMOVE: THIS IS JUST FOR TESTING---------
					System.out.println("-------------------------------------");
					System.out.println(movie.getTitle() + " Returned! Available Copies: " + movie.getAvailableCopies());
					System.out.println(txnHistory.toString());
					
				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(ReturnMovieFrame.this, "Could not return Movie: " + ex.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			}

		});

		JLabel custNameLbl = new JLabel("Customer Name: ");
		GridBagConstraints gbc_custNameLbl = new GridBagConstraints();
		gbc_custNameLbl.anchor = GridBagConstraints.EAST;
		gbc_custNameLbl.insets = new Insets(0, 0, 5, 5);
		gbc_custNameLbl.gridx = 3;
		gbc_custNameLbl.gridy = 2;
		contentPane.add(custNameLbl, gbc_custNameLbl);

		custNameInput = new JTextField();
		custNameInput.setColumns(10);
		GridBagConstraints gbc_custNameInput = new GridBagConstraints();
		gbc_custNameInput.insets = new Insets(0, 0, 5, 5);
		gbc_custNameInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_custNameInput.gridx = 4;
		gbc_custNameInput.gridy = 2;
		contentPane.add(custNameInput, gbc_custNameInput);

		GridBagConstraints gbc_submitBtn = new GridBagConstraints();
		gbc_submitBtn.insets = new Insets(0, 0, 5, 5);
		gbc_submitBtn.gridx = 4;
		gbc_submitBtn.gridy = 3;
		contentPane.add(submitBtn, gbc_submitBtn);
	}

}
