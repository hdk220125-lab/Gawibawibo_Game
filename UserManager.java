package javaFund.gawibawibo.game;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.io.*;

public class UserManager {
	private List<User> userList = new ArrayList<>();
	private final String FILE_PATH = "C:\\Temp\\users.dat";
	
	public void loadUsers() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return; // 파일이 없으면 그냥 리턴 (처음 실행 시)

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            userList = (List<User>) ois.readObject(); // 파일 내용을 리스트로 복구
        } catch (Exception e) {
            System.out.println("데이터 로드 실패: " + e.getMessage());
        }
    }
	
	public void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(userList); // 리스트 전체를 파일에 저장
            System.out.println("전적이 파일에 저장되었습니다.");
        } catch (IOException e) {
            System.out.println("데이터 저장 실패: " + e.getMessage());
        }
    }
	
	public boolean isValidEmail(String email) {
		String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
		return Pattern.matches(emailRegex, email);
	}
	
	public boolean isValidPassword(String password) {
		if(password.length() < 8 || password.length() > 12) return false;
		
		boolean hasUpper = false;
		boolean hasDigit = false;
		boolean hasSpecial = false;
		
		for (int i = 0; i < password.length(); i++) {
			char ch = password.charAt(i);
			if(Character.isUpperCase(ch)) hasUpper = true;
			else if(Character.isDigit(ch)) hasDigit = true;
			else if("!@#$%^&*()-_=+".contains(String.valueOf(ch))) hasSpecial = true;
		}
		
		return hasUpper && hasDigit && hasSpecial;
		
	}
	
	public void signUp(String id, String pw) {
		User newUser = new User(id, pw);
		userList.add(newUser);
		System.out.println("회원가입을 환영합니다! " + id + "님!");
		saveUsers();
	}
	
	public User login(String id, String pw) {
		for (User u : userList) {
			if(u.getId().equals(id) && u.getPassword().equals(pw)) {
				u.updateLoginTime();
				return u;
			}
		}
		return null;
	}
	
	public List<User> getUserList() {
		return userList;
	}
}

