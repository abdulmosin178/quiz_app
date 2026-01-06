import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class quiz_app {
    public static void main(String[] args){
        System.out.println("Java Quiz");
        System.out.println("Who Score 3 double century in ODIS?");
        System.out.println("1.Rohit Sharma");
        System.out.println("2.Virat Kohli");
        System.out.println("3.MS Dhoni");
        System.out.println("4.Sachin Tendulkar");
        Scanner sc = new Scanner(System.in);
        while(true){
            int answer = sc.nextInt();
            if (answer == 1) {
                System.out.println("Correct Answer");
                break;
            } else {
                System.out.println("Wrong Answer");
            }
        }


    }
}
