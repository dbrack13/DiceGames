package guiClasses;

import javax.swing.JPanel;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.border.EmptyBorder;

public class FarklePanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private ImageIcon[] diceSides;
	private final Random random = new Random();
	private ArrayList<Integer> diceValues;
	private JButton btn1Roll;
	private JLabel lbl1CurrentScore;
	private JButton btn1BankCurrent;
	private JButton btn2Roll;
	private JLabel lbl2CurrentScore;
	private JLabel lbl1Total;
	private JLabel lbl2Total;
	private JButton btn2BankCurrent;
	private int currentPlayer = 1;
   private int player1Total = 0;
   private int player2Total = 0;
   private int rollCountPlayer1 = 0;
   private int rollCountPlayer2 = 0;
   private int farkleCount;
	/**
	 * Create the panel.
	 */
	public FarklePanel() {
		setBackground(new Color(88,155,92));
		setBounds(new Rectangle(100, 100, 700, 700));
		setLayout(new BorderLayout(0, 0));
		
		JLabel lblFarkleGameTitle = createFarkleTitle();
		add(lblFarkleGameTitle, BorderLayout.NORTH);
		
		JPanel menuPanel = createMenuPanel();
		add(menuPanel, BorderLayout.SOUTH);
		
		JPanel playerPanel = createPlayerPanel();
		add(playerPanel, BorderLayout.WEST);
		
		JPanel diceDisplayPanel = createDiceDisplay();
		add(diceDisplayPanel, BorderLayout.CENTER);
		
		JPanel progressPanel = createProgressPanel();
		add(progressPanel, BorderLayout.EAST);
		
	}
	private JPanel createDiceDisplay() {
		JPanel diceDisplayPanel = new JPanel();
		diceDisplayPanel.setBackground(new Color(144, 238, 144));
		diceDisplayPanel.setLayout(new GridLayout(3, 2, 0, 0));
		
		JLabel[] diceLabels = new JLabel[6];
		loadDieImages();
		diceValues = new ArrayList<>(); // Initialize ArrayList to store dice values
       for (int i = 0; i < diceLabels.length; i++) {
           int value = rollDie(); // Roll the die
           diceValues.add(value); // Add value to the ArrayList
           diceLabels[i] = new JLabel(diceSides[value - 1]); // Create JLabel for each die
           diceLabels[i].setHorizontalAlignment(SwingConstants.CENTER);
           diceDisplayPanel.add(diceLabels[i]);
	}
		return diceDisplayPanel;
	}
	
	private void rollDice() {
	    boolean hasPoints = false;
	    // Check if the roll produces any points
	    for (int value : diceValues) {
	        if (value == 1 || value == 5) {
	            hasPoints = true;
	            break;
	        }
	    }

	    if (hasPoints) {
	        JPanel diceDisplayPanel = (JPanel) this.getComponent(3);
	        int numDice = diceDisplayPanel.getComponentCount();
	        // Update dice values
	        for (int i = 0; i < numDice; i++) {
	            int newValue = rollDie();
	            diceValues.set(i, newValue);
	            if (newValue != 1 && newValue != 5) {
	                if (i < numDice) {
	                    ((JLabel) diceDisplayPanel.getComponent(i)).setIcon(diceSides[newValue - 1]);
	                }
	            }
	        }
	        // Update current score
	        updateCurrentScore();
	    }

	    // Increment roll count
	    if (currentPlayer == 1) {
	        rollCountPlayer1++;
	        if (rollCountPlayer1 == 5) {
	            farklePlayer();
	            switchPlayer();
	            rollCountPlayer1 = 0;
	        }
	    } else {
	        rollCountPlayer2++;
	        if (rollCountPlayer2 == 5) {
	            farklePlayer();
	            switchPlayer();
	            rollCountPlayer2 = 0;
	        }
	    }
	}
	
	private void farklePlayer() {
	    // Reset dice values and display
	    JPanel diceDisplayPanel = (JPanel) this.getComponent(3);
	    diceDisplayPanel.removeAll();
	    diceDisplayPanel.revalidate();
	    diceDisplayPanel.repaint();
	    for (int i = 0; i < 6; i++) {
	        int value = rollDie();
	        diceValues.add(value);
	        JLabel diceLabel = new JLabel(diceSides[value - 1]);
	        diceLabel.setHorizontalAlignment(SwingConstants.CENTER);
	        diceDisplayPanel.add(diceLabel);
	    }

	    // Reset current score to zero
	    if (currentPlayer == 1) {
	        lbl1CurrentScore.setText("0");
	    } else {
	        lbl2CurrentScore.setText("0");
	    }

	    JOptionPane.showMessageDialog(this, "Farkle!");

	    // Reset farkle count
	    farkleCount = 0;
	}
  
   private void bankPoints() {
	   
   	int score;
       if (currentPlayer == 1) {
       	score = Integer.parseInt(lbl1CurrentScore.getText());
           player1Total += score;
           lbl1Total.setText(Integer.toString(player1Total));
       } else {
       	score = Integer.parseInt(lbl2CurrentScore.getText());
           player2Total += score;
           lbl2Total.setText(Integer.toString(player2Total));
       }
       lbl1CurrentScore.setText("0");
       lbl2CurrentScore.setText("0");
       farkleCount = 0;
       switchPlayer();

       // Check if the game should end
       if (player1Total >= 2000 || player2Total >= 2000) {
           endGame();
       }

   }
   public void switchPlayer() {
	    currentPlayer = (currentPlayer == 1) ? 2 : 1;

	    // Reset roll count after each player switch
	    if (currentPlayer == 1) {
	        rollCountPlayer1 = 0;
	    } else {
	        rollCountPlayer2 = 0;
	    }

	    disablePlayerComponents(currentPlayer == 1 ? 2 : 1);
	    enablePlayerComponents(currentPlayer);

	    // Check if the game should end
	    if (player1Total >= 2000 || player2Total >= 2000) {
	        endGame();
	    }
	}
	
	private void endGame() {
       // Determine the winner and display a message
       String winner;
       if (player1Total >= 2000 && player2Total >= 2000) {
           winner = "It's a tie!";
       } else {
           winner = (player1Total >= 2000) ? "Player 1" : "Player 2";
           winner += " wins!";
       }
       JOptionPane.showMessageDialog(this, "Game Over!\n" + winner);
   }
	/**
	 * Randomly selects a number 1-6 that correspond to
	 * a die image to randomly populate the game board.
	 *
	 * @return number associated with die image
	 */
	private int rollDie() {
		return random.nextInt(6)+1;
	}
	
	/**
	 * Initializes the dice images.
	 */
	private void loadDieImages() {
		diceSides = new ImageIcon[6];
		for(int i = 0; i < diceSides.length; i++) {
			diceSides[i] = new ImageIcon(FarklePanel.class.getResource("/Resources/die-" + (i + 1) + ".png"));
		}
	}
	private void updateCurrentScore() {
	    int score = 0;
	    for (Integer value : diceValues) {
	        if (value == 1) {
	            score += 100;
	        } else if (value == 5) {
	            score += 50;
	        }
	    }
	    if (currentPlayer == 1) {
	        lbl1CurrentScore.setText(Integer.toString(score));
	    } else {
	        lbl2CurrentScore.setText(Integer.toString(score));
	    }
	    // Reset current score to zero if there are no points
	    if (score == 0) {
	        if (currentPlayer == 1) {
	            lbl1CurrentScore.setText("0");
	        } else {
	            lbl2CurrentScore.setText("0");
	        }
	    }
	}
	private JPanel createProgressPanel() {
		JPanel progressPanel = new JPanel();
		progressPanel.setBorder(new EmptyBorder(0, 10, 0, 10));
		progressPanel.setBackground(new Color(88,155,92));
		GridBagLayout gbl_progressPanel = new GridBagLayout();
		gbl_progressPanel.columnWidths = new int[]{144, 0};
		gbl_progressPanel.rowHeights = new int[] {76, 76, 76, 76, 0};
		gbl_progressPanel.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_progressPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		progressPanel.setLayout(gbl_progressPanel);
		
		JLabel lblPlayer1TotalTitle = new JLabel("Player 1 Total:");
		lblPlayer1TotalTitle.setFont(new Font("OCR A Extended", Font.PLAIN, 18));
		GridBagConstraints gbc_lblPlayer1TotalTitle = new GridBagConstraints();
		gbc_lblPlayer1TotalTitle.fill = GridBagConstraints.BOTH;
		gbc_lblPlayer1TotalTitle.insets = new Insets(0, 0, 5, 0);
		gbc_lblPlayer1TotalTitle.gridx = 0;
		gbc_lblPlayer1TotalTitle.gridy = 0;
		progressPanel.add(lblPlayer1TotalTitle, gbc_lblPlayer1TotalTitle);
		
		lbl1Total = new JLabel("0");
		lbl1Total.setFont(new Font("OCR A Extended", Font.PLAIN, 16));
		lbl1Total.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_lbl1Total = new GridBagConstraints();
		gbc_lbl1Total.anchor = GridBagConstraints.NORTH;
		gbc_lbl1Total.fill = GridBagConstraints.HORIZONTAL;
		gbc_lbl1Total.insets = new Insets(0, 0, 5, 0);
		gbc_lbl1Total.gridx = 0;
		gbc_lbl1Total.gridy = 1;
		progressPanel.add(lbl1Total, gbc_lbl1Total);
		
		JLabel lblPlayer2TotalTitle = new JLabel("Player 2 Total:");
		lblPlayer2TotalTitle.setFont(new Font("OCR A Extended", Font.PLAIN, 18));
		GridBagConstraints gbc_lblPlayer2TotalTitle = new GridBagConstraints();
		gbc_lblPlayer2TotalTitle.fill = GridBagConstraints.BOTH;
		gbc_lblPlayer2TotalTitle.insets = new Insets(115, 0, 5, 0);
		gbc_lblPlayer2TotalTitle.gridx = 0;
		gbc_lblPlayer2TotalTitle.gridy = 2;
		progressPanel.add(lblPlayer2TotalTitle, gbc_lblPlayer2TotalTitle);
		
		lbl2Total = new JLabel("0");
		lbl2Total.setFont(new Font("OCR A Extended", Font.PLAIN, 16));
		lbl2Total.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_lbl2Total = new GridBagConstraints();
		gbc_lbl2Total.anchor = GridBagConstraints.NORTH;
		gbc_lbl2Total.fill = GridBagConstraints.HORIZONTAL;
		gbc_lbl2Total.gridx = 0;
		gbc_lbl2Total.gridy = 3;
		progressPanel.add(lbl2Total, gbc_lbl2Total);
		
		return progressPanel;
	}
	private JPanel createPlayerPanel() {
		JPanel playerPanel = new JPanel();
		playerPanel.setBorder(new EmptyBorder(0, 10, 0, 40));
		playerPanel.setBackground(new Color(88,155,92));
		GridBagLayout gbl_playerPanel = new GridBagLayout();
		gbl_playerPanel.columnWidths = new int[] {85, 0};
		gbl_playerPanel.rowHeights = new int[] {76, 30, 30, 30, 76, 30, 30, 30, 0};
		gbl_playerPanel.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_playerPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		playerPanel.setLayout(gbl_playerPanel);
		
		JLabel lblPlayer1Title = new JLabel("Player 1");
		lblPlayer1Title.setFont(new Font("OCR A Extended", Font.PLAIN, 20));
		GridBagConstraints gbc_lblPlayer1Title = new GridBagConstraints();
		gbc_lblPlayer1Title.fill = GridBagConstraints.BOTH;
		gbc_lblPlayer1Title.insets = new Insets(0, 0, 5, 0);
		gbc_lblPlayer1Title.gridx = 0;
		gbc_lblPlayer1Title.gridy = 0;
		playerPanel.add(lblPlayer1Title, gbc_lblPlayer1Title);
		
		btn1Roll = new JButton("Roll");
		btn1Roll.setFont(new Font("OCR A Extended", Font.PLAIN, 14));
		btn1Roll.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               rollDice();
           }
       });
		GridBagConstraints gbc_btn1Roll = new GridBagConstraints();
		gbc_btn1Roll.anchor = GridBagConstraints.NORTH;
		gbc_btn1Roll.fill = GridBagConstraints.HORIZONTAL;
		gbc_btn1Roll.insets = new Insets(0, 0, 5, 0);
		gbc_btn1Roll.gridx = 0;
		gbc_btn1Roll.gridy = 1;
		playerPanel.add(btn1Roll, gbc_btn1Roll);
		
		lbl1CurrentScore = new JLabel("0");
		lbl1CurrentScore.setFont(new Font("OCR A Extended", Font.PLAIN, 16));
		lbl1CurrentScore.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_lbl1CurrentScore = new GridBagConstraints();
		gbc_lbl1CurrentScore.anchor = GridBagConstraints.SOUTH;
		gbc_lbl1CurrentScore.fill = GridBagConstraints.HORIZONTAL;
		gbc_lbl1CurrentScore.insets = new Insets(20, 0, 5, 0);
		gbc_lbl1CurrentScore.gridx = 0;
		gbc_lbl1CurrentScore.gridy = 2;
		playerPanel.add(lbl1CurrentScore, gbc_lbl1CurrentScore);
		
		btn1BankCurrent = new JButton("Bank");
		btn1BankCurrent.setFont(new Font("OCR A Extended", Font.PLAIN, 12));
		btn1BankCurrent.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               bankPoints();
           }
       });
		GridBagConstraints gbc_btn1BankCurrent = new GridBagConstraints();
		gbc_btn1BankCurrent.anchor = GridBagConstraints.NORTH;
		gbc_btn1BankCurrent.fill = GridBagConstraints.HORIZONTAL;
		gbc_btn1BankCurrent.insets = new Insets(0, 0, 5, 0);
		gbc_btn1BankCurrent.gridx = 0;
		gbc_btn1BankCurrent.gridy = 3;
		playerPanel.add(btn1BankCurrent, gbc_btn1BankCurrent);
		
		JLabel lblPlayer2Title = new JLabel("Player 2");
		lblPlayer2Title.setBorder(new EmptyBorder(85, 0, 0, 0));
		lblPlayer2Title.setFont(new Font("OCR A Extended", Font.PLAIN, 20));
		GridBagConstraints gbc_lblPlayer2Title = new GridBagConstraints();
		gbc_lblPlayer2Title.fill = GridBagConstraints.BOTH;
		gbc_lblPlayer2Title.insets = new Insets(5, 0, 5, 0);
		gbc_lblPlayer2Title.gridx = 0;
		gbc_lblPlayer2Title.gridy = 4;
		playerPanel.add(lblPlayer2Title, gbc_lblPlayer2Title);
		
		btn2Roll = new JButton("Roll");
		btn2Roll.setFont(new Font("OCR A Extended", Font.PLAIN, 14));
		btn2Roll.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               rollDice();
           }
       });
		btn2Roll.setEnabled(false);
		GridBagConstraints gbc_btn2Roll = new GridBagConstraints();
		gbc_btn2Roll.fill = GridBagConstraints.HORIZONTAL;
		gbc_btn2Roll.insets = new Insets(0, 0, 5, 0);
		gbc_btn2Roll.gridx = 0;
		gbc_btn2Roll.gridy = 5;
		playerPanel.add(btn2Roll, gbc_btn2Roll);
		
		lbl2CurrentScore = new JLabel("0");
		lbl2CurrentScore.setFont(new Font("OCR A Extended", Font.PLAIN, 16));
		lbl2CurrentScore.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_lbl2CurrentScore = new GridBagConstraints();
		gbc_lbl2CurrentScore.fill = GridBagConstraints.BOTH;
		gbc_lbl2CurrentScore.insets = new Insets(20, 0, 5, 0);
		gbc_lbl2CurrentScore.gridx = 0;
		gbc_lbl2CurrentScore.gridy = 6;
		playerPanel.add(lbl2CurrentScore, gbc_lbl2CurrentScore);
		lbl2CurrentScore.setEnabled(false);
		
		btn2BankCurrent = new JButton("Bank");
		btn2BankCurrent.setFont(new Font("OCR A Extended", Font.PLAIN, 12));
		btn2BankCurrent.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               bankPoints();
           }
       });
		 btn2BankCurrent.setEnabled(false);
		GridBagConstraints gbc_btn2BankCurrent = new GridBagConstraints();
		gbc_btn2BankCurrent.fill = GridBagConstraints.HORIZONTAL;
		gbc_btn2BankCurrent.gridx = 0;
		gbc_btn2BankCurrent.gridy = 7;
		playerPanel.add(btn2BankCurrent, gbc_btn2BankCurrent);
		return playerPanel;
	}
	
	private void enablePlayerComponents(int player) {
		if(player == 1) {
			btn1Roll.setEnabled(true);
			lbl1CurrentScore.setEnabled(true);
			btn1BankCurrent.setEnabled(true);
		}
		else if(player == 2) {
			 btn2Roll.setEnabled(true);
		     lbl2CurrentScore.setEnabled(true);
		     btn2BankCurrent.setEnabled(true);
		}
	}
	
	private void disablePlayerComponents(int player) {
	    if (player == 1) {
	        // Disable Player 1's components
	        btn1Roll.setEnabled(false);
	        lbl1CurrentScore.setEnabled(false);
	        btn1BankCurrent.setEnabled(false);
	    } else if (player == 2) {
	        // Disable Player 2's components
	        btn2Roll.setEnabled(false);
	        lbl2CurrentScore.setEnabled(false);
	        btn2BankCurrent.setEnabled(false);
	    }
	}
	
	/**
	 * Displays the main menu at the bottom of the screen where
	 * the user can start a new game, read the game rules, or
	 * return to home screen.
	 *
	 * @return menu buttons
	 */
	private JPanel createMenuPanel() {
		JPanel menuPanel = new JPanel();
		menuPanel.setBackground(new Color(88,155,92));
		
		JButton btnNewGame = new JButton("New Game");
		btnNewGame.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FarklePanel newFarklePanel = new FarklePanel();
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(FarklePanel.this);
				frame.setContentPane(newFarklePanel);
				frame.validate();
				frame.repaint();
			}
		});
		btnNewGame.setFont(new Font("OCR A Extended", Font.PLAIN, 18));
		btnNewGame.setForeground(Color.WHITE);
		btnNewGame.setBackground(Color.BLACK);
		menuPanel.add(btnNewGame);
		
		JButton btnRules = new JButton("Rules");
		btnRules.setFont(new Font("OCR A Extended", Font.PLAIN, 18));
		btnRules.setForeground(Color.YELLOW);
		btnRules.setBackground(Color.BLACK);
		menuPanel.add(btnRules);
		
		JButton btnReturnToMain = new JButton("Main Menu");
		btnReturnToMain.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//hide Farkle Panel
				setVisible(false);
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(FarklePanel.this);
				//Close frame containing Farkle Panel
				frame.dispose();
				//New instance of main created and shown
				MainGui MainGui = new MainGui();
				MainGui.setVisible(true);
			}
		});
		btnReturnToMain.setFont(new Font("OCR A Extended", Font.PLAIN, 18));
		btnReturnToMain.setForeground(Color.WHITE);
		btnReturnToMain.setBackground(Color.BLACK);
		menuPanel.add(btnReturnToMain);
		return menuPanel;
	}
	
	/**
	 * Displays the Farkle title at the top of the panel.
	 *
	 * @return the title
	 */
	private JLabel createFarkleTitle() {
		JLabel lblFarkleGameTitle = new JLabel("Farkle");
		lblFarkleGameTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblFarkleGameTitle.setFont(new Font("OCR A Extended", Font.PLAIN, 50));
		return lblFarkleGameTitle;
	}
}
