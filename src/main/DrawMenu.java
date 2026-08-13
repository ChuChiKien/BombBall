package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class DrawMenu {
	GameScreen gs;
	Graphics2D g2;
	BufferedImage image; 
	public int selectNum = 0;
	public int selectPlayer = 0;
	public int selectContinue = 0;
	BufferedImage roin4,romove,siin4,simove,background1,back;
	public DrawMenu(GameScreen gs) {
		this.gs = gs;
	}
	
	public void draw(Graphics2D g2) {
		this.g2 = g2;
		g2.setFont(g2.getFont().deriveFont(30.0f));
		g2.setColor(Color.white);
		if(GameScreen.gameState == GameScreen.menuState) {
			drawMenuScreen();
		}else if(GameScreen.gameState == GameScreen.tutorialState) {
			drawTutorialScreen();
		}else if(GameScreen.gameState == GameScreen.tutorialState1) {
			drawTutorialScreen1();
		}else if(GameScreen.gameState == GameScreen.tutorialState2) {
			drawTutorialScreen2();
		}else if(GameScreen.gameState == GameScreen.resumState) {
			drawResumScreen();
		}else if(GameScreen.gameState == GameScreen.endState) {
			drawEndScreen();
		}
	}
	public void drawMenuScreen() {
		Font font = new Font("Algerian", Font.BOLD, 70);
		g2.setFont(font);
		try {
			
			background1=ImageIO.read(getClass().getResourceAsStream("/tutorial/background12.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		g2.drawImage(background1,0,0,GameScreen.screenWidth+300,GameScreen.screenHeight,null);
		String text = "BombBall";
		int x = middle(text);
		int y = GameScreen.tileSize*3;
		g2.setColor(Color.white);
		g2.drawString(text, x+2, y+2);
		Color c = new Color(0,100,255);
		g2.setColor(c);
		g2.drawString(text, x, y);
		
		x = (GameScreen.screenWidth+300)/2;
		y += GameScreen.tileSize*2;
		g2.drawImage(gs.nv1.left1[0],x + 100,y,GameScreen.tileSize*3,GameScreen.tileSize*3,null);
		g2.drawImage(gs.nv2.right1[1],x - 250,y,GameScreen.tileSize*3,GameScreen.tileSize*3,null);
		g2.drawImage(gs.nv2.ball,x - 70,y,GameScreen.tileSize*3,GameScreen.tileSize*3,null);
		Font font1 = new Font("Algerian", Font.BOLD, 40);
		g2.setFont(font1);
		text = "NEW GAME";
		x = middle(text);
	 	y += GameScreen.tileSize*5;
		g2.setColor(Color.white);
		g2.drawString(text, x+1, y+2);
		c = new Color(0,100,255);
		g2.setColor(c);
		g2.drawString(text, x, y);
		if(selectNum == 0) {
			g2.drawString(">", x-GameScreen.tileSize, y);
		}
		
		text = "TUTORIAL";
		x = middle(text);
	 	y += GameScreen.tileSize*2;
		g2.setColor(Color.white);
		g2.drawString(text, x+1, y+2);
		c = new Color(0,100,255);
		g2.setColor(c);
		g2.drawString(text, x, y);
		if(selectNum == 1) {
			g2.drawString(">", x-GameScreen.tileSize, y);
		}
		
		text = "EXIT GAME";
		x = middle(text);
	 	y += GameScreen.tileSize*2;
		g2.setColor(Color.white);
		g2.drawString(text, x+1, y+2);
		c = new Color(0,100,255);
		g2.setColor(c);
		g2.drawString(text, x, y);
		if(selectNum == 2) {
			g2.drawString(">", x-GameScreen.tileSize, y);
		}
		
	}
	
	public void drawTutorialScreen() {
		try {		
			background1=ImageIO.read(getClass().getResourceAsStream("/tutorial/background12.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		g2.drawImage(background1,0,0,GameScreen.screenWidth+300,GameScreen.screenHeight,null);
		Font font = new Font("Algerian", Font.BOLD, 40);
		g2.setFont(font);
		String text = "PRESS SPACE TO SELECT";
		int x = middle(text);
		int y = GameScreen.tileSize*3;
		g2.setColor(Color.gray);
		g2.drawString(text, x+2, y+2+500);
		g2.setColor(Color.blue);
		g2.drawString(text, x, y+500);
		Font font1 = new Font("Algerian", Font.BOLD, 70);
		g2.setFont(font1);
		text = "PLAYER INFORMATION";
		x = middle(text);
		y = GameScreen.tileSize*3;
		g2.setColor(Color.gray);
		g2.drawString(text, x+2, y+2);
		g2.setColor(Color.blue);
		g2.drawString(text, x, y);
		
		x = middle(text);
		y = GameScreen.tileSize*5;
		g2.drawImage(gs.nv1.left1[1],x + 530,y,GameScreen.tileSize*5,GameScreen.tileSize*5,null);
		g2.drawImage(gs.nv1.right1[0],x -20,y,GameScreen.tileSize*5,GameScreen.tileSize*5,null);
		Font font2 = new Font("Algerian", Font.BOLD, 30);
		g2.setFont(font2);
		text = "CRISTIANO RONALDO";
		x = middle(text);
		y += GameScreen.tileSize*6;
		g2.setColor(Color.white);
		g2.drawString(text, x-250, y);
		if(selectPlayer == 0) {
			g2.drawString(">", x-GameScreen.tileSize-250, y);
		}
		text ="LIONEL MESSI";
		x = middle(text);
		g2.drawString(text, x+275, y);
		if(selectPlayer == 1) {
			g2.drawString(">", x-GameScreen.tileSize+275, y);
		}

		// Nút BACK: dùng ảnh thoat.png giống tutorialState1/2
		try {
			back = ImageIO.read(getClass().getResourceAsStream("/tutorial/thoat.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		g2.drawImage(back, 50, 50, 100, 75, null);
	}
	
	public void drawTutorialScreen1() {
		try {
			roin4 = ImageIO.read(getClass().getResourceAsStream("/tutorial/gioithieuronaldo.png"));
			romove=ImageIO.read(getClass().getResourceAsStream("/tutorial/ronaldomove.png"));
			back=ImageIO.read(getClass().getResourceAsStream("/tutorial/thoat.png"));
			background1=ImageIO.read(getClass().getResourceAsStream("/tutorial/background12.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		g2.drawImage(background1,0,0,GameScreen.screenWidth+300,GameScreen.screenHeight,null);
		g2.drawImage(roin4,150,200,522,416,null);
		g2.drawImage(romove,675,275,300,315,null);
		g2.drawImage(back,50,50,100,75,null);
	}
	public void drawTutorialScreen2() {
		try {
			siin4= ImageIO.read(getClass().getResourceAsStream("/tutorial/messiin4.png"));
			simove=ImageIO.read(getClass().getResourceAsStream("/tutorial/messimove.png"));
			back=ImageIO.read(getClass().getResourceAsStream("/tutorial/thoat.png"));
			background1=ImageIO.read(getClass().getResourceAsStream("/tutorial/background12.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		g2.drawImage(background1,0,0,GameScreen.screenWidth+300,GameScreen.screenHeight,null);
		g2.drawImage(siin4,150,100,522,416,null);
		g2.drawImage(simove,675,175,300,315,null);
		g2.drawImage(back,50,50,100,75,null);
	}
	
	public void drawResumScreen() {
		Font font = new Font("Algerian", Font.BOLD, 28);
		g2.setFont(font);
		int x = GameScreen.tileSize*2;
		int y = GameScreen.tileSize*5;
		int width = GameScreen.screenWidth - (GameScreen.tileSize*4);
		int height = GameScreen.tileSize*5;
		drawSubWindow(x,y,width,height);
		y += GameScreen.tileSize*3;
		// 3 nút trong popup (w=576): CONTINUE | TUTORIAL | QUIT, mỗi ô 192px
		// CONTINUE: x=96..288 → căn tại x=110
		g2.drawString("CONTINUE", x + 14, y - 20);
		if(selectContinue == 0) {
			g2.drawString("^", x + 70, y - 20 + GameScreen.tileSize);
		}
		// TUTORIAL: x=288..480 → căn tại x=295
		g2.drawString("TUTORIAL", x + 199, y - 20);
		if(selectContinue == 1) {
			g2.drawString("^", x + 255, y - 20 + GameScreen.tileSize);
		}
		// QUIT: x=480..672 → căn tại x=510
		g2.drawString("QUIT", x + 414, y - 20);
		if(selectContinue == 2) {
			g2.drawString("^", x + 430, y - 20 + GameScreen.tileSize);
		}
	}
	
	public void drawEndScreen() {
		Font font = new Font("Algerian", Font.BOLD, 30);
		g2.setFont(font);
		int x = GameScreen.tileSize*2;
		int y = GameScreen.tileSize*2;
		int width = GameScreen.screenWidth - GameScreen.tileSize*4; ;
		int height = GameScreen.screenHeight - GameScreen.tileSize*4;;
		drawSubWindow(x,y,width,height);
		
		if(gs.nv1.life > gs.nv2.life) {
			try {
				image = ImageIO.read(getClass().getResourceAsStream("/end/endRo.png"));
			} catch (IOException e) {
				e.printStackTrace();
			}
			g2.drawImage(image,x+10,y+10,width-20,height-20,null);
			String text = "NEW GAME";
			x = middle(text);
			y = 620;
			g2.setColor(Color.lightGray);
			g2.drawString(text, x - 250, y);
			g2.setColor(Color.white);
			g2.drawString(text, x  +2 - 250, y+2);
			if(selectContinue == 0) {
				g2.drawString(">", x-GameScreen.tileSize -250, y);
			}
			text = "QUIT";
			x = middle(text);
			g2.setColor(Color.lightGray);
			g2.drawString(text, x  , y );
			g2.setColor(Color.white);
			g2.drawString(text, x  +2, y);
			if(selectContinue == 1) {
				g2.drawString(">", x - GameScreen.tileSize , y);
			}
		}else if(gs.nv1.life < gs.nv2.life) {
			try {
				image = ImageIO.read(getClass().getResourceAsStream("/end/endSi.png"));
			} catch (IOException e) {
				e.printStackTrace();
			}
			g2.drawImage(image,x+10,y+10,width-20,height-20,null);
			String text = "NEW GAME";
			x = middle(text);
			y = 300;
			g2.setColor(Color.lightGray);
			g2.drawString(text, x - 250, y);
			g2.setColor(Color.white);
			g2.drawString(text, x  +2 - 250, y+2);
			if(selectContinue == 0) {
				g2.drawString(">", x-GameScreen.tileSize -250, y);
			}
			text = "QUIT";
			x = middle(text);
			g2.setColor(Color.lightGray);
			g2.drawString(text, x  , y );
			g2.setColor(Color.white);
			g2.drawString(text, x  +2, y);
			if(selectContinue == 1) {
				g2.drawString(">", x - GameScreen.tileSize , y);
			}
		}else if(gs.nv1.life == gs.nv2.life) {
			try {
				image = ImageIO.read(getClass().getResourceAsStream("/end/endDraw.png"));
			} catch (IOException e) {
				e.printStackTrace();
			}
			g2.drawImage(image,x+10,y+10,width-20,height-20,null);
			String text = "NEW GAME";
			x = middle(text);
			y = 600;
			g2.setColor(Color.lightGray);
			g2.drawString(text, x - 250, y);
			g2.setColor(Color.white);
			g2.drawString(text, x  +2 - 250, y+2);
			if(selectContinue == 0) {
				g2.drawString(">", x-GameScreen.tileSize -250, y);
			}
			text = "QUIT";
			x = middle(text);
			g2.setColor(Color.lightGray);
			g2.drawString(text, x  , y );
			g2.setColor(Color.white);
			g2.drawString(text, x  +2, y);
			if(selectContinue == 1) {
				g2.drawString(">", x - GameScreen.tileSize , y);
			}
		}
		
	}
	
	
	public void drawSubWindow(int x, int y, int width,int height) {
		Color c = new Color(0,0,0,200);
		g2.setColor(c);
		g2.fillRoundRect(x, y, width, height, 35, 35);
		c = new Color(255,255,255);
		g2.setColor(c);
		g2.setStroke(new BasicStroke(5));
		g2.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
	}
	
	public int middle(String text) {
		int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
		int x = (GameScreen.screenWidth + 300)/2 - length/2;
		return x;
	}
}
