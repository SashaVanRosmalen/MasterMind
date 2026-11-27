package masterMind;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class MasterMindFunctions {
	String[] colors = { "Green", "Yellow", "Red", "Purple", "Orange", "Blue" };
	String[] codeMakerHole = { "", "", "", "" };
	String[] codeBreakerHole = { "", "", "", "" };
	String[] secretCodeFields = { "", "", "", "" };
	public int winCondition = 0;

	public String[] randomCodeGenerator(int codeLength) {
		Random random = new Random();

		try {
			secretCodeFields = new String[codeLength];
		} catch (InputMismatchException ex) {
			System.out.println("That's too big");
		}

		for (int i = 0; i != secretCodeFields.length; i++) {
			secretCodeFields[i] = colors[random.nextInt(colors.length)];
		}

		return secretCodeFields;
	}

	public String[] userInputCheck(int playerHoleLength) {
		final String RESET = "\u001B[0m";
		final String RED = "\u001B[31m";
		Scanner sc = new Scanner(System.in);
		codeBreakerHole = new String[playerHoleLength];
		for (int j = 0; j < codeBreakerHole.length; j++) {
			System.out.print("Choose a color that you want to place in hole " + (j + 1) + ": ");
			boolean isValid = false;
			do {
				codeBreakerHole[j] = sc.next();
				for (int i = 0; i < colors.length; i++) {
					if (codeBreakerHole[j].equalsIgnoreCase(colors[i])) {
						isValid = true;
					}
				}
				if (isValid == false) {
					System.out.print(RED + "Invalid! \n" + RESET + "Choose a color that you want to place in hole "
							+ (j + 1) + ": ");
				}
			} while (isValid == false);
		}
		sc.close();
		return codeBreakerHole;
	}

	public String[] holesCheck(int holeLength) {
		final String RESET = "\u001B[0m";
		final String WHITE = "\u001B[37m";
		final String BLACK = "\u001B[30m";
		final String FEEDBACKB = "\u001b[37;40;1m";
		final String FEEDBACKW = "\u001b[47;1m";

		String black = FEEDBACKB + WHITE + "Black" + RESET;
		String white = FEEDBACKW + BLACK + "White" + RESET;
		String empty = "Empty";

		codeMakerHole = new String[holeLength];

//		Hole check
		for (int i = 0; i < codeBreakerHole.length; i++) {
			codeMakerHole[i] = empty;
			for (int x = 0; x < codeBreakerHole.length; x++) {
				if (codeBreakerHole[i].equalsIgnoreCase(secretCodeFields[x])) {
					codeMakerHole[i] = white;
					if (codeBreakerHole[i].equalsIgnoreCase(secretCodeFields[i])) {
						codeMakerHole[i] = black;
					}
				}
			}
			if (codeMakerHole[i].equalsIgnoreCase(black)) {
				winCondition++;
				System.out.println(winCondition);
			}
		}

//		Hole output
		System.out.println("\n=========================");
		System.out.print("|");
		for (String pin : codeMakerHole) {
			System.out.print(pin + "|");
		}
		System.out.println("\n=========================");
		System.out.print("|");
		for (String guess : codeBreakerHole) {
			System.out.print(guess + "|");
		}
		System.out.println("\n=========================\n");

		return codeMakerHole;
	}

}
