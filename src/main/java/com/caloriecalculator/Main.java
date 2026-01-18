package com.caloriecalculator;


import java.util.Scanner;
import com.caloriecalculator.enums.*;
import com.caloriecalculator.model.UserProfile;
import com.caloriecalculator.service.*;
import com.caloriecalculator.util.InputValidator;


public class Main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);


System.out.print("Age: ");
int age = sc.nextInt();
System.out.print("Height (cm): ");
double height = sc.nextDouble();
System.out.print("Weight (kg): ");
double weight = sc.nextDouble();


InputValidator.validate(age, height, weight);


System.out.print("Gender (MALE/FEMALE): ");
Gender gender = Gender.valueOf(sc.next().toUpperCase());


System.out.print("Activity Level (SEDENTARY, LIGHT, MODERATE, ACTIVE, VERY_ACTIVE): ");
ActivityLevel activity = ActivityLevel.valueOf(sc.next().toUpperCase());


UserProfile user = new UserProfile(age, height, weight, gender, activity);


TDEECalculator tdeeCalc = new TDEECalculator();
GoalCalculator goalCalc = new GoalCalculator();


double tdee = tdeeCalc.calculate(user);


System.out.println("\nDaily Calories:");
System.out.println("Maintenance: " + goalCalc.forMaintenance(tdee));
System.out.println("Weight Loss: " + goalCalc.forWeightLoss(tdee));
System.out.println("Weight Gain: " + goalCalc.forWeightGain(tdee));
}
}