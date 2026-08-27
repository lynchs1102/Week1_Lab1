import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] computations = new double[4][8];
        for (int i = 0; i < 4; i++){
            System.out.print("Enter a value for X: ");
            int x = scanner.nextInt();
            computations[i][0] = Math.log(x);
            computations[i][1] = x * Math.log(x);
            computations[i][2] = Math.pow(x, 2);
            computations[i][3] = Math.pow(x, 3);
            computations[i][4] = Math.pow(x, 4);
            computations[i][5] = Math.pow(2, x);
            computations[i][6] = Math.pow(3, x);
            computations[i][7] = Math.pow(x, x);
        }
        for (int i = 0; i < 4; i++){
            for (int j  = 0; j < 8; j++){
                System.out.print(computations[i][j] + " ");
            }
            System.out.println();
        }
    }
}