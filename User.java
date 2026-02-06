package javaFund.gawibawibo.game;

import java.io.Serializable;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class User implements Serializable {
	private String id;
	private String password;
	private int wins;
	private int losses;
	private int draws;
	private String lastLogin;
	
	public User(String id, String password) {
		this.id = id;
		this.password = password;
		this.wins = 0;
		this.losses = 0;
		this.draws = 0;
		updateLoginTime();
	}
	
	public void updateLoginTime() {
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter fomatter = DateTimeFormatter.ofPattern("yyyy년 MM월 dd일 a HH시 mm분");
		this.lastLogin = now.format(fomatter);
	}
	
	public double getWinRate() {
		int total = wins + losses + draws;
		if(total == 0) return 0.0;
		return (double) wins / total * 100;
	}
	
	public String getId() {
		return id;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getLastLogin() {
		return lastLogin;
	}
	public int getWins() {
		return wins;
	}
	public int getLosses() {
		return losses;
	}
	public int getDraws() {
		return draws;
	}
	
	public void addWin() {
		wins++;
	}
	public void addLoss() {
		losses++;
	}
	public void addDraw() {
		draws++;
	}
}
