package tool;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

import javax.imageio.ImageIO;

import bg.quaBomb;
import main.GameScreen;
import main.KeyHandler;

public class NhanVat extends Quality {
	GameScreen gs;
	KeyHandler keyG;
	int s = 0;
	int m = 0;
	Timer timer = new Timer();
	TimerTask hoibom[] = new TimerTask[1000];
	public NhanVat(GameScreen gs,KeyHandler keyG,int index) {
		this.gs = gs;
		this.keyG = keyG;
		for(int i=0;i<1000;i++) {
			dsbom[i] = new quaBomb();
			hoibom[i] = new TimerTask() {
				public void run() {
					slbom++;
				}
				
			};
		}
		this.index = index;
		NVtouch = new Rectangle(8,8,32,32);
		setDefaultValues();
		getImage();
	}
	public void setDefaultValues() {
		if(index == 0) {
			x = 48;
			y = 48;
		}else if(index == 1) {
			x = 48*14;
			y = 48*14;
		}
		keyG.up[index] = false;
		keyG.down[index] = false;
		keyG.right[index] = false;
		keyG.left[index] = false;
		keyG.bomb[index] = false;
		damage = 1;
		speed = 3;
		defaultSpeed = 3;
		life = 3;
		slbom = 1;
		direction = "down";
		if(spriteNum == 3) {
			spriteNum =2;
		}else if(spriteNum == 4) {
			spriteNum =1;
		}
		undeath = false;
	}
	
			
	public void getImage() {
		try {			
			up1[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldosau1.png"));
			down1[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotruoc1.png"));
			right1[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldophai1.png"));
			left1[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotrai1.png"));
			up2[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldosau2.png"));
			down2[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotruoc2.png"));
			right2[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldophai2.png"));
			left2[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotrai2.png"));
			up1[1] = ImageIO.read(getClass().getResourceAsStream("/player/messisau1.png"));
			down1[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitruoc1.png"));
			right1[1] = ImageIO.read(getClass().getResourceAsStream("/player/messiphai1.png"));
			left1[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitrai1.png"));
			up2[1] = ImageIO.read(getClass().getResourceAsStream("/player/messisau2.png"));
			down2[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitruoc2.png"));
			right2[1] = ImageIO.read(getClass().getResourceAsStream("/player/messiphai2.png"));
			left2[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitrai2.png"));

			up3[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldosau1mo.png"));
			down3[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotruoc1mo.png"));
			right3[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldophai1mo.png"));
			left3[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotrai1mo.png"));
			up4[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldosau2mo.png"));
			down4[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotruoc2mo.png"));
			right4[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldophai2mo.png"));
			left4[0] = ImageIO.read(getClass().getResourceAsStream("/player/ronaldotrai2mo.png"));
			up3[1] = ImageIO.read(getClass().getResourceAsStream("/player/messisau1mo.png"));
			down3[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitruoc1mo.png"));
			right3[1] = ImageIO.read(getClass().getResourceAsStream("/player/messiphai1mo.png"));
			left3[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitrai1mo.png"));
			up4[1] = ImageIO.read(getClass().getResourceAsStream("/player/messisau2mo.png"));
			down4[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitruoc2mo.png"));
			right4[1] = ImageIO.read(getClass().getResourceAsStream("/player/messiphai2mo.png"));
			left4[1] = ImageIO.read(getClass().getResourceAsStream("/player/messitrai2mo.png"));
			
			ball = ImageIO.read(getClass().getResourceAsStream("/player/gb.png"));
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public void update() {
		
		if((keyG.up[index] == true ||keyG.down[index] == true ||keyG.right[index] == true ||keyG.left[index] == true) && !undeath){
			if(keyG.up[index] == true  ) {				
				int b = x/GameScreen.tileSize;
				if(x-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					x = (b+1)* GameScreen.tileSize;
				}else if(x-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					x = b* GameScreen.tileSize;
				}
				direction = "up";
			}else if(keyG.down[index] == true ) {
				int b = x/GameScreen.tileSize;
				if(x-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					x = (b+1)* GameScreen.tileSize;
				}else if(x-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					x = b* GameScreen.tileSize;
				}
				direction = "down";		
			}else if(keyG.left[index] == true ) {
				int b = y/GameScreen.tileSize;
				if(y-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					y = (b+1)* GameScreen.tileSize;
				}else if(y-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					y = b* GameScreen.tileSize;
				}
				direction = "left";	
			}else if(keyG.right[index] == true ) {
				int b = y/GameScreen.tileSize;
				if(y-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					y = (b+1)* GameScreen.tileSize;
				}else if(y-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					y = b* GameScreen.tileSize;
				}
				direction = "right";	
			}
			collisionOn = false;
			gs.checkgame.CheckBg(this);	
			if(collisionOn == false) {
				switch(direction) {
				case"up":
					y-= speed;
					break;
				case"down":
					y+= speed;
					break;
				case"left":
					x-= speed;
					break;
				case"right":
					x+= speed;
					break;
				}
			}
			spriteCounter ++;
			if(spriteCounter > 5) {
				if(spriteNum == 1 ) {
					spriteNum =2;
				}else if(spriteNum == 2) {
					spriteNum =1;
				}
				spriteCounter = 0;
			}
		}else if(undeath) {
			collisionOn = false;
			gs.checkgame.CheckBg(this);	
			if(keyG.up[index] == true) {				
				int b = x/GameScreen.tileSize;
				if(x-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					x = (b+1)* GameScreen.tileSize;
				}else if(x-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					x = b* GameScreen.tileSize;
				}
				if(collisionOn == false) { 
					y-= speed;
				}
				direction = "up";
			}else if(keyG.down[index] == true  ) {
				int b = x/GameScreen.tileSize;
				if(x-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					x = (b+1)* GameScreen.tileSize;
				}else if(x-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					x = b* GameScreen.tileSize;
				}
				if(collisionOn == false) {
					y+= speed;
				}
				direction = "down";		
			}else if(keyG.left[index] == true ) {
				int b = y/GameScreen.tileSize;
				if(y-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					y = (b+1)* GameScreen.tileSize;
				}else if(y-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					y = b* GameScreen.tileSize;
				}
				if(collisionOn == false) {
					x-= speed;
				}
				direction = "left";	
			}else if(keyG.right[index] == true) {
				int b = y/GameScreen.tileSize;
				if(y-(b*GameScreen.tileSize) > GameScreen.tileSize*2/3) {
					y = (b+1)* GameScreen.tileSize;
				}else if(y-(b*GameScreen.tileSize) < GameScreen.tileSize/3) {
					y = b* GameScreen.tileSize;
				}
				if(collisionOn == false) {
					x+= speed;
				}
				direction = "right";	
			}
			spriteCounter ++;
			if(spriteCounter > 8) {
				if(spriteNum == 1) {
					spriteNum =3;
				}else if(spriteNum == 2) {
					spriteNum =4;
				}else if(spriteNum == 3) {
					spriteNum =2;
				}else if(spriteNum == 4) {
					spriteNum =1;
				}
				spriteCounter = 0;
			}
		}		
		if(keyG.bomb[index] == true && slbom>0 ) {
				int a = x/GameScreen.tileSize;
				int c = y/GameScreen.tileSize;
				if(x- (a*GameScreen.tileSize) > GameScreen.tileSize/2) {
					dsbom[s].xb = a+1;
				}else {
					dsbom[s].xb = a;
				}
				if(y- (c*GameScreen.tileSize) > GameScreen.tileSize/2) {
					dsbom[s].yb = c+1;
				}else {
					dsbom[s].yb = c;
				}
				if(GameScreen.toadoobject[dsbom[s].xb][dsbom[s].yb] != 3) {
					GameScreen.toadoobject[dsbom[s].xb][dsbom[s].yb] = 3;
					gs.playSE(1);
					dsbom[s].damageBomb = damage;
					dsbom[s].dadat=true;
					dadatbom = true;
					slbom--;
					s++;
					
				}
		}
		if(s>=1) {
			 dsbom[s-1].thuchien();
			 
		}
		if(dadatbom) {
			timer.schedule(hoibom[m], 3300);
			m++;
			dadatbom = false;
		}
		
		
		if(!undeath) {
			int a = x/GameScreen.tileSize;
			int c = y/GameScreen.tileSize;
			if(x- (a*GameScreen.tileSize) > GameScreen.tileSize/2) {
				a = a+1;
			}
			if(y- (c*GameScreen.tileSize) > GameScreen.tileSize/2) {
				c = c+1;
			}
			if(GameScreen.toadoobject[a][c]==4 ||GameScreen.toadoobject[a][c]==6) {
				life--;
				undeath = true;
			}	
		}
		
		if(GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]==7) {
			gs.playSE(4);
			if(slbom<5) {
				slbom++;
			}
			GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]=0;
		}else if(GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]==8) {
			gs.playSE(4);
			if(life<5) {
				life++;
			}
			GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]=0;
		}else if(GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]==9) {
			gs.playSE(4);
			if(speed == defaultSpeed) {
				speed += 3;
			}
			GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]=0;
		}else if(GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]==10) {			
			gs.playSE(4);
			if(damage<4) damage++;
			GameScreen.toadoobject[(x+NVtouch.x)/GameScreen.tileSize][(y+NVtouch.y)/GameScreen.tileSize]=0;
		}
		
		if(speed != defaultSpeed) {
			speedCounter++;
			if(speedCounter > 240) {
				speed = defaultSpeed;
				speedCounter = 0;
			}
		}
		
		
		if(undeath) {
			undeathCounter ++;
			if(undeathCounter > 240) {
				undeath = false;
				if(spriteNum == 3) {
					spriteNum =2;
				}else if(spriteNum == 4) {
					spriteNum =1;
				}
				undeathCounter = 0;
			}
		}
		
		if(life == 0) {
			gs.stopMusic();
			gs.stopMusic1();
			gs.playMusic(5);
			GameScreen.isplaying = false;
			GameScreen.endgame = true;
		}

	}
	public void draw(Graphics2D g2) {

		BufferedImage image = null;
		switch(direction) {
		case"up":
			if(spriteNum == 1) {
				image = up1[index];
			}
			if(spriteNum == 2) {
				image = up2[index];
			}
			if(spriteNum == 3) {
				image = up3[index];
			}
			if(spriteNum == 4) {
				image = up4[index];
			}
			break;
		case"down":
			if(spriteNum == 1) {
				image = down1[index];
			}
			if(spriteNum == 2) {
				image = down2[index];
			}
			if(spriteNum == 3) {
				image = down3[index];
			}
			if(spriteNum == 4) {
				image = down4[index];
			}
			break;
		case"left":
			if(spriteNum == 1) {
				image = left1[index];
			}
			if(spriteNum == 2) {
				image = left2[index];
			}
			if(spriteNum == 3) {
				image = left3[index];
			}if(spriteNum == 4) {
				image = left4[index];
			}
			break;
		case"right":
			if(spriteNum == 1) {
				image = right1[index];
			}
			if(spriteNum == 2) {
				image = right2[index];
			}
			if(spriteNum == 3) {
				image = right3[index];
			}
			if(spriteNum == 4) {
				image = right4[index];
			}
			break;
		
		}
		g2.drawImage(image, x, y,GameScreen.tileSize,GameScreen.tileSize,null);
	}
}
