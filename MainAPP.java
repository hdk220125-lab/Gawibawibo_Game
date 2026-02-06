package javaFund.gawibawibo.game;

import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		UserManager userManager = new UserManager();
		GameManager gameManager = new GameManager();
		RankingSystem rankingSystem = new RankingSystem();
		
		userManager.loadUsers();
		User loggedInUser = null;
		
		while(true) {
			if(loggedInUser == null) {
				System.out.println("\n==== 가위바위보 확장 게임 ====");
				System.out.println("1.로그인 2.회원가입 3.종료");
				int choice = sc.nextInt();
				sc.nextLine();
				
				if (choice == 1) {
					System.out.println("ID(이메일): "); String id = sc.nextLine();
					System.out.println("비밀번호: "); String pw = sc.nextLine();
					loggedInUser = userManager.login(id, pw);
					
					if(loggedInUser != null) {
						System.out.println("\n[로그인 성공]");
						System.out.println("마지막 로그인 시간: " + loggedInUser.getLastLogin());
					} else {
						System.out.println("로그인 실패! 아이디 또는 비밀번호를 확인하세요.");
					}
				} else if (choice == 2) {
					System.out.println("가입할 ID(이메일 형식): "); String id = sc.nextLine();
					if(!userManager.isValidEmail(id)) {
						System.out.println("이메일 형식이 아닙니다!"); continue;
					}
					System.out.println("가입할 비밀번호(8~12자, 대문자/숫자/특수문자 포함): "); String pw = sc.nextLine();
					if(!userManager.isValidPassword(pw)) {
						System.out.println("비밀번호 규칙에 맞지 않습니다!"); continue;
					}
					userManager.signUp(id, pw);
				} else { break;}
				
			} else {
				System.out.println("\n--- 메뉴를 선택하세요 ---");
                System.out.println("1.로그아웃 2.게임시작 3.내전적보기 4.전체랭킹보기 5.비밀번호 변경하기");
                int menu = sc.nextInt();
                
                switch (menu) {
                    case 1: userManager.saveUsers(); loggedInUser = null; System.out.println("로그아웃 되었습니다."); break;
                    case 2: gameManager.playGame(loggedInUser, sc); break;
                    case 3: 
                        System.out.printf("[내 전적] %d승 %d무 %d패 (승률: %.2f%%)\n", 
                            loggedInUser.getWins(), loggedInUser.getDraws(), 
                            loggedInUser.getLosses(), loggedInUser.getWinRate());
                        break;
                    case 4:
                        System.out.print("1.오름차순(낮은순) 2.내림차순(높은순): ");
                        int order = sc.nextInt();
                        rankingSystem.showRanking(userManager.getUserList(), order == 1);
                        break;
                    case 5:
                        sc.nextLine();
                        System.out.print("새 비밀번호: "); String newPw = sc.nextLine();
                        if (userManager.isValidPassword(newPw)) {
                            loggedInUser.setPassword(newPw);
                            userManager.saveUsers();
                            System.out.println("비밀번호 변경이 완료되었습니다.");
                        } else { System.out.println("비밀번호 규칙에 맞지 않습니다."); }
                        break;
                }
			}
		}
	}
}