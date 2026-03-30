public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("Task 1");

    System.out.print("Input n: ");
    int n = sc.nextInt();

    if (n <= 0) {
        System.out.println("Error");
    } else {
        int result = RecursionT.sumOfSquares(n);
        System.out.println("Sum " + n + " = " + result);
    }


    System.out.println("\n Task 2");
    System.out.print("Enter array size: ");
    int size2 = sc.nextInt();
    int[] arr2 = new int[size2];
    System.out.print("Enter " + size2 + " integers: ");
    for (int i = 0; i < size2; i++) arr2[i] = sc.nextInt();
    System.out.print("Enter n (how many to sum): ");
    int n2 = sc.nextInt();
    System.out.println("Result: " + RecursionT.sumArray(arr2, n2));


    System.out.println("\n Task 3");
    System.out.print("Enter n: ");
    int n3 = sc.nextInt();
    System.out.println("Result: " + RecursionT.sumN(n3));


    System.out.println("\n Task 4");
    System.out.print("Enter base b: ");
    int b4 = sc.nextInt();
    System.out.print("Enter n: ");
    int n4 = sc.nextInt();
    System.out.println("Result: " + RecursionT.sumPowers(b4, n4));


    System.out.println("\n Task 5");
    System.out.print("Enter N: ");
    int n5 = sc.nextInt();
    System.out.print("Enter " + n5 + " integers: ");
    RecursionT.reverseIntegers(sc, n5, n5);


    System.out.println("\n Task 6");
    System.out.print("Enter N: ");
    int n6 = sc.nextInt();
    System.out.println("Enter " + n6 + " strings :");
    RecursionT.reverseStrings(sc, n6);

    sc.close();
}