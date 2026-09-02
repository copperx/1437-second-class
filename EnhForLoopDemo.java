public class EnhForLoopDemo
{
    public static void main(String[] args)
    {
        int[] array = {-7, 10, 42, 80};

        int sum = 0;
        // Use an enhanced for loop to iterate over every 
        // element of the array (also called an array traversal).
        for(int element : array)
        {
            sum += element;
        }
        System.out.println("The sum is " + sum);

        // COMMON MISTAKE -- Trying to change the element in an
        // enhanced for loop. If you need to change the array, use
        // a regular for loop.
        // Example: Try to multiply each element by 2
        for(int element : array)
        {
            element *= 2;    // Error: This is just a copy! it won't change array
        }
        // Proof: print the array. It prints the original, unmodified array
        for(int element : array)
        {
            System.out.println(element);
        }

        // Example: Using an enhanced for loop to traverse an array of strings
        String[] devices = {"Phone", "Projector", "Pointer"};
        // Print all the values with an enhanced for loop
        for(String e : devices)
        {
            System.out.println(e);
        }
    }
}