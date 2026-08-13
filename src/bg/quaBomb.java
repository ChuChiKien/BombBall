package bg;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import main.GameScreen;


public class quaBomb {
	public int xb;
	public int yb;
	public int damageBomb ;
	public boolean dadat = false;
	public boolean vacham = false;
	public boolean dadatxong = false;
	long delay =0;
	public int setPoint() {
			int tmp;
			Random r = new Random();
			tmp = r.nextInt(1, 11);
			return tmp;
	}
	Timer timer = new Timer();
	Timer timer2 = new Timer();
	TimerTask datbomb = new TimerTask() {
	public void run() {
		 for(int k=0;k<=damageBomb;k++) {
			 if(xb+k>=1 && xb+k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb+k][yb]].collision
						 && (GameScreen.toadoobject[xb+k][yb]!=5 && GameScreen.toadoobject[xb+k][yb]!=11 && GameScreen.toadoobject[xb+k][yb]!=12)  ) {
					 GameScreen.toadoobject[xb + k][yb]=4;
				 }else if(GameScreen.toadoobject[xb+k][yb]==5 || GameScreen.toadoobject[xb+k][yb]==11 || GameScreen.toadoobject[xb+k][yb]==12){
					 GameScreen.toadoobject[xb + k][yb]=6;
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
		 for(int k=0;k<=damageBomb;k++) {
			 if(xb-k>=1 && xb-k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb-k][yb]].collision 
						 && (GameScreen.toadoobject[xb-k][yb]!=5 && GameScreen.toadoobject[xb-k][yb]!=11 &&GameScreen.toadoobject[xb-k][yb]!=12)  ) {
					 GameScreen.toadoobject[xb - k][yb]=4;
				 }else if(GameScreen.toadoobject[xb-k][yb]==5 || GameScreen.toadoobject[xb-k][yb]==11 || GameScreen.toadoobject[xb-k][yb]==12){
					 GameScreen.toadoobject[xb - k][yb]=6;
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
		 for(int k=0;k<=damageBomb;k++) {
			 if(yb+k>=1 && yb+k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb][yb+k]].collision 
						 && (GameScreen.toadoobject[xb][yb+k]!=5 && GameScreen.toadoobject[xb][yb+k]!=11 && GameScreen.toadoobject[xb][yb+k]!=12) ) {
					 GameScreen.toadoobject[xb][yb+k]=4;
				 }else if(GameScreen.toadoobject[xb][yb+k]==5 || GameScreen.toadoobject[xb][yb+k]==11 || GameScreen.toadoobject[xb][yb+k]==12){
					 GameScreen.toadoobject[xb][yb+k]=6;
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
		 for(int k=0;k<=damageBomb;k++) {
			 if(yb-k>=1 && yb-k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb][yb-k]].collision 
						 && (GameScreen.toadoobject[xb][yb-k]!=5 && GameScreen.toadoobject[xb][yb-k]!=11 && GameScreen.toadoobject[xb][yb-k]!=12) ) {
					 GameScreen.toadoobject[xb][yb-k]=4;
				 }else if(GameScreen.toadoobject[xb][yb-k]==5 || GameScreen.toadoobject[xb][yb-k]==11 || GameScreen.toadoobject[xb][yb-k]==12){
					 GameScreen.toadoobject[xb][yb-k]=6;
					 break;				
				 }else {
					 break;
				 }
			  }
		 } 
	}
	};
	TimerTask xoabomb = new TimerTask() {
	public void run() {
		for(int k=0;k<=damageBomb;k++) {
			if(xb+k>=1 && xb+k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb+k][yb]].collision && GameScreen.toadoobject[xb+k][yb]!=6  ) {
					 GameScreen.toadoobject[xb + k][yb]=0;
				 }else if(GameScreen.toadoobject[xb+k][yb]==6){
					 int t =setPoint();
					 if(t==2||t==3||t==4) {
						 GameScreen.toadoobject[xb+k][yb] = 9;
					 }else if(t==5||t== 6) {
						 GameScreen.toadoobject[xb+k][yb] = 7;
					 }else if(t==7||t== 8) {
						 GameScreen.toadoobject[xb+k][yb] = 8;
					 }else if(t==9) {
						 GameScreen.toadoobject[xb+k][yb] = 10;
					 }else {
						 GameScreen.toadoobject[xb+k][yb] = 0;
					 }				 
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
		 for(int k=0;k<=damageBomb;k++) {
			 if(xb-k>=1 && xb-k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb-k][yb]].collision && GameScreen.toadoobject[xb-k][yb]!=6 ) {
					 GameScreen.toadoobject[xb - k][yb]=0;
				 }else if(GameScreen.toadoobject[xb-k][yb]==6){
					 int t =setPoint();
					 if(t==2||t==3||t==4) {
						 GameScreen.toadoobject[xb-k][yb] = 9;
					 }else if(t==5||t== 6) {
						 GameScreen.toadoobject[xb-k][yb] = 7;
					 }else if(t==7||t== 8) {
						 GameScreen.toadoobject[xb-k][yb] = 8;
					 }else if(t==9) {
						 GameScreen.toadoobject[xb-k][yb] = 10;
					 }else {
						 GameScreen.toadoobject[xb-k][yb] = 0;
					 }
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
		 for(int k=0;k<=damageBomb;k++) {
			 if(yb+k>=1 && yb+k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb][yb+k]].collision && GameScreen.toadoobject[xb][yb+k]!=6 ) {
					 GameScreen.toadoobject[xb][yb+k]=0;
				 }else if(GameScreen.toadoobject[xb][yb+k]==6){
					 int t =setPoint();
					 if(t==2||t==3||t==4) {
						 GameScreen.toadoobject[xb][yb+k] = 9;
					 }else if(t==5||t== 6) {
						 GameScreen.toadoobject[xb][yb+k] = 7;
					 }else if(t==7||t== 8) {
						 GameScreen.toadoobject[xb][yb+k] = 8;
					 }else if(t==9) {
						 GameScreen.toadoobject[xb][yb+k] = 10;
					 }else {
						 GameScreen.toadoobject[xb][yb+k] = 0;
					 }
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
		 for(int k=0;k<=damageBomb;k++) {
			 if(yb-k>=1 && yb-k<=14) {
				 if(!bgManager.bg[bgManager.mapBgNum[xb][yb-k]].collision && GameScreen.toadoobject[xb][yb-k]!=6 ) {
					 GameScreen.toadoobject[xb][yb-k]=0;
				 }else if(GameScreen.toadoobject[xb][yb-k]==6){
					 int t =setPoint();
					 if(t==2||t==3||t==4) {
						 GameScreen.toadoobject[xb][yb-k] = 9;
					 }else if(t==5||t== 6) {
						 GameScreen.toadoobject[xb][yb-k] = 7;
					 }else if(t==7||t== 8) {
						 GameScreen.toadoobject[xb][yb-k] = 8;
					 }else if(t==9) {
						 GameScreen.toadoobject[xb][yb-k] = 10;
					 }else {
						 GameScreen.toadoobject[xb][yb-k] = 0;
					 }
					 break;				
				 }else {
					 break;
				 }
			  }
		 }
	}
	};
	
	
	public void thuchien() {
		 
		 if(dadat) {
			 timer.schedule(datbomb, 3000);
			 timer.schedule(xoabomb, 3300);
			 dadat = false;
		 }
	 }
	
}
