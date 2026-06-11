import java.util.*;
public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a password (Min length 8, Max length 20 characters): ");
        System.out.println("No blank Spaces allowed.");
        String password = sc.nextLine();
        String[] commonPasswords = {
        "password",
        "password123",
        "12345678",
        "qwerty",
        "admin"
        };
        if (password.contains(" ")) {
            System.out.println("Password contains blank spaces.");
            sc.close();
        return;
        }
        if (password.length() < 8) {
            System.out.println("Password is too short.");
            sc.close();
            return;
        }
        if (password.length() > 20) {
            System.out.println("Password exceeds maximum length.");
            sc.close();
            return;
        }
        for (String p : commonPasswords) {
        if (password.equalsIgnoreCase(p)) {
        System.out.println("WARNING: Common password detected!");
        sc.close();
        return;
        }
        }
        boolean upper=false;
        boolean lower=false;
        boolean digit=false;
        boolean special=false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            } else if (Character.isLowerCase(ch)) {
                lower = true;
            } else if (Character.isDigit(ch)) {
                digit = true;
            } else if ((ch >= 33 && ch <= 47) || (ch >= 58 && ch <= 64) || (ch >= 91 && ch <= 96) || (ch >= 123 && ch <= 126)) {
            special = true;
            }
            }
            int score=0;
            if (lower){
                score++;
            }
            if (upper){
                score++;
            }
            if (digit){
                score++;
            }
            if (special){
                score++;
            }
           if (score == 4) {
            System.out.println("Password is Strong.Verified.");
            }
            else if (score == 3) {
            System.out.println("Password is Medium.");
            }
            else if (score == 2) {
            System.out.println("Password is weak.");
            }
            else {
            System.out.println("Password is Very VERY Weak. ARE U FR?");
            }
            System.out.println("Password Strength Score: " + score + "/4");
            System.out.println("Score 1: Very Weak\nScore 2: Weak\nScore 3: Medium\nScore 4: Strong");
            
            if(score != 4){
                if(!upper){
                    System.out.println("Add at least one uppercase letter.");
                }
                if(!lower){
                    System.out.println("Add at least one lowercase letter.");       
                 }
                if(!digit){
                    System.out.println("Add at least one digit.");
                }
                if(!special){
                    System.out.println("Add at least one special character.");
                }
            }
            sc.close();
            }
    }
