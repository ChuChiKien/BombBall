package tool;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import bg.quaBomb;

public class Quality {
	public int x,y;
	public int speed;
	public int life;
	public int slbom;
	public int damage;
	public int index;
	public BufferedImage[] up1 = new BufferedImage[2];
	public BufferedImage[] up2 = new BufferedImage[2];
	public BufferedImage[] down1 = new BufferedImage[2];
	public BufferedImage[] down2 = new BufferedImage[2];
	public BufferedImage[] left1 = new BufferedImage[2];
	public BufferedImage[] left2 = new BufferedImage[2];
	public BufferedImage[] right1 = new BufferedImage[2];
	public BufferedImage[] right2 = new BufferedImage[2];
	public BufferedImage[] up3 = new BufferedImage[2];
	public BufferedImage[] up4 = new BufferedImage[2];
	public BufferedImage[] down3 = new BufferedImage[2];
	public BufferedImage[] down4 = new BufferedImage[2];
	public BufferedImage[] left3 = new BufferedImage[2];
	public BufferedImage[] left4 = new BufferedImage[2];
	public BufferedImage[] right3 = new BufferedImage[2];
	public BufferedImage[] right4 = new BufferedImage[2];
	public BufferedImage ball;
	public String direction;
	public quaBomb[] dsbom = new quaBomb[1000];
	public int spriteCounter = 0;
	public int spriteNum = 1;
	public Rectangle NVtouch;
	public boolean collisionOn = false;
	public boolean undeath = false;
	public int undeathCounter = 0;
	public int undeathNum = 1;
	public int speedCounter = 0;
	public int defaultSpeed;
	public boolean dadatbom = false;
}
