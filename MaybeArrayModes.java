import java.util.Scanner;
import java.util.Random;
public class MaybeArrayModes {
	public static final int KEYS = 12;
	public static final int MODES = 7;
		public static void main(String[] args) {
			String response = " ";
			Random rKeys = new Random();
			Random rModes = new Random();
			Scanner s = new Scanner(System.in);
				do {
					//randomize key and mode each at the beginning of each loop
					int key = rKeys.nextInt(KEYS);
						String keyQ = " ";
					switch(key) { //randomizing the key and switching it to text
						case 0:
							keyQ = "B";
							break;
						case 1:
							keyQ = "A#/Bb";
							break;
						case 2:
							keyQ = "A";
							break;
						case 3:
							keyQ = "G#/Ab";
							break;
						case 4:
							keyQ = "G";
							break;
						case 5:
							keyQ = "F#/Gb";
							break;
						case 6:
							keyQ = "F";
							break;
						case 7:
							keyQ = "E";
							break;
						case 8:
							keyQ = "D#/Eb";
							break;
						case 9:
							keyQ = "D";
							break;
						case 10:
							keyQ = "C#/Db";
							break;
						case 11:
							keyQ = "C";
							break;
					}
					int mode = rModes.nextInt(MODES);
					String modeQ = " ";
					int arrayShift = 0;
					switch(mode) {//randomizing mode and assigning it text as well as assigning it a value to array shift in order to find our correct answer
					case 0:
						modeQ = "Ionian";
						arrayShift = 0;
						break;
					case 1:
						modeQ = "Dorian";
						arrayShift = 2;
						break;
					case 2:
						modeQ = "Phrygian";
						arrayShift = 4;
						break;
					case 3:
						modeQ = "Lydian";
						arrayShift = 5;
						break;
					case 4:
						modeQ = "Mixolydian";
						arrayShift = 7;
						break;
					case 5:
						modeQ = "Aeolian";
						arrayShift = 9;
						break;
					case 6:
						modeQ = "Locrian";
						arrayShift = 11;
					}
						String check = "";
						int correctDegree = mode+1; //mode starts at 0 so if no +1 ionian = 1st scale degree wouldn't be correct
						do {
							System.out.println("What is the scale degree that helps find the "+modeQ+ " scale? \nEnter only the number:");
								int guessDegree = s.nextInt();
								if(correctDegree == guessDegree) { //compares correct to guessed
									System.out.println("Correct!");
									check = "Correct";
								}
								else {
									System.out.println("Incorrect try again!");
									check = "Incorrect";
								}
						}while(check.equals("Incorrect")); //loops until "check" is changed
						String[] notes = {"B", "A#/Bb", "A", "G#/Ab", "G", "F#/Gb", "F", "E", "D#/Eb", "D", "C#/Db", "C"}; 
						//setting up array of notes, backwards because modes go backwards through chromatic scale
						String guessScale = " ";
						s.nextLine();
						do {
							System.out.println("So, what is the relative major scale of the "+keyQ+" " +modeQ+" scale? \nCapitlization and order of enharmonics matter! (Example: G#/Ab (must include both))");
						guessScale = s.nextLine();
							if(guessScale.equals(notes[(key+arrayShift)%notes.length])) {
								//user guesses scale, program compares it to the original key shifted by the amount it should have because of the switch statement
								check = "Correct";
								System.out.println("Correct!");
							}
							else {
								System.out.println("Incorrect! Try again!");
								check = "Incorrect";
							}
						}while(check.equals("Incorrect"));//loops until check is changed
						
						System.out.println("Well done! What major scale will you play in "+keyQ+" " +modeQ+"?");
						do {
							if(s.nextLine().equals(guessScale)) {
								System.out.println("Correct!");
								check = "Correct";
							}
							else {
								System.out.println("Incorrect. Try again! \nWhat major scale will you play?");
								check = "Incorrect";
							}
						}while(check.equals("Incorrect"));
						
						do {
							System.out.println("What note will you start on in "+keyQ+" " +modeQ+"?");
							if(s.nextLine().equals(keyQ)) {
								System.out.println("Correct!");
								check = "Correct";
							}
							else {
								System.out.println("Incorrect. Try again! \nWhat major scale will you play in "+keyQ+" " +modeQ+"?");
								check = "Incorrect";
							}
						}while(check.equals("Incorrect"));
						//practice help
						System.out.println("Awesome job! That means in order to play "+keyQ+" " +modeQ+", you play "+guessScale+" major starting with " +keyQ+"!");
						System.out.println("Would you like to play again?");
						response = s.nextLine();
				}while(response.equalsIgnoreCase("Yes"));
				System.out.println("Exiting program");
				System.exit(0);
		}        
}
