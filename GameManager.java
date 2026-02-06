package javaFund.gawibawibo.game;

import java.util.Random;
import java.util.Scanner;

public class GameManager {
	private Random random = new Random();
	private String[] choices = {"", "가위", "바위", "보"};
	
	public void playGame(User currentUser, Scanner sc) {
		System.out.println("\n==== 가위바위보 게임 시작! ====");
		System.out.println("1.가위 2.바위 3.보 중 선택하세요: ");
		int userChoice = sc.nextInt();
		
		int comChoice = random.nextInt(3) + 1;
		
		System.out.println("나: " + choices[userChoice]);
		System.out.println("컴퓨터: " + choices[comChoice]);
		
		if (userChoice == comChoice) {
			System.out.println("결과: 무승부!");
			currentUser.addDraw();
		} else if((userChoice == 1 && comChoice == 3) ||
				  (userChoice == 2 && comChoice == 1) ||
				  (userChoice == 3 && comChoice == 2)) {
			System.out.println("결과: 승리!");
			currentUser.addWin();
		} else {
			System.out.println("결과: 패배!");
			currentUser.addLoss();
		}
	}
}
