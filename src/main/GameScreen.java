package main;

import java.awt.Color;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

import bg.bgManager;
import tool.NhanVat;

public class GameScreen extends JPanel implements Runnable{
	final static int originalTileSize = 16;
	final static int scale = 3;
	Font font;
	public final static int tileSize = originalTileSize * scale;
	public final static int maxScreenCol = 16;
	public final static int maxScreenRow = 16;
	public final static int screenWidth = tileSize * maxScreenCol;
	public final static int screenHeight = tileSize * maxScreenRow;
	public static int toadoobject[][] = new int [maxScreenCol][maxScreenRow];
	
	BufferedImage tt1,tt2,tttime;
	
	public static boolean isplaying = true;
	public static boolean endgame = false;
	public static boolean startgame = true;
	public  DrawMenu menu  = new DrawMenu(this);
	public static Sound sound = new Sound();
	public static Sound sound1 = new Sound();
	public static int gameState;
	public static int previousState = 0; // lưu state trước khi vào tutorial
	public final static int menuState = 0;
	public final static int playState = 1;
	public final static int tutorialState = 2;
	public final static int tutorialState1 = 3;
	public final static int tutorialState2 = 4;
	public final static int resumState = 5;
	public final static int endState = 6;
	
	public static int time = 10800;
	
	int FPS = 60;
	
	public bgManager bgG = new bgManager(this);
	
	KeyHandler keyG = new KeyHandler(this);
	
	Thread thread;
	public CollisionChecker checkgame = new CollisionChecker(this);
	public NhanVat nv1 = new NhanVat(this,keyG,0);
	public NhanVat nv2 = new NhanVat(this,keyG,1);
	
	
	public GameScreen() {
		this.setPreferredSize(new Dimension(screenWidth+300,screenHeight));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyG);
		this.setFocusable(true);
		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				handleMouseClick(e.getX(), e.getY());
			}
		});
	}
	
	public void setupGame() {
		gameState = menuState;
		playMusic(0);
	}

	/**
	 * Xử lý click chuột trên các màn hình menu.
	 */
	public void handleMouseClick(int mx, int my) {
		if(gameState == playState) {
			// Nút PAUSE: góc phải của thanh top (x=968..1068, y=0..80)
			if(mx >= screenWidth + 200 && mx <= screenWidth + 300 && my >= 0 && my <= 80) {
				isplaying = false;
				gameState = resumState;
			}
		} else if(gameState == menuState) {
			// Menu chính: NEW GAME / TUTORIAL / EXIT GAME
			// Mỗi item cao ~tileSize*2 = 96px, bắt đầu từ y ~ tileSize*10 = 480
			int baseY = tileSize * 10;
			if(my >= baseY - 40 && my <= baseY + 20) {
				gameState = playState;
				keyG.resetgame = true;
			} else if(my >= baseY + tileSize*2 - 40 && my <= baseY + tileSize*2 + 20) {
				previousState = menuState;   // ghi nhớ từ menu
				gameState = tutorialState;
			} else if(my >= baseY + tileSize*4 - 40 && my <= baseY + tileSize*4 + 20) {
				System.exit(0);
			}
		} else if(gameState == tutorialState) {
			// Nút BACK: ảnh thoat.png tại (50,50,100,75) → click zone (50..150, 50..125)
			if(mx >= 50 && mx <= 150 && my >= 50 && my <= 125) {
				gameState = previousState;  // về menu hoặc pause tuỳ nơi vào
				return;
			}
			// Click vào nhân vật hoặc tên: y từ tileSize*5 đến tileSize*12
			// Màn hình rộng (screenWidth+300)=1068, chia đôi tại x=534
			int centerX = (screenWidth + 300) / 2;
			if(my >= tileSize*5 && my <= tileSize*12) {
				if(mx < centerX) {
					menu.selectPlayer = 0;
					gameState = tutorialState1;
				} else {
					menu.selectPlayer = 1;
					gameState = tutorialState2;
				}
			}
		} else if(gameState == tutorialState1 || gameState == tutorialState2) {
			// Click vào nút back image (50,50,100,75)
			if(mx >= 50 && mx <= 150 && my >= 50 && my <= 125) {
				gameState = tutorialState;
			}
		} else if(gameState == resumState) {
			// Popup window: x=96, y=240, w=576, h=240
			// 3 nút: CONTINUE (1/3 trái) | TUTORIAL (1/3 giữa) | QUIT (1/3 phải)
			int winX = tileSize * 2;
			int winY = tileSize * 5;
			int winW = screenWidth - (tileSize * 4);
			int winH = tileSize * 5;
			if(mx >= winX && mx <= winX + winW && my >= winY && my <= winY + winH) {
				int third = winW / 3;
				if(mx < winX + third) {
					// CONTINUE
					gameState = playState;
					isplaying = true;
				} else if(mx < winX + 2 * third) {
					// TUTORIAL – ghi nhớ từ resumState để ESC trở về đúng
					previousState = resumState;
					gameState = tutorialState;
				} else {
					// QUIT
					gameState = menuState;
					stopMusic1();
					playMusic(0);
				}
			}
		} else if(gameState == endState) {
			// End screen: NEW GAME (trái) / QUIT (phải)
			int centerX = (screenWidth + 300) / 2;
			if(mx < centerX) {
				menu.selectContinue = 0;
				gameState = playState;
				endgame = false;
				keyG.resetgame = true;
			} else {
				gameState = menuState;
				endgame = false;
				stopMusic1();
				stopMusic();
				playMusic(0);
			}
		}
	}


	public void startThread() {
		thread = new Thread(this);
		thread.start();
	}
	
	
	@Override
	public void run() {
		setupGame();
		double drawInterval = 1000000000/FPS;
		double nextDrawTime = System.nanoTime() + drawInterval;
		while(thread != null) {
			
			update();
			
			repaint();
									
			
			try {
				double remainingTime = nextDrawTime - System.nanoTime();
				
				remainingTime = remainingTime/1000000;
				
				if(remainingTime < 0) {
					remainingTime = 0;
				}
				
				Thread.sleep((long) remainingTime);
				
				nextDrawTime += drawInterval;
				
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		
	}
	
	public void update() {
		if(isplaying) {
			nv1.update();
			nv2.update();
		}
		if(keyG.resetgame) {
			nv1.setDefaultValues();
			nv2.setDefaultValues();
			bgG.loadMap("/maps/map1.txt");
			bgG.loadObject("/maps/map_item1.txt");
			isplaying =  true;
			if(endgame) endgame = false;
			stopMusic();
			playMusic1(6);
			time = 10800;
			keyG.resetgame = false;
		}
		if(time >= 0 && isplaying) {
			time--;
			if(time == 0) {
				endgame = true;
				stopMusic1();
				stopMusic();
				playMusic(5);
				isplaying = false;
			}
		}
	}
	public void paint(Graphics g) {
		super.paint(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		if(gameState == menuState || gameState == tutorialState 
				|| gameState == tutorialState1 || gameState == tutorialState2) {
			menu.draw(g2);
		}else {
			
			
			bgG.draw(g2);
			
			bgG.drawbomb(g2);
			
			nv1.draw(g2);
			
			nv2.draw(g2);
			
			if(endgame) {
				gameState = endState;
			}
			
			// ===== PANEL PHẢI: TOP BAR (timer + pause) + Ronaldo + Messi =====
			
			// -- Timer box (tuỳ chỉnh, không dùng tttime.png để tránh méo)
			g2.setColor(new Color(10, 10, 10, 220));
			g2.fillRect(screenWidth, 0, 200, 80);
			g2.setColor(new Color(80, 180, 80));
			g2.setStroke(new java.awt.BasicStroke(2.5f));
			g2.drawRect(screenWidth, 0, 199, 79);
			Font timeLabelFont = new Font("Algerian", Font.BOLD, 15);
			g2.setFont(timeLabelFont);
			g2.setColor(new Color(150, 220, 150));
			g2.drawString("TIME", screenWidth + 8, 22);
			Font timeValFont = new Font("Algerian", Font.BOLD, 36);
			g2.setFont(timeValFont);
			g2.setColor(new Color(255, 220, 30));
			g2.drawString((time/60) + " s", screenWidth + 18, 68);
			
		    
		    // -- Nút PAUSE (phải top bar): x=screenWidth+200, y=0, w=100, h=80
		    g2.setColor(new Color(15, 15, 30, 230));
		    g2.fillRect(screenWidth + 200, 0, 100, 80);
		    g2.setColor(new Color(180, 180, 180));
		    g2.setStroke(new java.awt.BasicStroke(2.5f));
		    g2.drawRect(screenWidth + 200, 0, 99, 79);
		    Font pauseFont = new Font("Algerian", Font.BOLD, 19);
		    g2.setFont(pauseFont);
		    g2.setColor(new Color(255, 220, 30));
		    g2.drawString("PAUSE", screenWidth + 213, 35);
		    g2.setColor(new Color(200, 200, 200));
		    Font pauseSub = new Font("Algerian", Font.PLAIN, 13);
		    g2.setFont(pauseSub);
		    g2.drawString("[ESC]", screenWidth + 218, 58);

		    // -- Ronaldo panel: y=80, h=344
		    try {
		    	tt1 = ImageIO.read(getClass().getResourceAsStream("/player/ttro.png"));
		    } catch (IOException e) { e.printStackTrace(); }
		    g2.drawImage(tt1, screenWidth, 80, 300, 344, null);

		    // -- Messi panel: y=424, h=344
		    try {
		    	tt2 = ImageIO.read(getClass().getResourceAsStream("/player/ttsi.png"));
		    } catch (IOException e) { e.printStackTrace(); }
		    g2.drawImage(tt2, screenWidth, 424, 300, 344, null);

		    // -- Chỉ số Ronaldo
		    Font font = new Font("Algerian", Font.BOLD, 40);
		    g.setFont(font);
		    g.setColor(Color.green.darker().darker());
		    g.drawString("" + nv1.slbom,  1000, 170);
		    g.drawString("" + nv1.life,   1000, 247);
		    g.drawString("" + nv1.damage, 1000, 323);

		    // -- Chỉ số Messi
		    Color c = new Color(0, 160, 255);
		    g.setColor(c);
		    g.drawString("" + nv2.slbom,  1000, 512);
		    g.drawString("" + nv2.life,   1000, 590);
		    g.drawString("" + nv2.damage, 1000, 665);

		    // -- Kẻ viền panel
		    g.setColor(Color.green.darker().darker());
		    // Dọc trái panel
		    g.drawLine(770, 0, 770, 766);
		    g.drawLine(769, 0, 769, 766);
		    g.drawLine(768, 0, 768, 766);
		    // Dọc phải panel
		    g.drawLine(1066, 0, 1066, 766);
		    g.drawLine(1067, 0, 1067, 766);
		    g.drawLine(1068, 0, 1068, 766);
		    // Ngang trên top
		    g.drawLine(770, 1, 1070, 1);
		    g.drawLine(770, 2, 1070, 2);
		    g.drawLine(770, 3, 1070, 3);
		    // Ngang dưới top bar (giữa timer+pause và Ronaldo)
		    g.drawLine(770, 80, 1070, 80);
		    g.drawLine(770, 81, 1070, 81);
		    g.drawLine(770, 82, 1070, 82);
		    // Ngang giữa Ronaldo và Messi
		    g.drawLine(770, 424, 1070, 424);
		    g.drawLine(770, 425, 1070, 425);
		    g.drawLine(770, 426, 1070, 426);
		    // Ngang dưới cùng
		    g.drawLine(770, 766, 1070, 766);
		    g.drawLine(770, 767, 1070, 767);
		    g.drawLine(770, 768, 1070, 768);
		    // Dọc giữa timer và pause trong top bar
		    g.drawLine(screenWidth + 200, 0, screenWidth + 200, 80);
		    g.drawLine(screenWidth + 199, 0, screenWidth + 199, 80);
		    
		    if(gameState == resumState || gameState == endState) {
				menu.draw(g2);
			}
		    
			g2.dispose();
			
		}
		
	}
	
	
	public void playMusic(int i) {	
		sound.setFile(i);
		sound.play();
		sound.loop();
	}
	
	public void stopMusic() {
		sound.stop();
	}
	public void playSE(int i) {
		sound.setFile(i);
		sound.play();
	}
	
	public void playMusic1(int i) {	
		sound1.setFile(i);
		sound1.play();
		sound1.loop();
	}
	
	public void stopMusic1() {
		sound1.stop();
	}
	public void playSE1(int i) {
		sound1.setFile(i);
		sound1.play();
	}
	
}
	

