package com.caloriecalculator.model;


import com.caloriecalculator.enums.Gender;
import com.caloriecalculator.enums.ActivityLevel;


public class UserProfile {
private int age;
private double heightCm;
private double weightKg;
private Gender gender;
private ActivityLevel activityLevel;


public UserProfile(int age, double heightCm, double weightKg, Gender gender, ActivityLevel activityLevel) {
this.age = age;
this.heightCm = heightCm;
this.weightKg = weightKg;
this.gender = gender;
this.activityLevel = activityLevel;
}


public int getAge() { return age; }
public double getHeightCm() { return heightCm; }
public double getWeightKg() { return weightKg; }
public Gender getGender() { return gender; }
public ActivityLevel getActivityLevel() { return activityLevel; }
}