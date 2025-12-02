package com.cerobbins.movierentals.gui;

/**
 * 
 * Movie App to launch the application for a POS system at a movie store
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
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import com.cerobbins.movierentals.datastructures.MovieLinkedList;
import com.cerobbins.movierentals.datastructures.WaitlistQueue;
import com.cerobbins.movierentals.gui.model.AddMovieFrame;
import com.cerobbins.movierentals.gui.model.RentMovieFrame;
import com.cerobbins.movierentals.gui.model.ReturnMovieFrame;
import com.cerobbins.movierentals.gui.model.TransactionHistoryFrame;
import com.cerobbins.movierentals.serviceclasses.TransactionHistory;

public class MovieApp extends JFrame {

	private JPanel contentPane;
	private JFrame frame;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MovieApp frame = new MovieApp();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MovieApp() {
		//Create the Objects and Data Structures
		MovieLinkedList sharedList = new MovieLinkedList();
		WaitlistQueue waitlist = new WaitlistQueue();
		TransactionHistory txnHistory = new TransactionHistory();
		
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		

		
		JButton addMovieBtn = new JButton("Add Movie");
		addMovieBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddMovieFrame addMovie = new AddMovieFrame(sharedList, waitlist, txnHistory);
				addMovie.setVisible(true);
			}
		});
		
		JButton rentMovieBtn = new JButton("Rent Movie");
		rentMovieBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RentMovieFrame rentMovie = new RentMovieFrame(sharedList, waitlist, txnHistory);
				rentMovie.setVisible(true);
			}
		});
		
		JButton returnMovieBtn = new JButton("Return Movie");
		returnMovieBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReturnMovieFrame returnMovie = new ReturnMovieFrame(sharedList, waitlist, txnHistory);
				returnMovie.setVisible(true);
			}
		});
		
		JButton transactionBtn = new JButton("Transaction History");
		transactionBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TransactionHistoryFrame transactionFrame = new TransactionHistoryFrame(sharedList, waitlist, txnHistory);
				transactionFrame.setVisible(true);
			}
		});
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		contentPane.add(addMovieBtn);
		

		contentPane.add(rentMovieBtn);
		contentPane.add(returnMovieBtn);
		contentPane.add(transactionBtn);
	}

}
