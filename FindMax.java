public class FindMax
{
    public static void main(String[] args) {
        double[][] values = {
            {-0.45, -0.01, -0.76},
            {-.89, -.12, -0.33, -0.50},
            {-0.05, -0.22}
        };

        double max = values[0][0];
        // EXERCISE: CONVERT THESE TWO LOOPS TO ENHANCED FOR LOOPS
        for(double[] row : values) { // For each row in the values matrix ...
            for(double element : row) { // For each element in the row ...
                if(element > max) {
                    max = element;
                }
            }
        }
        System.out.println("The max is " + max);
    }
}