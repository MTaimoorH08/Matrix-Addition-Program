/*a matrix 10 * 10 then b matrix 10*10 ...print c matrix of a+b */
import java.util.Scanner;

public class Matrices {
    public static void main(String[] args) {

        System.out.println("-------------matrix addition program-----------");

        int i, j, a, b;
        Scanner sc = new Scanner(System.in);
        System.out.print("rows of the matrices=  ");
        a = sc.nextInt();
        System.out.print("columns of the matrices=  ");
        b = sc.nextInt();

        int[][] c = new int[a][b];
        int[][] d = new int[a][b];
        

        System.out.print("type the values of matrix a=");

        for (i = 0; i < a; i++) {
            for (j = 0; j < b; j++) {
                c[i][j] = sc.nextInt();
            }
        }

        System.out.print("type the values of matrix b=");

        for (i = 0; i < a; i++) {
            for (j = 0; j < b; j++) {
                d[i][j] = sc.nextInt();
            }
        }

        System.out.println("your additive matrix c is =   ");

        for (i = 0; i < a; i++) {
            for (j = 0; j < b; j++) {
                System.out.print(" "+ (c[i][j]+d[i][j])); }
                System.out.println();
            }
        }

    }