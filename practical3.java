
public class practical3 {
    public static void main(String[] args) {

        int [][]a = new int[2][2];
        int [][]b = new int[2][2];
        int [][]c = new int[2][2];
        int [][]d = new int[2][2];

        int k = 0;

        System.out.println("First matrix:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                a[i][j] = Integer.parseInt(args[k]);
                k++;
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Second matrix:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                b[i][j] = Integer.parseInt(args[k]);
                k++;
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }

        // Addition
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Addition of two matrices:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }

        // Multiplication
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                d[i][j] = 0;

                for(int m=0; m<2; m++) {
                    d[i][j] = d[i][j] + a[i][m] * b[m][j];
                }
            }
        }

        System.out.println("Multiplication of two matrices:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                System.out.print(d[i][j] + " ");
            }
            System.out.println();
        }
    }
}
