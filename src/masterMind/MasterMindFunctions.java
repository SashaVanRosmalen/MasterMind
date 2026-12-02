package masterMind;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class MasterMindFunctions {
	String[] colors = { "Green", "Yellow", "Red", "Purple", "Orange", "Blue" };
	String[] codeMakerHoles;
	String[] codeBreakerHoles;
	String[] secretCodeFields;
	public int winCondition = 0;
	public int codeLength = 0;
	private Scanner sc = new Scanner(System.in);

	 /*the input is based on how many secretCodeHoles they want
	 * this function checks if the input is correct.
	 * either the number is negative, to big or not even a number
	 * if either of those are the case, we ask to give input again
	 * */
	public int codeLengthGenerator() {
		boolean isValid = false;
		double initialInput = 0;
		int totalNum = 0;
		while (false == isValid) {

			try {
				System.out.print("Please choose a number for the code length: ");

				initialInput = sc.nextDouble();

				if (initialInput > Integer.MAX_VALUE) {
					System.out.println("Enter a number smaller than " + Integer.MAX_VALUE);
				} else if ((int) initialInput <= 0) {
					System.out.println("The number has to be bigger than 0");
				} else {
					totalNum = (int) initialInput;
					isValid = true;
				}
				System.out.println(totalNum);
			} catch (InputMismatchException ex) {
				sc.nextLine();
				System.out.println("it has to be a number");
			}
		}
		codeLength = totalNum;
		return totalNum;

	}
	

	/**
	 * In this method we generate a random code of the length that was defined in
	 * the codeLengthGenerator.
	 */
	public String[] randomCodeGenerator() {
		Random random = new Random();

		secretCodeFields = new String[codeLength];

		for (int i = 0; i != secretCodeFields.length; i++) {
			secretCodeFields[i] = colors[random.nextInt(colors.length)];
		}

		return secretCodeFields;
	}
	

	public String[] userInputCheck() {
		final String RESET = "\u001B[0m";
		final String RED = "\u001B[31m";
		codeBreakerHoles = new String[codeLength];
		for (int j = 0; j < codeBreakerHoles.length; j++) {
			System.out.print("Choose a color that you want to place in hole " + (j + 1) + ": ");
			boolean isValid;
			do {
				isValid = false;
				codeBreakerHoles[j] = sc.next();
				for (int i = 0; i < colors.length; i++) {
					if (codeBreakerHoles[j].equalsIgnoreCase(colors[i])) {
						isValid = true;
					}
				}
				if (isValid == false) {
					System.out.print(RED + "Invalid! \n" + RESET + "Choose a color that you want to place in hole "
							+ (j + 1) + ": ");
				}
			} while (isValid == false);
		}
		return codeBreakerHoles;
	}
	

	/** In this method we compare the user input with the current secret code. */
	public String[] holesCheck() {
		final String RESET = "\u001B[0m";
		final String WHITE = "\u001B[37m";
		final String BLACK = "\u001B[30m";
		final String FEEDBACKB = "\u001b[37;40;1m";
		final String FEEDBACKW = "\u001b[47;1m";

		String black = FEEDBACKB + WHITE + "Black" + RESET;
		String white = FEEDBACKW + BLACK + "White" + RESET;
		String empty = "Empty";

		codeMakerHoles = new String[codeLength];

//		Hole check
		winCondition = 0;
		for (int i = 0; i < codeBreakerHoles.length; i++) {
			codeMakerHoles[i] = empty;
			for (int x = 0; x < codeBreakerHoles.length; x++) {
				if (codeBreakerHoles[i].equalsIgnoreCase(secretCodeFields[x])) {
					codeMakerHoles[i] = white;
					if (codeBreakerHoles[i].equalsIgnoreCase(secretCodeFields[i])) {
						codeMakerHoles[i] = black;
					}
				}
			}
			if (codeMakerHoles[i].equalsIgnoreCase(black)) {
				winCondition++;
				System.out.println(winCondition);
			}
		}
		
//		Hole output
		System.out.println("\n=========================");
		System.out.print("|");
		for (String pin : codeMakerHoles) {
			System.out.print(pin + "|");
		}
		System.out.println("\n=========================");
		System.out.print("|");
		for (String guess : codeBreakerHoles) {
			System.out.print(guess + "|");
		}
		System.out.println("\n=========================\n");

		return codeMakerHoles;
	}

	public boolean winCheck() {
		boolean hasWon = false;

		if (winCondition == codeLength) {
			System.out.println("You won");
		}

		return hasWon;
	}

}
