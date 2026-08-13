package main;

import bg.bgManager;
import tool.Quality;

public class CollisionChecker {
	GameScreen gs;
	public CollisionChecker(GameScreen gs) {
		this.gs = gs;
	}
	public void CheckBg(Quality quality) {
		int qualityLeftx = quality.x + quality.NVtouch.x;
		int qualityRightx = quality.x + quality.NVtouch.x + quality.NVtouch.width;
		int qualityTopx = quality.y + quality.NVtouch.y;
		int qualityBottomx = quality.y + quality.NVtouch.y + quality.NVtouch.height;
		
		int qualityLeftCol = qualityLeftx/GameScreen.tileSize;
		int qualityRightCol = qualityRightx/GameScreen.tileSize;
		int qualityTopRow = qualityTopx/GameScreen.tileSize;
		int qualityBottomRow = qualityBottomx/GameScreen.tileSize;
		
		int bgNum1, bgNum2;
		
		switch(quality.direction) {
		case "up":	
			qualityTopRow = (qualityTopx - quality.speed)/GameScreen.tileSize;
			int qualityTopRow1 = qualityTopx/GameScreen.tileSize;
			bgNum1 = bgManager.mapBgNum[qualityLeftCol][qualityTopRow];
			bgNum2 = bgManager.mapBgNum[qualityRightCol][qualityTopRow];
			if(bgManager.bg[bgNum1].collision == true||bgManager.bg[bgNum2].collision == true
					||GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==5||GameScreen.toadoobject[qualityRightCol][qualityTopRow]==5
					||GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==5||GameScreen.toadoobject[qualityRightCol][qualityTopRow]==11
					||GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==5||GameScreen.toadoobject[qualityRightCol][qualityTopRow]==12
					||(GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==3 && GameScreen.toadoobject[qualityLeftCol][qualityTopRow1]!=3)
					||(GameScreen.toadoobject[qualityRightCol][qualityTopRow]==3 && GameScreen.toadoobject[qualityRightCol][qualityTopRow1]!=3)) {
				quality.collisionOn = true;
			}
			break;
		case"down":
			qualityBottomRow = (qualityBottomx + quality.speed)/GameScreen.tileSize;
			int qualityBottomRow1 = qualityBottomx /GameScreen.tileSize;
			bgNum1 = bgManager.mapBgNum[qualityLeftCol][qualityBottomRow];
			bgNum2 = bgManager.mapBgNum[qualityRightCol][qualityBottomRow];
			if(bgManager.bg[bgNum1].collision == true||bgManager.bg[bgNum2].collision == true
					||GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==5||GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==5
					||GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==5||GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==11
					||GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==5||GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==12
					||(GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==3 && GameScreen.toadoobject[qualityLeftCol][qualityBottomRow1]!=3)
					||(GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==3 && GameScreen.toadoobject[qualityRightCol][qualityBottomRow1]!=3)) {
				quality.collisionOn = true;
			}
			break;
		case"left":
			qualityLeftCol = (qualityLeftx - quality.speed)/GameScreen.tileSize;
			int qualityLeftCol1 = qualityLeftx /GameScreen.tileSize;
			bgNum1 = bgManager.mapBgNum[qualityLeftCol][qualityTopRow];
			bgNum2 = bgManager.mapBgNum[qualityLeftCol][qualityBottomRow];
			if(bgManager.bg[bgNum1].collision == true||bgManager.bg[bgNum2].collision == true
					||GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==5||GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==5
					||GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==5||GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==11
					||GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==5||GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==12
					||(GameScreen.toadoobject[qualityLeftCol][qualityTopRow]==3 && GameScreen.toadoobject[qualityLeftCol1][qualityTopRow]!=3)
					||(GameScreen.toadoobject[qualityLeftCol][qualityBottomRow]==3 && GameScreen.toadoobject[qualityLeftCol1][qualityBottomRow]!=3)) {
				quality.collisionOn = true;
			}
			break;
		case"right":
			qualityRightCol = (qualityRightx + quality.speed)/GameScreen.tileSize;
			int qualityRightCol1 = qualityRightx /GameScreen.tileSize;
			bgNum1 = bgManager.mapBgNum[qualityRightCol][qualityTopRow];
			bgNum2 = bgManager.mapBgNum[qualityRightCol][qualityBottomRow];
			if(bgManager.bg[bgNum1].collision == true||bgManager.bg[bgNum2].collision == true
					||GameScreen.toadoobject[qualityRightCol][qualityTopRow]==5||GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==5
					||GameScreen.toadoobject[qualityRightCol][qualityTopRow]==5||GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==11
					||GameScreen.toadoobject[qualityRightCol][qualityTopRow]==5||GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==12
					||(GameScreen.toadoobject[qualityRightCol][qualityTopRow]==3 && GameScreen.toadoobject[qualityRightCol1][qualityTopRow]!=3)
					||(GameScreen.toadoobject[qualityRightCol][qualityBottomRow]==3 && GameScreen.toadoobject[qualityRightCol1][qualityBottomRow]!=3)) {
				quality.collisionOn = true;
			}
			break;
		}
	}
}
