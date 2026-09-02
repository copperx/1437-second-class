public class TwoDimArrayDemo
{
    public static void main(String[] args)
    {
        int[][] grades = {{7,8},{10,9,11},{6,9}};

        // The outer for loop goes through all the rows
        for(int i = 0; i < grades.length; i++)
        {
            // and this inner loop goes through all the columns
            for(int j = 0; j < grades[i].length; j++)
            {
                System.out.print(grades[i][j] + " ");
            }
            // Print a newline after we have printed ALL the columns
            System.out.println();
        }
    }
}