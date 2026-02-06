package javaFund.gawibawibo.game;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RankingSystem {
	
	public void showRanking(List<User> userList, boolean isAscending) {
		if(userList.isEmpty()) {
			System.out.println("등록된 사용자가 없습니다.");
			return;
		}
		
		Comparator<User> winRateComparator = new Comparator<User>() {
			@Override
			public int compare(User u1, User u2) {
				return Double.compare(u1.getWinRate(), u2.getWinRate());
			}
		};
		
		if (isAscending) {
            Collections.sort(userList, winRateComparator);
            System.out.println("\n--- 전체 랭킹 (승률 낮은 순) ---");
        } else {
            Collections.sort(userList, winRateComparator.reversed());
            System.out.println("\n--- 전체 랭킹 (승률 높은 순) ---");
        }
		
		for (int i = 0; i < userList.size(); i++) {
            User u = userList.get(i);
            System.out.printf("%d위: %s (승률: %.2f%%, %d승 %d무 %d패)\n", 
                (i + 1), u.getId(), u.getWinRate(), u.getWins(), u.getDraws(), u.getLosses());
        }
	}
}
