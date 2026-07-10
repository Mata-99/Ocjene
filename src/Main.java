import java.util.Scanner;

public class Main {
    public static void main(String[] args){

      int ocjena = 4;

      switch (ocjena) {
          case 1:
              System.out.println("Nedovoljan!");
              break;
          case 2:
              System.out.println("Dovoljan!");
              break;
          case 3:
              System.out.println("Dobar!");
              break;
          case 4:
              System.out.println("Vrlodobar!");
              break;
          case 5:
              System.out.println("Odlican!");
              break;
          default:
              System.out.println("Neispravan unos!");
      }
    }

}
