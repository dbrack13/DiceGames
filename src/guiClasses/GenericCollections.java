package guiClasses;

import javax.swing.JLabel;

/**
 * A Generic Collections class that contains the generic methods used in the
 * Dice Roulette Panel, Main GUI, and the Farkle Panel.
 * 
 * @author Darrin Bracken
 */
public class GenericCollections {

	/**
	 * Method to update the total winnings/losses label based on the provided total.
	 * 
	 * @param totalWon  The total amount won.
	 * @param totalLost The total amount lost.
	 * @param label     The label to update.
	 */
	public static void updateTotalWinningsLabel(int totalWon, int totalLost, JLabel label) {
		// Calculate total winnings/losses and update the label
		int totalWinningsLosses = totalWon - totalLost;
		label.setText("Total Winnings/Losses: $" + totalWinningsLosses);
	}
}