/*
 * Class: CMSC203 
 * Instructor:Ahmed Tarek
 * Description: (In this project we need to make a grading calculator using different types of loopes)
 * Due: 02/11/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment 
  independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: ____Arbab Saghir______
*/
import java.io.File;

import java.io.PrintWriter;
import java.util.Scanner;

public class GradeCalculator{
	public static void main(String[]args) {
		Scanner keyboard = new Scanner(System.in);
		String CourseName= "";
		boolean defaultConfigused= false;
		
		String cat1 = "Projects";
		String cat2 = "Quizzes";
		String cat3 = "Exams";
		
		int w1 = 40;
		int w2 = 30;
		int w3 = 30;
		
		System.out.println("=========================");
		System.out.println("CMSC203 Project 1 - Grade Calculator");
		System.out.println();
		System.out.println("Loading configuaration from gradeconfig.txt..");
		
		try (Scanner config = new Scanner(new File("gradeconfig.txt"))){
			
			CourseName = config.nextLine();
			int numCategories = config.nextInt();
			
			if (numCategories !=3) {
				throw new Exception();
			}
			
			cat1 = config.next();
			w1 = config.nextInt();
			
			cat2 = config.next();
			w2 = config.nextInt();
			
			cat3 = config.next();
			w3 = config.nextInt();
			
			if(w1+w2+w3 != 100) {
				throw new Exception();
			}
			System.out.print("Configuration loaded successfully.");
			config.close();
			
			} catch (Exception e) {
				defaultConfigused = true;
				CourseName = "Default Course";
				System.out.println("Invalid or missing config file. Using default configuration");
				
				
			}
		System.out.println();
		System.out.println("using input file: grades_input.txt");
		System.out.println("using output file: grades_report.txt");
		System.out.println();
		System.out.println("Reading student scores..");
		System.out.println();
		
		double avg1 = 0, avg2= 0, avg3=0;
		
		String firstName= "";
		String lastName= "";
		
		
		try {
			File inFile = new File("grades_input.txt");
			System.out.println("DEBUG: " + inFile.getAbsolutePath());
			Scanner input= new Scanner(inFile);
			
			firstName = input.nextLine();
			lastName = input.nextLine();
			
			for(int i=0; i<3; i++) {
				String categoryName= input.nextLine();
				int count = input.nextInt();
				double sum = 0;
				
				for(int j = 0; j< count; j++) {
					sum += input.nextDouble();
				}
				input.nextLine();
				double avg = sum/ count;
				
				
				if (categoryName.equals(cat1)) {
					avg1 = avg;}
					else if (categoryName.equals(cat2)) {
						avg2 = avg;
						
				}else if (categoryName.equals(cat3)) {
					avg3 = avg;
					}else  {
						System.out.println("Error: Category mismatch. Skipping" + categoryName);
					}
						
	}
			input.close();
		
} 
	catch (Exception e) {
		System.out.println("Error reading grades_input.txt.Program exiting.");
		return;
	}
		System.out.println("Student: " + firstName+ "" + lastName);
		System.out.println("Course: " + CourseName);
		System.out.println();
		System.out.println("Category Results:");
		System.out.printf(" %s (%d%%): average = %.2f%n", cat1, w1, avg1);
		System.out.printf(" %s (%d%%): average = %.2f%n", cat2, w2, avg2);
		System.out.printf(" %s (%d%%): average = %.2f%n", cat3, w3, avg3);
		System.out.println();
		
		
		char plusMinus;
		do {
			System.out.println("Apply +/- grading? (Y/N): " );
			plusMinus = keyboard. next().charAt(0);
			
		}while(plusMinus!= 'Y' && plusMinus != 'y' && plusMinus != 'N' && plusMinus != 'n');
		
		
		double overall=
				(avg1 * w1/100.0)+
				(avg2 * w2/100.0)+
(avg3 * w3 / 100.0);
  
String letter = "";
if (overall >= 90)
	letter = "A";
else if (overall >= 80)
	letter = "B";
else if (overall >= 70)
	letter = "C";
else if (overall >= 60)
	letter = "D";
else 
	letter = "F";
String finalLetter = letter;

if (plusMinus == 'Y' || plusMinus == 'y') {
	double decimal = overall % 10;
	if (decimal >= 8)
	finalLetter += "+";
	else if(decimal <=2)
		finalLetter += "-";
}

System.out.println();
System.out.printf("Overall numeric average: %.2f%n", overall);
System.out.println("Base letter grade: " + letter);
System.out.println("Final letter grade: " + finalLetter);
System.out.println();

try {
	PrintWriter out = new PrintWriter("grades_report.txt");
	out.println("Course: " + CourseName);
	out.println("Student: " + firstName + " " + lastName);
	out.println();
	out.println("Category Results:");
	out.printf(" %s (%d%%): %.2f%n", cat1, w1, avg1);
	out.printf(" %s (%d%%): %.2f%n", cat2, w2, avg2);
	out.printf(" %s (%d%%): %.2f%n", cat3, w3, avg3);
	out.println();
	out.printf(" Overall Average: %.2f%n", overall);
	out.println("Final Grade: " + finalLetter);
	out.println("Default config used:" + defaultConfigused);
	out.close();
	
} 
catch (Exception e) {
	System.out.println("Error writing output file.");
}
System.out.println("Summary written to grades_report.txt.");
System.out.println("Program complete.. Goodbye!");

keyboard.close();
	}
}




				
		
	


