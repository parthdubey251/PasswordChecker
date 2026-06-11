# PasswordChecker
A Java-based password strength analyzer that validates passwords using cybersecurity best practices and provides personalized recommendations.

# 🔐 Password Strength Checker

A Java-based password strength analyzer that validates passwords using cybersecurity best practices and provides personalized recommendations.

## Features

- Password length validation (8–20 characters)
- No blank spaces allowed
- Common password detection
- Uppercase letter detection
- Lowercase letter detection
- Digit detection
- Special character detection
- Password strength scoring
- Personalized suggestions

## Technologies Used

- Java
- Scanner Class
- Arrays
- Loops
- Conditional Statements

## How to Run

Compile:

```bash
javac PasswordCheck.java
```

Run:

```bash
java PasswordCheck
```

## Sample Inputs

### Strong Password

Input:
```
Parth123@
```

Output:
```
Password is Strong.Verified.
Password Strength Score: 4/4
```

### Medium Password

Input:
```
PARTH123@
```

Output:
```
Password is Medium.
Password Strength Score: 3/4
Add at least one lowercase letter.
```

## Future Improvements

- Java Swing GUI
- Expanded common password database
- Crack-time estimation

## Author

Parth Dubey
