package main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {
	Clip clip; 
	URL soundURL[] = new URL[30];
	
	public Sound() {
		soundURL[0] = getClass().getResource("/sound/backgroundmenu.wav");
		soundURL[1] = getClass().getResource("/sound/click.wav");
		soundURL[2] = getClass().getResource("/sound/boom.wav");
		soundURL[3] = getClass().getResource("/sound/boom.wav");
		soundURL[4] = getClass().getResource("/sound/bonus2.wav");
		soundURL[5] = getClass().getResource("/sound/win.wav");
		soundURL[6] = getClass().getResource("/sound/backgroundingame.wav");
	}
	public void setFile(int i) {
		try {
			// Đóng clip cũ trước khi mở file mới, tránh đè âm thanh
			if(clip != null && clip.isOpen()) {
				clip.stop();
				clip.close();
			}
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
		}catch(Exception e) {
			
		}
	}
	public void play() {
		clip.start();
	}
	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void stop() {
		clip.stop();	
	}
}
 