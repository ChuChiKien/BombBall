package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{
	GameScreen gs;
    public boolean up[] = new boolean[2];
    public boolean down[] = new boolean[2];
    public boolean left[] = new boolean[2];
    public boolean right[] = new boolean[2];
    public boolean bomb[] = new boolean[2];
    public boolean resetgame;
    public KeyHandler(GameScreen gs) {
    	this.gs = gs;
    }
	@Override
	public void keyTyped(KeyEvent e) {	
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int code = e.getKeyCode();
		
		if(GameScreen.gameState == GameScreen.menuState) {
			if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
				gs.menu.selectNum--;
				if(gs.menu.selectNum<0) {
					gs.menu.selectNum = 2;
				}
			}
			if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
				gs.menu.selectNum++;
				if(gs.menu.selectNum>2) {
					gs.menu.selectNum = 0;
				}
			}
			if(code == KeyEvent.VK_ENTER) {
				if(gs.menu.selectNum == 0) {
					GameScreen.gameState = GameScreen.playState;
					resetgame = true;
				}else if(gs.menu.selectNum == 1) {
					GameScreen.previousState = GameScreen.menuState; // ghi nhớ từ menu
					GameScreen.gameState = GameScreen.tutorialState;
				}else if(gs.menu.selectNum == 2) {
					System.exit(0);
				}
			}
		}
		
		if(GameScreen.gameState == GameScreen.tutorialState) {
			if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
				gs.menu.selectPlayer++;
				if(gs.menu.selectPlayer>1) {
					gs.menu.selectPlayer = 0;
				}
			}
			if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
				gs.menu.selectPlayer--;
				if(gs.menu.selectPlayer<0) {
					gs.menu.selectPlayer = 1;
				}
			}
			
			if(code == KeyEvent.VK_SPACE || code == KeyEvent.VK_ENTER) {
				if(gs.menu.selectPlayer==0) {
					GameScreen.gameState = GameScreen.tutorialState1;
				}else if(gs.menu.selectPlayer==1) {
					GameScreen.gameState = GameScreen.tutorialState2;
				}
			}
			// ESC: trở về đúng trang đã mở tutorial (menu hoặc pause)
			if(code == KeyEvent.VK_ESCAPE) {
				GameScreen.gameState = GameScreen.previousState;
			}
		}
		
		if(GameScreen.gameState == GameScreen.tutorialState1 ||GameScreen.gameState == GameScreen.tutorialState2) {
			if(code == KeyEvent.VK_ESCAPE) {
				GameScreen.gameState = GameScreen.tutorialState;
			}
		}
		
		if(GameScreen.gameState == GameScreen.resumState) {
			if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
				gs.menu.selectContinue++;
				if(gs.menu.selectContinue > 2) {
					gs.menu.selectContinue = 0;
				}
			}
			if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
				gs.menu.selectContinue--;
				if(gs.menu.selectContinue < 0) {
					gs.menu.selectContinue = 2;
				}
			}
			
			if(code == KeyEvent.VK_ENTER) {
				if(gs.menu.selectContinue == 0) {
					GameScreen.gameState = GameScreen.playState;
					GameScreen.isplaying = true;
				} else if(gs.menu.selectContinue == 1) {
					GameScreen.previousState = GameScreen.resumState; // ghi nhớ từ pause
					GameScreen.gameState = GameScreen.tutorialState;
				} else {
					GameScreen.gameState = GameScreen.menuState;
					gs.stopMusic1();
					gs.playMusic(0);
				}
			}
		}
		
		if(GameScreen.gameState == GameScreen.endState) {
			if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
				gs.menu.selectContinue++;
				if(gs.menu.selectContinue > 1) {
					gs.menu.selectContinue = 0;
				}
			}
			if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
				gs.menu.selectContinue--;
				if(gs.menu.selectContinue < 0) {
					gs.menu.selectContinue = 1;
				}
			}
			
			if(code == KeyEvent.VK_ENTER) {
				if(gs.menu.selectContinue == 0) {
					GameScreen.gameState = GameScreen.playState;
					GameScreen.endgame = false;
					resetgame = true;
				}else {
					GameScreen.gameState = GameScreen.menuState;
					GameScreen.endgame = false;
					gs.stopMusic1();
					gs.stopMusic();
					gs.playMusic(0);
				}
			}
		}
		
		if(GameScreen.gameState == GameScreen.playState) {
			if(code == KeyEvent.VK_ESCAPE) {
				GameScreen.isplaying = false;
				GameScreen.gameState = GameScreen.resumState;
			}
			if(code == KeyEvent.VK_W) {
				up[0]=true;
			}
			if(code == KeyEvent.VK_S) {
				down[0]=true;
			}
			if(code == KeyEvent.VK_A) {
				left[0]=true;
			}
			if(code == KeyEvent.VK_D) {
				right[0]=true;
			}
			if(code == KeyEvent.VK_SPACE) {
				bomb[0] = true;
			}
			//
			if(code == KeyEvent.VK_UP) {
				up[1]=true;
			}
			if(code == KeyEvent.VK_DOWN) {
				down[1]=true;
			}
			if(code == KeyEvent.VK_LEFT) {
				left[1]=true;
			}
			if(code == KeyEvent.VK_RIGHT) {
				right[1]=true;
			}
			if(code == KeyEvent.VK_SHIFT) {
				bomb[1] = true;
			}
		}
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();
		
		if(GameScreen.gameState == GameScreen.playState) {
			if(code == KeyEvent.VK_W) {
				up[0]=false;
			}
			if(code == KeyEvent.VK_S) {
				down[0]=false;
			}
			if(code == KeyEvent.VK_A) {
				left[0]=false;
			}
			if(code == KeyEvent.VK_D) {
				right[0]=false;
			}
			if(code == KeyEvent.VK_SPACE) {
				bomb[0] = false;
			}
			//
			if(code == KeyEvent.VK_UP) {
				up[1]=false;
			}
			if(code == KeyEvent.VK_DOWN) {
				down[1]=false;
			}
			if(code == KeyEvent.VK_LEFT) {
				left[1]=false;
			}
			if(code == KeyEvent.VK_RIGHT) {
				right[1]=false;
			}
			if(code == KeyEvent.VK_SHIFT) {
				bomb[1] = false;
			}
		}
		
	}
   
}
