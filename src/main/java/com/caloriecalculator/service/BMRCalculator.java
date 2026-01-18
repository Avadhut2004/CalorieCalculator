package com.caloriecalculator.service;


import com.caloriecalculator.model.UserProfile;
import com.caloriecalculator.enums.Gender;


public class BMRCalculator {
// Mifflin–St Jeor Equation
public double calculate(UserProfile user) {
if (user.getGender() == Gender.MALE) {
return 10 * user.getWeightKg() + 6.25 * user.getHeightCm() - 5 * user.getAge() + 5;
} else {
return 10 * user.getWeightKg() + 6.25 * user.getHeightCm() - 5 * user.getAge() - 161;
}
}
}