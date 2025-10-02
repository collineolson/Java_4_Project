package java4Project_CollinOlson;

import java.util.Arrays;

public class Java4Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Declare array ages
		int[] ages = {3, 9, 23 , 64, 2, 8, 28, 93};
		
		// 1a. Print value of first element subtracted from last element
		System.out.println(ages[ages.length - 1] - ages[0]);
		
		// 1b. Declare array ages2 with 9 elements
		int[] ages2 = new int[9];
		
		// Add elements of ages to ages2
		for (int i = 0; i < ages.length; i++) {
			ages2[i] = ages[i];
		}
		
		// Add a value to the last element of ages2
		ages2[8] = 33;	
		
		// Print value of first element subtracted from last element in ages2
		System.out.println(ages2[ages2.length-1] - ages2[0]);
		
		// 1c. Calculate the average age and print to console
		int sum = 0;
		for (int j = 0; j < ages2.length; j++) {
			sum += ages2[j];
		}
		System.out.println(sum/ages2.length);
		
		// 2. Create String array and populate with names
		String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};
		
		// 2a. Loop to calculate average number of letters per name and print to console
		
		int sumNumLetters = 0;
		for (int i = 0; i < names.length; i++) {
			sumNumLetters += names[i].length();
		}
		System.out.println(sumNumLetters/ names.length);
		
		// 2b. Loop to concatenate the names and print to console
		
		StringBuilder concatNames = new StringBuilder();
		
		for (int j = 0; j < names.length; j++) {
			concatNames.append(names[j] + " ");			
		}
		System.out.println(concatNames);
		
		// 3. Access last element of any array with (array name).length - 1
		// 4. Access first element with (array name)[0]
		
		// 5. Declare new int array called nameLengths
		int[] nameLengths = new int[6];
		
		// 5. Loop to add length of each element in String array names to int array nameLengths
		for (int i = 0; i < names.length; i++) {
			nameLengths[i] = names[i].length();
		}
		
		// 6. Loop to calculate sum of all elements in nameLengths
		int sumNameLengths = 0;
		for (int j = 0; j < nameLengths.length; j++) {
			sumNameLengths += nameLengths[j];
		}
		System.out.println(sumNameLengths);
		
		// 7. Call the method named stringWordInt
		stringWordInt("Hello", 3);
		
		// 8. Call the method named fullNameMethod
		String fullName = fullNameMethod("John", "Doe");
		// Print the string fullName which was created with returned data from the called method
		System.out.println(fullName);
		
		// 9. Build array for use with the isGreaterThan100 method
		int[] arr = {20, 25, 30, 35, 40};
		// 9. Call isGreaterThan100 inside a print command
		System.out.println(isGreaterThan100(arr));
		
		// 10. Build example array
		double[] arr2 = {20, 25, 30, 35};
		// 10. Call averageArray and print to console
		System.out.println(averageArray(arr2));
		
		// 11. Build example array
		double[] arr3 = {15.0, 20.0, 25.0};
		double[] arr4 = {5.0, 10.0, 15.0};
		//11. Call isFirstAverageGreater and print to console
		System.out.println(isFirstAverageGreater(arr3, arr4));
		
		// 12. Call method willBuyDrink and print to console
		System.out.println(willBuyDrink(true, 11));
		
		//13. Call method cookOrEatOut and print to console
		System.out.println(cookOrEatOut(51, true));
	}
	
	//7. Method to concatenate a word a given number of times
	static void stringWordInt(String word, int n) {
		StringBuilder concatWord = new StringBuilder();
		
		// Loop to build the concatenated word
		for (int i = 0; i < n; i++) {
			concatWord.append(word);
		}
		// Prints concatenated word to console
		System.out.println(concatWord);
	}

	// 8. Method to return a String with a full name built from a first name and a last name
	static String fullNameMethod(String firstName, String lastName) {
		return (firstName + " " + lastName);
	}
	
	// 9. Method to return true if the sum of all ints is greater than 100
	static boolean isGreaterThan100 (int[] numbers) {
		int sum = 0;
		// For-each loop to add array numbers together
		for (int num : numbers) {
			sum += num;
		}
		
		return sum > 100;
	}
	
	//10. Method to take an array of double and returns the average of all elements
	static double averageArray (double[] numbers) {
		int sum = 0;
		for (double num : numbers) {
			sum += num;
		}
		// Returns the average
		return (sum / numbers.length);
	}
	
	// 11. Method to take two arrays of double and return true if the first array averages to greater than the second array
	static boolean isFirstAverageGreater(double[] arr1, double[] arr2) {
		double sum1 = 0;
		double sum2 = 0;
		
		for (double num : arr1) {
            sum1 += num;
        }

        for (double num : arr2) {
            sum2 += num;
        }
        
        return (sum1 / arr1.length) > (sum2 / arr2.length);
	}
	
	// 12. Method willBuyDrink
	static boolean willBuyDrink (boolean isHotOutside, double moneyInPocket) {
		if (isHotOutside == true && moneyInPocket > 10.50) {
			return true;
		}else {
			return false;
		}
	}
	
	// 13. Method of my own creation: cookOrEatOut
	/* This method takes in a double and a boolean value
	 * It then checks those values and returns a sentence based on if they meet certain criteria
	 * This method was created to solve the age old dilemma of whether or not one can or should eat at a restaurant or cook at home.*/
	
	static String cookOrEatOut(double moneyInBank, boolean isWeekend) {
		if (moneyInBank >= 50 && isWeekend == true) {
			return "Hooray! You can eat out!";
			
		}else if (moneyInBank >= 50 && isWeekend == false) {		
			return "You can eat out, but maybe you should wait for the weekend.";
			
		} else if (moneyInBank < 50 && isWeekend == true) {
			return "I guess you can eat out, but you might not have gas money.";
			
		}else {
			return "You should just eat at home.";
		}
	}
}
