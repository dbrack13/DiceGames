package guiClasses;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.GridLayout;

public class MainGui extends JFrame {
  private static final long serialVersionUID = 1L;
  private JPanel contentPane;
  private JPanel buttonPanel;
  private FarklePanel farklePanel;
  /**
   * Launch the application.
   */
  public static void main(String[] args) {
      EventQueue.invokeLater(new Runnable() {
          public void run() {
              try {
                  MainGui frame = new MainGui();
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
  public MainGui() {
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setBounds(100, 100, 700, 700);
      contentPane = new JPanel();
      contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
      setContentPane(contentPane);
      contentPane.setLayout(new BorderLayout(0, 0));
     
      JPanel mainPanel = new JPanel(new BorderLayout());
      contentPane.add(mainPanel, BorderLayout.CENTER);
     
      JLabel lblTitle = createProgramTitleLabel();
      mainPanel.add(lblTitle, BorderLayout.NORTH);
     
      JPanel centerPanel = new JPanel(new BorderLayout());
      centerPanel.setBackground(Color.BLACK);
      mainPanel.add(centerPanel, BorderLayout.CENTER);
     
      JPanel buttonPanel = createButtonPanel();
      centerPanel.add(buttonPanel, BorderLayout.CENTER);
      btnPanelFunctions(buttonPanel);
     
      JLabel lblAuthors = createAuthorsLabel();
      contentPane.add(lblAuthors, BorderLayout.SOUTH);
  }
 
private void btnPanelFunctions(JPanel buttonPanel) {
	JButton farkleButton = createFarkleButton();
      farkleButton.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent e) {
              showFarkleGame();
          }
      });
      buttonPanel.setLayout(new GridLayout(0, 2, 0, 0));
      buttonPanel.add(farkleButton);
     
      JButton diceRouletteButton = createDiceRouletteButton();
      diceRouletteButton.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent e) {
              showDiceRouletteGame();
          }
      });
      buttonPanel.add(diceRouletteButton);
     
      	JLabel lblPlayFarkle = new JLabel("Farkle");
      	lblPlayFarkle.setForeground(Color.WHITE);
      	lblPlayFarkle.setFont(new Font("OCR A Extended", Font.PLAIN, 22));
      	lblPlayFarkle.setVerticalAlignment(SwingConstants.TOP);
      	lblPlayFarkle.setHorizontalTextPosition(SwingConstants.CENTER);
      	lblPlayFarkle.setHorizontalAlignment(SwingConstants.CENTER);
      	buttonPanel.add(lblPlayFarkle);
     
     
      	JLabel lblPlayDiceRoulette = new JLabel("Dice Roulette");
      	lblPlayDiceRoulette.setForeground(Color.WHITE);
      	lblPlayDiceRoulette.setFont(new Font("OCR A Extended", Font.PLAIN, 22));
      	lblPlayDiceRoulette.setVerticalAlignment(SwingConstants.TOP);
      	lblPlayDiceRoulette.setHorizontalAlignment(SwingConstants.CENTER);
      	buttonPanel.add(lblPlayDiceRoulette);
}
	private JPanel createButtonPanel() {
		buttonPanel = new JPanel();
      buttonPanel.setBackground(Color.BLACK);
      buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		return buttonPanel;
	}
	
  private void showFarkleGame() {
      contentPane.removeAll();
      farklePanel = new FarklePanel();
      contentPane.add(farklePanel, BorderLayout.CENTER);
      revalidate();
      repaint();
  }
 
  private void showDiceRouletteGame() {
	    contentPane.removeAll();
	    DiceRoulettePanel diceRoulettePanel = new DiceRoulettePanel();
	    contentPane.add(diceRoulettePanel, BorderLayout.CENTER);
	    revalidate();
	    repaint();
	}
 
  private JButton createFarkleButton() {
      JButton btnFarkle = new JButton();
      btnFarkle.setBackground(Color.DARK_GRAY);
      btnFarkle.setPreferredSize(new Dimension(250, 150));
      btnFarkle.setBorder(new LineBorder(Color.BLACK, 2));
      ImageIcon farkleIcon = new ImageIcon("src/Resources/FarkleDiceImage.png");
      btnFarkle.setIcon(farkleIcon);
      return btnFarkle;
  }
 
  private JButton createDiceRouletteButton() {
      JButton btnDiceRoulette = new JButton("");
      btnDiceRoulette.setBackground(Color.DARK_GRAY);
      btnDiceRoulette.setPreferredSize(new Dimension(250, 150));
      btnDiceRoulette.setBorder(new LineBorder(Color.BLACK, 2));
      ImageIcon RouletteIcon = new ImageIcon("src/Resources/DiceRouletteImage.png");
      btnDiceRoulette.setIcon(RouletteIcon);
      return btnDiceRoulette;
  }
 
  private JLabel createAuthorsLabel() {
      JLabel lblAuthors = new JLabel("Created by Darrin Bracken and Lorraine Catalina");
      lblAuthors.setForeground(Color.WHITE);
      lblAuthors.setOpaque(true);
      lblAuthors.setBackground(Color.BLACK);
      lblAuthors.setFont(new Font("SimSun", Font.PLAIN, 18));
      lblAuthors.setHorizontalAlignment(SwingConstants.CENTER);
      lblAuthors.setPreferredSize(new Dimension(100, 100));
      lblAuthors.setBorder(new LineBorder(Color.BLACK, 2));
      return lblAuthors;
  }
 
  private JLabel createProgramTitleLabel() {
      JLabel lblTitle = new JLabel("Dice Hub");
      lblTitle.setForeground(Color.GREEN);
      lblTitle.setOpaque(true);
      lblTitle.setBackground(Color.BLACK);
      lblTitle.setFont(new Font("OCR A Extended", Font.PLAIN, 50));
      lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
      lblTitle.setPreferredSize(new Dimension(100, 100));
      lblTitle.setBorder(null);
      return lblTitle;
  }
}
