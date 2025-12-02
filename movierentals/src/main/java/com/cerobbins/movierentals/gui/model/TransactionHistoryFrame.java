package com.cerobbins.movierentals.gui.model;

/**
 * 
 * Transaction History frame to display all of the history of a certain field
 * 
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
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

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
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTable;

import java.awt.BorderLayout;
import java.awt.Color;

public class TransactionHistoryFrame extends JFrame {

	private JPanel contentPane;
	private JTextField movieInput;
	private JTextField custInput;
	private JTable transactionHistory;
	private MovieLinkedList movieList;
	private WaitlistQueue waitlist;
	private TransactionHistory txnHistory;
	private DefaultTableModel tableModel;

	/**
	 * Create the frame.
	 */
	@SuppressWarnings("serial")
	public TransactionHistoryFrame(MovieLinkedList movieList, WaitlistQueue waitlist, TransactionHistory txnHistory) {

		this.movieList = movieList;
		this.waitlist = waitlist;
		this.txnHistory = txnHistory;

		// Table Columns
		String[] columnNames = { "ID", "Movie Title", "Customer Name", "Customer ID", "Transaction Time" };
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 823, 660);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		// REMOVE__________ JUST FOR TESTING
		System.out.println(txnHistory.toString());

		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[] { 40, 83, 39, 33, 86, 39, 131, 168, 160, 0 };
		gbl_contentPane.rowHeights = new int[] { 29, 0, 0, 41, 0, 0, 0, 0, 361, 0 };
		gbl_contentPane.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		gbl_contentPane.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPane.setLayout(gbl_contentPane);

		// Button to go back to MovieApp.java "Home"
		JButton homeBtn = new JButton("Home");
		homeBtn.setBounds(41, 38, 81, 29);
		homeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TransactionHistoryFrame.this.dispose();
			}
		});
		
				JLabel transactionHeader = new JLabel("Transaction History");
				transactionHeader.setHorizontalAlignment(SwingConstants.CENTER);
				transactionHeader.setBounds(289, 6, 185, 43);
				GridBagConstraints gbc_transactionHeader = new GridBagConstraints();
				gbc_transactionHeader.insets = new Insets(0, 0, 5, 5);
				gbc_transactionHeader.gridwidth = 2;
				gbc_transactionHeader.gridx = 5;
				gbc_transactionHeader.gridy = 0;
				contentPane.add(transactionHeader, gbc_transactionHeader);
		GridBagConstraints gbc_homeBtn = new GridBagConstraints();
		gbc_homeBtn.anchor = GridBagConstraints.NORTHEAST;
		gbc_homeBtn.insets = new Insets(0, 0, 5, 5);
		gbc_homeBtn.gridx = 1;
		gbc_homeBtn.gridy = 2;
		contentPane.add(homeBtn, gbc_homeBtn);

		/**
		 * Get the Movie Title to search for the transaction history Enter the title of
		 * the movie in the textbox and select The Movie History button to see the
		 * transaction history for that movie
		 */
		JLabel movieTitleLbl = new JLabel("Movie Title: ");
		movieTitleLbl.setBounds(444, 78, 77, 16);
		movieTitleLbl.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_movieTitleLbl = new GridBagConstraints();
		gbc_movieTitleLbl.anchor = GridBagConstraints.WEST;
		gbc_movieTitleLbl.insets = new Insets(0, 0, 5, 5);
		gbc_movieTitleLbl.gridx = 6;
		gbc_movieTitleLbl.gridy = 2;
		contentPane.add(movieTitleLbl, gbc_movieTitleLbl);

		movieInput = new JTextField();
		movieInput.setBounds(526, 73, 96, 26);
		GridBagConstraints gbc_movieInput = new GridBagConstraints();
		gbc_movieInput.anchor = GridBagConstraints.WEST;
		gbc_movieInput.insets = new Insets(0, 0, 5, 5);
		gbc_movieInput.gridx = 7;
		gbc_movieInput.gridy = 2;
		contentPane.add(movieInput, gbc_movieInput);
		movieInput.setColumns(10);

		JButton movieHistorySubmitBtn = new JButton("Movie History");
		movieHistorySubmitBtn.setBounds(639, 72, 131, 29);
		movieHistorySubmitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String title = movieInput.getText().trim();
				List<Transaction> rows = new ArrayList<>();

				// Check if Movie Title Input is empty
				if (title.isEmpty()) {
					JOptionPane.showMessageDialog(TransactionHistoryFrame.this, "Enter a movie title.", "Validation",
							JOptionPane.WARNING_MESSAGE);
					movieInput.requestFocus();
					return;
				}

				for (Transaction t : txnHistory.allHistory()) {
					if (t.getMovieTitle() != null && t.getMovieTitle().equalsIgnoreCase(title)) {
						rows.add(t);
					}
				}
				// Create the table
				fillTable(rows);
				// ------------------REMOVE-----------------
				System.out.println("Movie Search clicked");
				System.out.println("rows size = " + (rows == null ? "null" : rows.size()));
			}

		});
		GridBagConstraints gbc_movieHistorySubmitBtn = new GridBagConstraints();
		gbc_movieHistorySubmitBtn.anchor = GridBagConstraints.NORTHWEST;
		gbc_movieHistorySubmitBtn.insets = new Insets(0, 0, 5, 5);
		gbc_movieHistorySubmitBtn.gridx = 8;
		gbc_movieHistorySubmitBtn.gridy = 2;
		contentPane.add(movieHistorySubmitBtn, gbc_movieHistorySubmitBtn);
		JLabel custNameLbl = new JLabel("Customer Name: ");
		custNameLbl.setBounds(412, 112, 109, 16);
		custNameLbl.setHorizontalAlignment(SwingConstants.RIGHT);

		GridBagConstraints gbc_custNameLbl = new GridBagConstraints();
		gbc_custNameLbl.anchor = GridBagConstraints.WEST;
		gbc_custNameLbl.insets = new Insets(0, 0, 5, 5);
		gbc_custNameLbl.gridx = 6;
		gbc_custNameLbl.gridy = 3;
		contentPane.add(custNameLbl, gbc_custNameLbl);

		custInput = new JTextField();
		custInput.setBounds(526, 107, 96, 26);
		GridBagConstraints gbc_custInput = new GridBagConstraints();
		gbc_custInput.anchor = GridBagConstraints.WEST;
		gbc_custInput.insets = new Insets(0, 0, 5, 5);
		gbc_custInput.gridx = 7;
		gbc_custInput.gridy = 3;
		contentPane.add(custInput, gbc_custInput);
		custInput.setColumns(10);

		JButton custHistorySubmitBtn = new JButton("Customer History");
		custHistorySubmitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Check if Customer Name Input is empty
				String custName = custInput.getText().trim();
				List<Transaction> rows = new ArrayList<>();
				if (custName.isEmpty()) {
					JOptionPane.showMessageDialog(TransactionHistoryFrame.this, "Enter a customer name.", "Validation",
							JOptionPane.WARNING_MESSAGE);
					custInput.requestFocus();
					return;
				}

				for (Transaction t : txnHistory.allHistory()) {
					if (t.getCustomerName() != null && t.getCustomerName().equalsIgnoreCase(custName)) {
						rows.add(t);
					}
				}

				// Create the table
				fillTable(rows);
				// ------------------REMOVE-----------------
				System.out.println("Customer Search clicked");
				System.out.println("rows size = " + (rows == null ? "null" : rows.size()));

			}
		});
		custHistorySubmitBtn.setBounds(627, 106, 155, 29);
		GridBagConstraints gbc_custHistorySubmitBtn = new GridBagConstraints();
		gbc_custHistorySubmitBtn.anchor = GridBagConstraints.WEST;
		gbc_custHistorySubmitBtn.insets = new Insets(0, 0, 5, 0);
		gbc_custHistorySubmitBtn.gridwidth = 2;
		gbc_custHistorySubmitBtn.gridx = 8;
		gbc_custHistorySubmitBtn.gridy = 3;
		contentPane.add(custHistorySubmitBtn, gbc_custHistorySubmitBtn);
		// Create/Generate the table
		transactionHistory = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(transactionHistory);
		scrollPane.setBounds(41, 150, 1150, 450);
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridheight = 5;
		gbc_scrollPane.insets = new Insets(0, 0, 0, 5);
		gbc_scrollPane.gridwidth = 8;
		gbc_scrollPane.gridx = 1;
		gbc_scrollPane.gridy = 4;
		contentPane.add(scrollPane, gbc_scrollPane);

		transactionHistory.setAutoCreateRowSorter(true);
		transactionHistory.setForeground(new Color(127, 127, 127));

		/**
		 * Get the Customer Name to search for the transaction history Enter the
		 * customer's name in the textbox and select The Customer History button to see
		 * the transaction history for that movie
		 */

	}

	public String[][] getRows() {
		int rowCount = tableModel.getRowCount();
		int colCount = tableModel.getColumnCount();

		String[][] rows = new String[rowCount][colCount];

		for (int r = 0; r < rowCount; r++) {
			for (int c = 0; c < colCount; c++) {
				Object value = tableModel.getValueAt(r, c);
				rows[r][c] = (value == null) ? "" : value.toString();
			}
		}

		return rows;
	}

	public void fillTable(List<Transaction> rows) {
		// Clear any existing rows
		tableModel.setRowCount(0);

		if (rows == null || rows.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No Matching Transactions Found.", "Info",
					JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		for (Transaction txn : rows) {
			tableModel.addRow(new Object[] { txn.getMovieID(), txn.getMovieTitle(), txn.getCustomerName(),
					txn.getCustomerId(), txn.getTimeStamp() });
		}
	}

}
