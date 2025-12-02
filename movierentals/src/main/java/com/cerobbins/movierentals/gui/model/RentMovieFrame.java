package com.cerobbins.movierentals.gui.model;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.cerobbins.movierentals.datastructures.MovieLinkedList;
import com.cerobbins.movierentals.datastructures.WaitlistQueue;
import com.cerobbins.movierentals.exceptions.QueueEmptyException;
import com.cerobbins.movierentals.gui.MovieApp;
import com.cerobbins.movierentals.model.Customer;
import com.cerobbins.movierentals.model.Movie;
import com.cerobbins.movierentals.model.Transaction;
import com.cerobbins.movierentals.serviceclasses.TransactionHistory;

import java.awt.GridLayout;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import java.awt.GridBagConstraints;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Insets;

public class RentMovieFrame extends JFrame {

	private JPanel contentPane;
	private JTextField movieTitleInput;
	private JTextField customerNameInput;
	private JTextField customerPhoneInput;
	private JTextField customerEmailInput;



	/**
	 * Create the frame.
	 */
	public RentMovieFrame(MovieLinkedList movieList, WaitlistQueue waitlist, TransactionHistory txnHistory) {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 677, 288);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[] { 0, 0, 0, 0, 0, 0, 0 };
		gbl_contentPane.rowHeights = new int[] { 0, 0, 40, 40, 40, 0, 0 };
		gbl_contentPane.columnWeights = new double[] { 0.0, 0.0, 1.0, 1.0, 1.0, 1.0, Double.MIN_VALUE };
		gbl_contentPane.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPane.setLayout(gbl_contentPane);

		// Button to go back to MovieApp.java "Home"
		JButton homeBtn = new JButton("Home");
		homeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RentMovieFrame.this.dispose();
			}
		});
		GridBagConstraints gbc_homeBtn = new GridBagConstraints();
		gbc_homeBtn.insets = new Insets(0, 0, 5, 5);
		gbc_homeBtn.gridx = 1;
		gbc_homeBtn.gridy = 0;
		contentPane.add(homeBtn, gbc_homeBtn);

		JLabel rentHeader = new JLabel("Rent Movie");
		GridBagConstraints gbc_rentHeader = new GridBagConstraints();
		gbc_rentHeader.insets = new Insets(0, 0, 5, 5);
		gbc_rentHeader.gridx = 3;
		gbc_rentHeader.gridy = 0;
		contentPane.add(rentHeader, gbc_rentHeader);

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

		JLabel customeNameLbl = new JLabel("Customer Name: ");
		GridBagConstraints gbc_customeNameLbl = new GridBagConstraints();
		gbc_customeNameLbl.insets = new Insets(0, 0, 5, 5);
		gbc_customeNameLbl.anchor = GridBagConstraints.EAST;
		gbc_customeNameLbl.gridx = 3;
		gbc_customeNameLbl.gridy = 2;
		contentPane.add(customeNameLbl, gbc_customeNameLbl);

		customerNameInput = new JTextField();
		GridBagConstraints gbc_customerNameInput = new GridBagConstraints();
		gbc_customerNameInput.insets = new Insets(0, 0, 5, 5);
		gbc_customerNameInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_customerNameInput.gridx = 4;
		gbc_customerNameInput.gridy = 2;
		contentPane.add(customerNameInput, gbc_customerNameInput);
		customerNameInput.setColumns(10);

		JLabel customerPhoneLbl = new JLabel("Customer Phone:");
		GridBagConstraints gbc_customerPhoneLbl = new GridBagConstraints();
		gbc_customerPhoneLbl.anchor = GridBagConstraints.EAST;
		gbc_customerPhoneLbl.insets = new Insets(0, 0, 5, 5);
		gbc_customerPhoneLbl.gridx = 1;
		gbc_customerPhoneLbl.gridy = 3;
		contentPane.add(customerPhoneLbl, gbc_customerPhoneLbl);

		customerPhoneInput = new JTextField();
		customerPhoneInput.setColumns(10);
		GridBagConstraints gbc_customerPhoneInput = new GridBagConstraints();
		gbc_customerPhoneInput.insets = new Insets(0, 0, 5, 5);
		gbc_customerPhoneInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_customerPhoneInput.gridx = 2;
		gbc_customerPhoneInput.gridy = 3;
		contentPane.add(customerPhoneInput, gbc_customerPhoneInput);

		JLabel customerEmailLbl = new JLabel("Customer Email:");
		GridBagConstraints gbc_customerEmailLbl = new GridBagConstraints();
		gbc_customerEmailLbl.anchor = GridBagConstraints.EAST;
		gbc_customerEmailLbl.insets = new Insets(0, 0, 5, 5);
		gbc_customerEmailLbl.gridx = 3;
		gbc_customerEmailLbl.gridy = 3;
		contentPane.add(customerEmailLbl, gbc_customerEmailLbl);

		customerEmailInput = new JTextField();
		customerEmailInput.setColumns(10);
		GridBagConstraints gbc_customerEmailInput = new GridBagConstraints();
		gbc_customerEmailInput.insets = new Insets(0, 0, 5, 5);
		gbc_customerEmailInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_customerEmailInput.gridx = 4;
		gbc_customerEmailInput.gridy = 3;
		contentPane.add(customerEmailInput, gbc_customerEmailInput);

		/**
		 * Submit button passes information to transaction and transaction history Movie
		 * and Movie ID will subtract 1 from available quanties if there is no available
		 * copies, customer will get added to waitlist
		 * 
		 * Customer information will be stored in customer object
		 */

		JButton clearBtn = new JButton("Clear");
		clearBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				movieTitleInput.setText("");
				customerNameInput.setText("");
				customerPhoneInput.setText("");
				customerEmailInput.setText("");
			}
		});
		GridBagConstraints gbc_clearBtn = new GridBagConstraints();
		gbc_clearBtn.insets = new Insets(0, 0, 5, 5);
		gbc_clearBtn.gridx = 2;
		gbc_clearBtn.gridy = 4;
		contentPane.add(clearBtn, gbc_clearBtn);
		JButton submitBtn = new JButton("Submit");
		submitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String movieTitleText = movieTitleInput.getText().trim();
				String custNameText = customerNameInput.getText().trim();
				String custEmailText = customerEmailInput.getText().trim();
				String custPhoneText = customerPhoneInput.getText().trim();

				try {
					// Validate if Movie Title has entered text
					if (movieTitleText.isEmpty()) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Movie Title is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						movieTitleInput.requestFocus();
						return;
					}

					// Validate if Customer Name has entered text
					if (custNameText.isEmpty()) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Customer Name is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						customerNameInput.requestFocus();
						return;
					}

					// Validate if Customer Phone has entered text
					if (custPhoneText.isEmpty()) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Customer Phone is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						customerPhoneInput.requestFocus();
						return;
					}
					// Validate if Customer Phone is numeric
					long phone;
					try {
						phone = Long.parseLong(custPhoneText);
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Customer Phone must be Numeric Value.",
								"Validation", JOptionPane.WARNING_MESSAGE);
						customerPhoneInput.requestFocus();
						return;
					}
					// Validate if Customer Phone is 10 digits
					if (Long.parseLong(custPhoneText) <= 1000000000L || Long.parseLong(custPhoneText) >= 9999999999L) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Customer Phone invalid. Must be 10 digits",
								"Validation", JOptionPane.WARNING_MESSAGE);
						customerPhoneInput.requestFocus();
						return;
					}



					// Validate if Customer Email has entered text
					if (custEmailText.isEmpty()) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Customer Email is required.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						customerEmailInput.requestFocus();
						return;
					}

					// Validate if Customer Email has valid formatted text
					if (!custEmailText.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
						JOptionPane.showMessageDialog(RentMovieFrame.this, "Customer Email is not Valid.", "Validation",
								JOptionPane.WARNING_MESSAGE);
						customerEmailInput.requestFocus();
						return;
					}
				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(RentMovieFrame.this, "Could not rent Movie: " + ex.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				}

				// Create customer object
				Customer cust = new Customer(custNameText, custPhoneText, custEmailText);

				// Create Movie Object by Title
				Movie movie = new Movie();
				if (movieList.findTitle(movieTitleText) != null) {
					movie = movieList.findTitle(movieTitleText);
					movie.requestRental(cust);
				} else {
					JOptionPane.showMessageDialog(RentMovieFrame.this, "Could not find a Movie Title by that name",
							"Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}

				// Create the Transaction
				Transaction myTransaction = Transaction.rent(movie, cust);
				txnHistory.record(Transaction.rent(movie, cust));

				// ------REMOVE: THIS IS JUST FOR TESTING---------
				System.out.println("Movie Rented! Current List: " + movieList.toList());
				System.out.println("Transaction: " + myTransaction.toString());
				if(waitlist.size() >= 0) {
					System.out.println("Waitlist: " + waitlist.toString());
				}
				System.out.println(txnHistory.toString());
			}

		});

		GridBagConstraints gbc_submitBtn = new GridBagConstraints();
		gbc_submitBtn.insets = new Insets(0, 0, 5, 5);
		gbc_submitBtn.gridx = 3;
		gbc_submitBtn.gridy = 4;
		contentPane.add(submitBtn, gbc_submitBtn);
	}

}
