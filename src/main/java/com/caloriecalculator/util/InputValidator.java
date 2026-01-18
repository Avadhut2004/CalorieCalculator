package com.caloriecalculator.util;


public class InputValidator {
public static void validate(int age, double height, double weight) {
if (age <= 0 || age > 120)
throw new IllegalArgumentException("Invalid age");
if (height <= 50 || height > 300)
throw new IllegalArgumentException("Invalid height");
if (weight <= 20 || weight > 500)
throw new IllegalArgumentException("Invalid weight");
}
}