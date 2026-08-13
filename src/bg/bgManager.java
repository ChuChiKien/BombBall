package bg;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GameScreen;

public class bgManager {
	GameScreen gs;
	public static Bg[] bg;
	public static int mapBgNum[][];
	public static int mapObjectNum[][];
	public int countSpriteBom = 0;
	public int spriteBom = 1;
	public bgManager(GameScreen gs) {
		this.gs =gs;
		bg = new Bg[35];
		mapBgNum = new int[GameScreen.maxScreenCol][GameScreen.maxScreenRow];
		
		getBgImage();
		
		loadMap("/maps/map1.txt");
		loadObject("/maps/map_item1.txt");
	}
	
	public void getBgImage() {
		try {
			bg[0]= new Bg();
			bg[0].image = ImageIO.read(getClass().getResourceAsStream("/bg/grass.png"));
			bg[1]= new Bg();
			bg[1].image = ImageIO.read(getClass().getResourceAsStream("/bg/bienngang.png"));
			bg[1].collision = true;
			bg[2]= new Bg();
			bg[2].image = ImageIO.read(getClass().getResourceAsStream("/object/ball.png"));
			bg[2].collision = true;
			bg[3]= new Bg();
			bg[3].image = ImageIO.read(getClass().getResourceAsStream("/bg/giayvang.png"));
			bg[3].collision = true;
			bg[4]= new Bg();
			bg[4].image = ImageIO.read(getClass().getResourceAsStream("/bg/nguoigia.png"));
			bg[4].collision = true;
			bg[5]= new Bg();
			bg[5].image = ImageIO.read(getClass().getResourceAsStream("/bg/khungthanh.png"));
			bg[5].collision = true;
			bg[6]= new Bg();
			bg[6].image = ImageIO.read(getClass().getResourceAsStream("/bg/stake.png"));
			bg[6].collision = true;
			bg[7]= new Bg();
			bg[7].image = ImageIO.read(getClass().getResourceAsStream("/item/item_plusboom.png"));
			bg[8]= new Bg();
			bg[8].image = ImageIO.read(getClass().getResourceAsStream("/item/item_plusheart.png"));
			bg[9]= new Bg();
			bg[9].image = ImageIO.read(getClass().getResourceAsStream("/item/item_speedup.png"));
			bg[10]= new Bg();
			bg[10].image = ImageIO.read(getClass().getResourceAsStream("/item/item_updame.png"));
			bg[11]= new Bg();
			bg[11].image = ImageIO.read(getClass().getResourceAsStream("/bg/biendoc.png"));
			bg[11].collision = true;
			bg[12]= new Bg();
			bg[12].image = ImageIO.read(getClass().getResourceAsStream("/bg/bienro.png"));
			bg[12].collision = true;
			bg[13]= new Bg();
			bg[13].image = ImageIO.read(getClass().getResourceAsStream("/bg/biensi.png"));
			bg[13].collision = true;
			bg[14]= new Bg();
			bg[14].image = ImageIO.read(getClass().getResourceAsStream("/bg/biencoca.png"));
			bg[14].collision = true;
			bg[15]= new Bg();
			bg[15].image = ImageIO.read(getClass().getResourceAsStream("/bg/bienpepsi.png"));
			bg[15].collision = true;
			bg[16]= new Bg();
			bg[16].image = ImageIO.read(getClass().getResourceAsStream("/bg/grass1.png"));
			bg[16].collision = true;
			bg[17]= new Bg();
			bg[17].image = ImageIO.read(getClass().getResourceAsStream("/bg/khungthanh.png"));
			bg[17].collision = true;
			bg[18]= new Bg();
			bg[18].image = ImageIO.read(getClass().getResourceAsStream("/object/fire.png"));
			
			bg[19]= new Bg();
			bg[19].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb1.png"));
			bg[19].collision = true;
			bg[20]= new Bg();
			bg[20].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb2.png"));
			bg[20].collision = true;
			bg[21]= new Bg();
			bg[21].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb3.png"));
			bg[21].collision = true;
			bg[22]= new Bg();
			bg[22].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb4.png"));
			bg[22].collision = true;
			bg[23]= new Bg();
			bg[23].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb5.png"));
			bg[23].collision = true;
			bg[24]= new Bg();
			bg[24].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb6.png"));
			bg[24].collision = true;
			bg[25]= new Bg();
			bg[25].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb7.png"));
			bg[25].collision = true;
			bg[26]= new Bg();
			bg[26].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb8.png"));
			bg[26].collision = true;
			bg[27]= new Bg();
			bg[27].image = ImageIO.read(getClass().getResourceAsStream("/bg/gb9.png"));
			bg[27].collision = true;
			bg[28]= new Bg();
			bg[28].image = ImageIO.read(getClass().getResourceAsStream("/bg/cuptaivoi.png"));
			bg[28].collision = true;
			bg[29]= new Bg();
			bg[29].image = ImageIO.read(getClass().getResourceAsStream("/bg/cupwc.png"));
			bg[29].collision = true;
			bg[30]= new Bg();
			bg[30].image = ImageIO.read(getClass().getResourceAsStream("/object/fireball1.png"));
			bg[31]= new Bg();
			bg[31].image = ImageIO.read(getClass().getResourceAsStream("/object/fireball2.png"));
			bg[32]= new Bg();
			bg[32].image = ImageIO.read(getClass().getResourceAsStream("/bg/cup.png"));
			bg[32].collision = true;
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public void loadMap(String selectMap) {
		try {
			InputStream is = getClass().getResourceAsStream(selectMap);
			BufferedReader rbg = new BufferedReader(new InputStreamReader(is));
			
			int col = 0;
			int row = 0;
			while(col<GameScreen.maxScreenCol && row<GameScreen.maxScreenRow) {
				String line = rbg.readLine();
				
				while(col<GameScreen.maxScreenCol) {
					String numbers[] = line.split(" ");
					int num = Integer.parseInt(numbers[col]);
					
					mapBgNum[col][row] = num;
					col++;
				}
				if(col == GameScreen.maxScreenCol) {
					col = 0;
					row++;
				}
			}
			rbg.close();
		}catch(Exception e) {
			
		}
		
	}
		
	public void loadObject(String selectMap) {
		try {
			InputStream is = getClass().getResourceAsStream(selectMap);
			BufferedReader rbg = new BufferedReader(new InputStreamReader(is));
			
			int col = 0;
			int row = 0;
			while(col<GameScreen.maxScreenCol && row<GameScreen.maxScreenRow) {
				String line = rbg.readLine();
				
				while(col<GameScreen.maxScreenCol) {
					String numbers[] = line.split(" ");
					int num = Integer.parseInt(numbers[col]);
					
					GameScreen.toadoobject[col][row] = num;
					col++;
				}
				if(col == GameScreen.maxScreenCol) {
					col = 0;
					row++;
				}
			}
			rbg.close();
		}catch(Exception e) {
			
		}
		
	}
	
	public void draw(Graphics2D g2) {
		int col = 0;
		int row = 0;
		int x =0;
		int y =0;
		while(col < GameScreen.maxScreenCol && row < GameScreen.maxScreenRow) {
			int bgNum = mapBgNum[col][row];
			g2.drawImage(bg[bgNum].image,x,y,GameScreen.tileSize,GameScreen.tileSize,null);
			col ++;
			x += GameScreen.tileSize;
			if(col == GameScreen.maxScreenCol) {
				col = 0;
				x = 0;
				row ++;
				y += GameScreen.tileSize;
			}
		}
	}
	
	public void drawbomb(Graphics2D g2) {
		countSpriteBom++;
		if(countSpriteBom>10) {
			if(spriteBom == 1) {
				spriteBom =2;
			}else if(spriteBom == 2) {
				spriteBom =1;
			}
			countSpriteBom = 0;
		}
		for(int i=0;i<GameScreen.maxScreenCol;i++) {
			for(int j=0;j<GameScreen.maxScreenRow;j++) {
				if(GameScreen.toadoobject[i][j]==3) {
					if(spriteBom == 1) g2.drawImage(bg[30].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);
					if(spriteBom == 2) g2.drawImage(bg[31].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);
				}else if(GameScreen.toadoobject[i][j]==4) {
					g2.drawImage(bg[18].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==5) {
					g2.drawImage(bg[3].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==6) {
					g2.drawImage(bg[18].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==7) {
					g2.drawImage(bg[7].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==8) {
					g2.drawImage(bg[8].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==9) {
					g2.drawImage(bg[9].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==10) {
					g2.drawImage(bg[10].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==11) {
					g2.drawImage(bg[28].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}else if(GameScreen.toadoobject[i][j]==12) {
					g2.drawImage(bg[29].image,i*GameScreen.tileSize,j*GameScreen.tileSize,GameScreen.tileSize,GameScreen.tileSize,null);				
				}
			}
		}
	}
}
