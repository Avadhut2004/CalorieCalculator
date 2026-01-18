package com.caloriecalculator.service;


public class GoalCalculator {
public double forWeightLoss(double tdee) {
return tdee - 500; // safe deficit
}


public double forWeightGain(double tdee) {
return tdee + 500; // safe surplus
}


public double forMaintenance(double tdee) {
return tdee;
}
}