public class Arrays2D {
    public static void main(String[] args) {
        //multidimentional arrays
        // int marks[][] = new int[3][3];

        // marks[0][0] = 2;
        // marks[0][1]= 3;
        // marks[0][2] = 4;

        // marks[1][0] = 5;
        // marks[1][1] = 6;
        // marks[1][2] = 7;

        // marks[2][0] = 8;
        // marks[2][1] = 9;
        // marks[2][2] = 10;

        // for(int row =0;row<marks.length;row++){
        //     for(int col = 0;col<marks[row].length;col++){
        //         System.out.print(marks[row][col] + " ");
        //     }
        //             System.out.println();

       // }

    int marks[][] = new int[3][];

        marks[0] = new int[1];
        marks[1] = new int[2];
        marks[2] = new int[3];

        marks[0][0] = 12;
        marks[1][0] = 13;
        marks[1][1] = 14;
        marks[2][0] = 15;
        marks[2][1] = 16;
        marks[2][2] = 18;

        for(int row =0 ;row<marks.length;row++){
            for(int col =0;col<marks[row].length;col++){
                System.out.print(marks[row][col] + " ");
            }
            System.out.println();
        }



    }
    
}
