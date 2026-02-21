
import java.util.Random;

public class Main {

    public static double getAverage(int[] values){
        double avg = 0;

        for(int i = 0; i < values.length; i++){
           avg += values[i];
        }

        return avg/100;
    }

    public static void main(String[] args){
        int[] dataPoints = new int[100];
        Random gen = new Random();

        for(int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = gen.nextInt(1,100)+1;
        }

        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
    }
}
