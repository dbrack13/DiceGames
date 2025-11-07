package guiClasses;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Rectangle;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;

/**
 * Class Representing a dice roulette gambling game.
 * 
 * @author Darrin Bracken
 */
public class DiceRoulettePanel extends JPanel {

	private int currentBet = 0;
	private JLabel lblCurrentBet;
	private JLabel lblTotalWon; 
	private JLabel lblTotalLost;
	private JCheckBox[] checkboxes;
	private int totalWon = 0;
	private int totalLost = 0;
	private JLabel lblResults;
	private JLabel lblTotalWinnings;
	@SuppressWarnings("unused")
	private int totalWinningsLosses = 0;

	private static final long serialVersionUID = 1L;

	/**
	 * Constructs the Dice Roulette panel, and creates multiple sub components.
	 */
	public DiceRoulettePanel() {
		setBounds(new Rectangle(100, 100, 700, 700));
		setLayout(new BorderLayout(0, 0));

		JPanel pnlBottom = createBottomMenu();
		add(pnlBottom, BorderLayout.SOUTH);

		JLabel lblGameTitle = createGameTitle();
		add(lblGameTitle, BorderLayout.NORTH);

		JPanel pnlMoneyButtons = createMoneyButtons();
		add(pnlMoneyButtons, BorderLayout.WEST);

		JPanel pnlStatsAndDice = createStatsAndDice();
		add(pnlStatsAndDice, BorderLayout.EAST);

		JPanel pnlDiceNumbers = createDiceNumbers();
		add(pnlDiceNumbers, BorderLayout.CENTER);

	}

	/**
	 * Constructs the panel to list the dice numbers as check boxes and restricts
	 * the user to only pick two check boxes. Updates the total won, and total loss
	 * depending on if the users check boxes match the image of the dice.
	 * 
	 * @return pnlPick2Numbers The panel which lists all 6 dice numbers
	 */
	private JPanel createDiceNumbers() {
		JPanel pnlPick2Numbers = new JPanel(new GridLayout(0, 2));
		pnlPick2Numbers.setBackground(new Color(255, 235, 205));

		checkboxes = new JCheckBox[6];

		{
			JLabel lblNewLabel_1 = new JLabel("");
			pnlPick2Numbers.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_3 = new JLabel("");
			pnlPick2Numbers.add(lblNewLabel_3);
		}
		{
			JLabel lblNewLabel_2 = new JLabel("");
			pnlPick2Numbers.add(lblNewLabel_2);
		}
		{
			JLabel lblNewLabel_5 = new JLabel("");
			pnlPick2Numbers.add(lblNewLabel_5);
		}
		{
			JLabel lblNewLabel_4 = new JLabel("Pick 2 Numbers");
			lblNewLabel_4.setFont(new Font("Tw Cen MT", Font.PLAIN, 20));
			lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
			pnlPick2Numbers.add(lblNewLabel_4);
		}
		{
			JLabel lblNewLabel_6 = new JLabel("");
			pnlPick2Numbers.add(lblNewLabel_6);
		}

		// Create and add 6 check boxes
		for (int i = 0; i < checkboxes.length; i++) {
			checkboxes[i] = new JCheckBox(Integer.toString(i + 1));
			checkboxes[i].setFont(new Font("Tahoma", Font.PLAIN, 18));
			checkboxes[i].setHorizontalAlignment(SwingConstants.CENTER);
			checkboxes[i].setBackground(new Color(255, 235, 205));
			checkboxes[i].addActionListener(e -> {
				int checkedCount = 0;
				for (JCheckBox checkbox : checkboxes) {
					if (checkbox.isSelected()) {
						checkedCount++;
					}
				}
				
				// Restricts the user to press only two check boxes
				if (checkedCount > 2) {
					((JCheckBox) e.getSource()).setSelected(false);
				}
			});

			pnlPick2Numbers.add(checkboxes[i]);
		}

		return pnlPick2Numbers;
	}

	/**
	 * Constructs a panel for displaying game statistics(current bet, total won,
	 * total lost), the die images, and the roll button. Sends the user a JOption
	 * pane if two check boxes, and/or there is no money bet and they try to roll.
	 * 
	 * @return pnlWonLostDiceRoll The updated panel after the user clicks the roll
	 *         button.
	 */
	private JPanel createStatsAndDice() {
		JPanel pnlWonLostDiceRoll = new JPanel();
		pnlWonLostDiceRoll.setBackground(new Color(255, 235, 205));
		pnlWonLostDiceRoll.setLayout(new BoxLayout(pnlWonLostDiceRoll, BoxLayout.Y_AXIS));

		lblCurrentBet = new JLabel("Current Bet : $" + currentBet);
		lblCurrentBet.setFont(new Font("Tw Cen MT", Font.PLAIN, 18));
		pnlWonLostDiceRoll.add(lblCurrentBet);

		pnlWonLostDiceRoll.add(new JLabel("")); // Space

		lblTotalWon = new JLabel("Total Won : $0");
		lblTotalWon.setFont(new Font("Tw Cen MT", Font.PLAIN, 18));
		pnlWonLostDiceRoll.add(lblTotalWon);

		pnlWonLostDiceRoll.add(new JLabel("")); // Space

		lblTotalLost = new JLabel("Total Lost : $0");
		lblTotalLost.setFont(new Font("Tw Cen MT", Font.PLAIN, 18));
		pnlWonLostDiceRoll.add(lblTotalLost);

		pnlWonLostDiceRoll.add(new JLabel("")); // Space

		JLabel lblNewLabel = new JLabel("       ");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 79));
		pnlWonLostDiceRoll.add(lblNewLabel);

		JButton btnRollButton = new JButton("Roll!");
		btnRollButton.setFont(new Font("Tw Cen MT", Font.BOLD, 25));
		btnRollButton.setBackground(Color.WHITE);
		pnlWonLostDiceRoll.add(btnRollButton);

		JPanel ImagesPanel = new JPanel();
		ImagesPanel.setBackground(new Color(255, 235, 205));
		pnlWonLostDiceRoll.add(ImagesPanel);

		JLabel lblDiceImage = new JLabel();
		ImagesPanel.add(lblDiceImage);

		ImageIcon[] diceIcons = new ImageIcon[6];
		for (int i = 0; i < 6; i++) {
			diceIcons[i] = new ImageIcon(getClass().getResource("/resources/die-" + (i + 1) + ".png"));
		}

		btnRollButton.addActionListener(e -> {
			// Count the number of selected checkboxes
			int checkedCount = 0;
			for (JCheckBox checkbox : checkboxes) {
				if (checkbox.isSelected()) {
					checkedCount++;
				}
			}

			// Check if exactly two checkboxes are selected and whether or not the user has
			// bet an amount
			if (checkedCount != 2) {
				JOptionPane.showMessageDialog(this, "Exactly two checkboxes must be selected before you roll", "Error",
						JOptionPane.ERROR_MESSAGE);
			} else if (currentBet == 0) {
				JOptionPane.showMessageDialog(this, "You must bet an amount before you roll", "Error",
						JOptionPane.ERROR_MESSAGE);
			} else {
				// Proceed with rolling the dice
				int randomIndex = (int) (Math.random() * 6) + 1; // Generate a random dice number (1-6)
				lblDiceImage.setIcon(diceIcons[randomIndex - 1]);

				// Update total won or total lost labels based on the outcome
				boolean win = false;
				for (JCheckBox checkbox : checkboxes) {
					if (checkbox.isSelected()) {
						String text = checkbox.getText();
						if (!text.isEmpty()) {
							int selectedNumber = Integer.parseInt(text);
							if (selectedNumber == randomIndex) {
								win = true;
								break;
							}
						}
					}
				}

				if (win) {
					int amountWon = currentBet * 2; // Double the current bet
					totalWon += amountWon; // Update total won amount
					lblTotalWon.setText("Total Won : $" + totalWon); // Update total won label
					lblResults.setText("YOU WON"); // Update results label
				} else {
					totalLost += currentBet; // Update total lost amount
					lblTotalLost.setText("Total Lost : $" + totalLost); // Update total lost label
					lblResults.setText("YOU LOST"); // Update results label
				}

				updateTotalWinningsLabel();

				// Reset current bet
				currentBet = 0;
				lblCurrentBet.setText("Current Bet : $" + currentBet);
			}
		});

		// Initially display a random dice image
		int initialIndex = (int) (Math.random() * 6);
		lblDiceImage.setIcon(diceIcons[initialIndex]);

		return pnlWonLostDiceRoll;
	}

	/**
	 * Constructs the panel which contains the money buttons, the user can click the
	 * buttons and it will add the corresponding amount to the total bet. Constructs
	 * the Remove Bets button, which removes all bets, and constructs the results
	 * label, which informs the user if the won or lost.
	 * 
	 * @return pnlMoneyButtonResult The updated panel with results whether they won
	 *         or lost.
	 */
	private JPanel createMoneyButtons() {
		JPanel pnlMoneyButtonResult = new JPanel();
		pnlMoneyButtonResult.setBackground(new Color(255, 235, 205));
		pnlMoneyButtonResult.setLayout(new BoxLayout(pnlMoneyButtonResult, BoxLayout.Y_AXIS));

		JLabel lblPlaceBet = new JLabel("Place your Bet!!!");
		lblPlaceBet.setFont(new Font("Tw Cen MT", Font.PLAIN, 20));
		lblPlaceBet.setHorizontalAlignment(SwingConstants.CENTER);
		lblPlaceBet.setVerticalAlignment(SwingConstants.TOP);
		pnlMoneyButtonResult.add(lblPlaceBet);

		JButton[] buttons = new JButton[10];
		for (int i = 0; i < 10; i++) {
			int amount = (i + 1) * 10;
			buttons[i] = new JButton("$" + amount);
			buttons[i].setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
			buttons[i].setBackground(Color.WHITE);

			// Add action listener to each money button
			buttons[i].addActionListener(e -> {

				String buttonText = ((JButton) e.getSource()).getText();
				int buttonAmount = Integer.parseInt(buttonText.substring(1)); // Remove the "$" sign

				if (currentBet + buttonAmount > 7500) {
					JOptionPane.showMessageDialog(this, "Maximum bet amount exceeded ($7500).", "Warning",
							JOptionPane.WARNING_MESSAGE);
					return;
				}

				// Add the amount to the current bet
				currentBet += buttonAmount;

				// Update the display of the current bet label
				lblCurrentBet.setText("Current Bet : $" + currentBet);
			});

			pnlMoneyButtonResult.add(buttons[i]);
			if (i < 10) {
				pnlMoneyButtonResult.add(Box.createVerticalStrut(10));
			}
		}

		JButton btnRemoveBets = new JButton("Remove Bets");
		btnRemoveBets.setFont(new Font("Tw Cen MT", Font.BOLD, 18));
		btnRemoveBets.setBackground(Color.WHITE);
		pnlMoneyButtonResult.add(btnRemoveBets);

		btnRemoveBets.addActionListener(e -> {
			currentBet = 0;

			lblCurrentBet.setText("Current Bet : $" + currentBet);
		});

		lblResults = new JLabel("Results Here...");
		lblResults.setFont(new Font("Tw Cen MT", Font.PLAIN, 25));
		pnlMoneyButtonResult.add(lblResults);

		return pnlMoneyButtonResult;
	}

	/**
	 * Constructs the game title label at the top of the GUI.
	 * 
	 * @return lblGameTitle The title of the game.
	 */
	private JLabel createGameTitle() {
		JLabel lblGameTitle = new JLabel("Dice Roulette");
		lblGameTitle.setOpaque(true);
		lblGameTitle.setBackground(new Color(222, 184, 135));
		lblGameTitle.setFont(new Font("Tw Cen MT", Font.PLAIN, 27));
		lblGameTitle.setHorizontalAlignment(SwingConstants.CENTER);
		return lblGameTitle;
	}

	/**
	 * Constructs the bottom menu panel. Constructs two buttons which return you to
	 * the main menu, or complete resets all stats held in the game. Constructs the
	 * totalWinningsLosses label which displays the negative, or positive amount the
	 * player has won/loss.
	 * 
	 * @return pnlBottom The updated panel which has the return to menu, start over,
	 *         and the winnings/losses.
	 */
	private JPanel createBottomMenu() {
		JPanel pnlBottom = new JPanel();
		pnlBottom.setBackground(new Color(222, 184, 135));
		

		JButton btnReturnToMenu = new JButton("Return to Menu");
		btnReturnToMenu.setBackground(Color.WHITE);
		btnReturnToMenu.addActionListener(e -> {

			// Open MainGUI and close current DiceRoulettePanel
			MainGui mainGUI = new MainGui();
			mainGUI.setVisible(true);
			SwingUtilities.getWindowAncestor(this).dispose();
		});
		pnlBottom.add(btnReturnToMenu);

		JButton btnStartOver = new JButton("Start Over");
		btnStartOver.setBackground(Color.WHITE);
		btnStartOver.addActionListener(e -> {
			// Reset game variables
			currentBet = 0;
			totalWon = 0;
			totalLost = 0;
			totalWinningsLosses = 0;

			lblCurrentBet.setText("Current Bet : $" + currentBet);
			lblTotalWon.setText("Total Won : $0");
			lblTotalLost.setText("Total Lost : $0");
			lblResults.setText("Results Here...");
			lblTotalWinnings.setText("Total Winnings: $0");

			// Clear selected checkboxes
			for (JCheckBox checkbox : checkboxes) {
				checkbox.setSelected(false);
			}

		});
		pnlBottom.add(btnStartOver);

		// Display total winnings/losses
		lblTotalWinnings = new JLabel("Total Winnings/Losses: $" + (totalWon - totalLost));
		lblTotalWinnings.setFont(new Font("Tw Cen MT", Font.PLAIN, 18));
		pnlBottom.add(lblTotalWinnings);

		return pnlBottom;
	}

	/**
	 * Calculates the total winnings/losses and updates the lblTotalWinnings in the
	 * bottom panel accordingly.
	 */
	private void updateTotalWinningsLabel() {
		// Calculate total winnings/losses and update the label
		int totalWinningsLosses = totalWon - totalLost;
		lblTotalWinnings.setText("Total Winnings/Losses: $" + totalWinningsLosses);
	}

}
