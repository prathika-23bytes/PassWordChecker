import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;

/**
 * PasswordStrengthChecker class represents a simple Swing GUI application for
 * checking password strength
 * 
 * @author Stavr
 *
 */
public class PasswordStrengthChecker extends JFrame {
	// GUI components
	private JProgressBar jProgressBar;
	private JPasswordField passwordField;
	private JButton btnCalculate;
	private JLabel lblStrength;

	/**
	 * Constructor for PasswordStrengthChecker. Sets up the GUI components and
	 * initialize the frame
	 */
	public PasswordStrengthChecker() {
		// Set frame properties
		this.setTitle("Password Strength Checker");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(500, 250, 430, 160);

		// Set layout manager
		this.setLayout(new FlowLayout());

		// Initialize password fied for secure password input
		passwordField = new JPasswordField(25);

		// Initialize label for displaying strength
		lblStrength = new JLabel("Stength");

		// Create a panel to hold the label and progress bar
		JPanel panel = new JPanel();

		// Initialize progress bar
		jProgressBar = new JProgressBar();
		jProgressBar.setMinimum(0);
		jProgressBar.setMaximum(100);
		jProgressBar.setStringPainted(true);

		// Add label and progress bar to the panel
		panel.add(lblStrength);
		panel.add(jProgressBar);

		// Initialize button to check password strength
		btnCalculate = new JButton("Calulate");
		btnCalculate.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// Check if the password is empty
				char[] passwordChars = passwordField.getPassword();
				String password = new String(passwordChars);

				if (password.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Enter password");
					return;
				}

				// Calculate password strength and update the progress bar
				int progressBarValue = checkPassword(password);
				jProgressBar.setValue(progressBarValue);
			}
		});

		Font font = new Font("Arial", Font.PLAIN, 20);
		passwordField.setFont(font);
		btnCalculate.setFont(font);
		jProgressBar.setFont(font);
		lblStrength.setFont(font);

		// Add components to the frame
		this.getContentPane().add(passwordField);
		this.getContentPane().add(panel);
		this.getContentPane().add(btnCalculate);

		// Make the frame visible
		this.setVisible(true);
	}

	/**
	 * Main method to launch the PasswordStrengthChecker application
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		new PasswordStrengthChecker();
	}

	/**
	 * Check the password and calculate its strength
	 * 
	 * @param password
	 * @return
	 */
	protected int checkPassword(String password) {
		int totalProgressBarValue = 0;

		if (hasMoreThan8Characters(password)) {
			totalProgressBarValue += 20;
		}
		if (containsDigit(password)) {
			totalProgressBarValue += 20;
		}
		if (containsLowerCase(password)) {
			totalProgressBarValue += 20;
		}
		if (containsUpperCase(password)) {
			totalProgressBarValue += 20;
		}
		if (containsSpecialCharacters(password)) {
			totalProgressBarValue += 20;
		}
		return totalProgressBarValue;
	}

	/**
	 * This function checks if the string contains at least one lowercase letter.
	 * 
	 * @param password
	 * @return
	 */
	private boolean containsLowerCase(String password) {
		return password.chars().anyMatch(Character::isLowerCase);
	}

	/**
	 * This function checks if the string contains at least one UpperCase letter.
	 * 
	 * @param password
	 * @return
	 */
	private boolean containsUpperCase(String password) {
		return password.chars().anyMatch(Character::isUpperCase);
	}

	/**
	 * This function checks if the string contains at least one digit.
	 * 
	 * @param password
	 * @return
	 */
	private boolean containsDigit(String password) {
		return password.chars().anyMatch(Character::isDigit);
	}

	/**
	 * This function checks if the string contains special characters.
	 * 
	 * @param password
	 * @return
	 */
	private boolean containsSpecialCharacters(String password) {
		return password.chars().anyMatch(ch -> ",.;:!@#$%*".indexOf(ch) != -1);
	}

	/**
	 * This function checks if the string has more than 8 characters.
	 * 
	 * @param password
	 * @return
	 */
	private boolean hasMoreThan8Characters(String password) {
		return password.length() > 8;
	}

}
