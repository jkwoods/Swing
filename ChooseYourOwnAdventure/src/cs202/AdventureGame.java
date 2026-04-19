package cs202;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

class AdventureModel {
	private StoryEvent currentEvent;
	private StoryEvent startNode;

	public AdventureModel() {
		buildStory();
		// TODO: Set currentEvent to the startNode.
	}

	private void buildStory() {

		// TODO: Rewrite your own events here. You may want to wait until you can use
		// the view to display them.

		StoryEvent victory = new StoryEvent("The mushroom gives you super powers. YOU WIN!");
		StoryEvent death = new StoryEvent("The spider was venomous. GAME OVER.");
		StoryEvent walk = new StoryEvent("You keep walking safely into the sunlight.");

		StoryEvent forest = new StoryEvent("You find a glowing mushroom in the forest.");
		forest.addChoice("Eat it", victory);
		forest.addChoice("Ignore it", walk);

		StoryEvent cave = new StoryEvent("It's dark. You hear a skittering sound.");
		cave.addChoice("Light a torch", walk);
		cave.addChoice("Feel around", death);

		this.startNode = new StoryEvent("You wake up at the mouth of a cold cave.");
		this.startNode.addChoice("Enter Cave", cave);
		this.startNode.addChoice("Walk to Forest", forest);

		victory.addChoice("Restart", this.startNode);
		death.addChoice("Restart", this.startNode);
		walk.addChoice("Restart", this.startNode);
	}

	public void makeChoice(String choice) {
		// TODO: get the next event. See instructions.
	}

	public String getCurrentText() {
		return null; // TODO: return the current description
	}

	public String[] getCurrentOptions() {
		return null; // TODO: return the current options
	}
}

class AdventureView {
	private JTextArea storyArea;
	private JPanel buttonPanel;

	public AdventureView() {

		// TODO: Feel free to change the size of the text area
		this.storyArea = new JTextArea(8, 30);
		this.buttonPanel = new JPanel();

		// TODO: call setSize(), setLayout(), and setTitle() here, as the instruction
		// indicate

		// TODO: uncomment this line to tell the program to stop running if the window
		// is closed
		// this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		// TODO: uncomment the Colors and Styling settings
		/*
		 * this.storyArea.setEditable(false); this.storyArea.setLineWrap(true);
		 * this.storyArea.setWrapStyleWord(true); this.storyArea.setFont(new
		 * Font("Serif", Font.BOLD, 18)); this.storyArea.setBackground(Color.darkGray);
		 * this.storyArea.setForeground(Color.WHITE); this.storyArea.setMargin(new
		 * Insets(20, 20, 20, 20)); this.buttonPanel.setBackground(Color.RED);
		 */

		// TODO place the storyArea and button panel with this.add(...)
	}

	public void updateDisplay(String text, String[] options, java.awt.event.ActionListener listener) {
		// make the main text
		storyArea.setText(text);

		// remake the button panel
		buttonPanel.removeAll();

		// for each story option ...
		for (int i = 0; i < options.length; i++) {

			// make a new button
			JButton btn = new JButton(options[i]);

			// this makes it so your View knows to "listen" for a user click of this button
			btn.addActionListener(listener);

			// TODO: Set your background and foreground colors for your buttons
			// btn.setBackground(Color.LIGHT_GRAY);
			// btn.setForeground(Color.BLACK);

			// TODO: add btn to buttonPanel
		}

		// TODO: You need to rewrite your button panel with your new options
		// Call revalidate and repaint as described in instructions
	}
}

class AdventureController implements ActionListener {
	private AdventureModel model;
	private AdventureView view;

	public AdventureController(AdventureModel m, AdventureView v) {
		// TODO: set this.model and this.view, then call refresh()
	}

	public void actionPerformed(ActionEvent e) {
		// TODO: have the Model make a choice. See instructions.
	}

	private void refresh() {
		// TODO: get the current text and options and update the View's display.
		// See instructions
	}
}

public class AdventureGame {
	public static void main(String[] args) {

		// this line makes sure Java Swing runs smoothly
		SwingUtilities.invokeLater(() -> {

			// these lines set up the whole game
			AdventureView view = new AdventureView();
			AdventureModel model = new AdventureModel();
			new AdventureController(model, view);

			// TODO: uncomment this line to make your game visible!
			// view.setVisible(true);
		});
	}
}