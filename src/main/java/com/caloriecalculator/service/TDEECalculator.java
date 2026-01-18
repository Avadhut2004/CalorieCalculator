package com.caloriecalculator.service;


import com.caloriecalculator.model.UserProfile;


public class TDEECalculator {
private final BMRCalculator bmrCalculator = new BMRCalculator();


public double calculate(UserProfile user) {
double bmr = bmrCalculator.calculate(user);
return bmr * user.getActivityLevel().multiplier;
}
}