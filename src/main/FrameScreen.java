package main;

import javax.swing.JFrame;

public class FrameScreen {
	public static void main(String[] args) {
		JFrame window = new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setResizable(false);
		window.setTitle("GameBombIT");
		
		GameScreen gameScreen = new GameScreen();
		window.add(gameScreen);
		window.pack();
		
		window.setLocationRelativeTo(null);
		window.setVisible(true);
		gameScreen.startThread();
	}
}
