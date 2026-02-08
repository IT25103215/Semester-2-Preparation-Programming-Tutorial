public class Calculator {

    public static int add(int a, int b)
    {
      return a + b;
    }

    public static int multiply(int a, int b)
    {
        return a * b;
    }

    public static int square(int num )
    {
        return num * num;
    }


    public static void main(String[] args) {

        //calculate first experssion
        int result1 = square(add(multiply(3, 4), multiply(5, 7)));

        //calculate second expression
        int result2 = add(square(add(4, 7)), square(add(8, 3)));

        //output
        System.out.println("Result 1: " + result1);
        System.out.println("Result 2: " + result2);
    }
}
