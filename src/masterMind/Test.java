package masterMind;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MasterMindFunctions masterMindFunctions = new MasterMindFunctions();
		Scanner sc = new Scanner(System.in);
		int totalNum = 0;
		boolean isPlaying = true;
		boolean isValid = false;

		while (false == isValid) {
			try {
				totalNum = sc.nextInt();
				if (totalNum > 0) {
					isValid = true;
				}else {
					System.out.println("The number has to be bigger than 0");
				}
			} catch (InputMismatchException ex) {
				sc.nextLine();
				System.out.println("Try again");
			}
		}

		String[] secretCodeFields = masterMindFunctions.randomCodeGenerator(totalNum);

		while (isPlaying == true) {
		for (String secretCodeField : secretCodeFields) {
			System.out.println(secretCodeField);
		}

		String[] codeBreakerHole = masterMindFunctions.userInputCheck(totalNum);

		for (String codehole : codeBreakerHole) {
			System.out.println(codehole);
		}

		String[] codeMakerHole = masterMindFunctions.holesCheck(totalNum);
		}
		sc.close();

	}

}