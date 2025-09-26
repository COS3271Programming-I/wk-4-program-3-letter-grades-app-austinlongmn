import java.util.Scanner;

class Main {

  static Scanner userinput = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.print("Enter a test score: ");
    int testscore = userinput.nextInt();
    //note that in ASCII ... A is 65, B is 66, C is 67, etc.
    //this converts from grade to ASCII value ... the higher the grade the lower the ASCII value
    int ascii = 74 - (testscore / 10);
    if (ascii > 68) {
      ascii = 70;
    }

    int lastDigit = testscore % 10;

    String modifier;

    // Add + or - based on grade
    if (testscore >= 93 || testscore <= 59) {
      modifier = "";
    } else if (lastDigit <= 2) {
      modifier = "-";
    } else if (lastDigit >= 7) {
      modifier = "+";
    } else {
      modifier = "";
    }

    System.out.println("Grade = " + (char) ascii + modifier);
  }
}
