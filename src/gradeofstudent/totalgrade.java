package gradeofstudent;
import java.util.Scanner;

public class totalgrade{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Enter marks: ");
int marks = sc.nextInt();

char grade;

if (marks >= 90) {
grade = 'A';
} else if (marks >= 75) {
grade = 'B';
} else if (marks >= 60) {
grade = 'C';
} else if (marks >= 50) {
grade = 'D';
} else {
grade = 'F';
}

System.out.println("Grade: " + grade);
}
}