package com.example.leetCodeProblems.LeetCode;

public class NumberOfEmployeesWhoMetTarget {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] hours = {5,1,4,2,2};
		int target = 6,totalWorker = 0;
		
		for (int i : hours) {
			
			if (target <= i) {
				totalWorker++; 
			}
		}
		
		System.err.println(totalWorker);

	}

}
