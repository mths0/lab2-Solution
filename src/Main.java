import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nLab 2:\n");

        Scanner scanner = new Scanner(System.in);

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 1: find all longest words in a given dictionary");

            String[] dictionary = {"cat", "dog", "red", "is", "am"};
            int wordLength = longestWord(dictionary);

            for (String word : dictionary) {
                if (word.length() >= wordLength) {
                    System.out.print(word + " ");
                }
            }
            System.out.println();
        }

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 2: write a program that displays the number of occurrence of an element of array.");

            int[] numbers = {1, 1, 1, 3, 3, 5};
            int userInput = 0;
            int counter = 0;

            while (true) {
                counter = 0;
                System.out.print("Enter a number to search in the array or -1 to exit: ");
                userInput = scanner.nextInt();

                if (userInput == -1)
                    break;

                for (int number : numbers) {
                    if (number == userInput)
                        counter++;
                }
                System.out.println(userInput + " occurs " + counter + " times");
            }
        }


        {
            System.out.println("--".repeat(10));
            System.out.println("Question 3: write a program that find k the largest elements in a given array, order is not required.");

            int[] numbers = {1, 4, 17, 7, 25, 3, 100};

            System.out.print("Enter the k to see the largest numbers 1-" + numbers.length + " : ");
            int k = scanner.nextInt();

            if (k <= 0 || k > numbers.length) {
                System.out.println("Invalid input. K must be between 1-" + numbers.length);
            } else {

                sortArray(numbers);

                System.out.println(k + " largest elements of the array are: ");
                for (int i = 0; i < k; i++) {
                    System.out.print(numbers[i] + " ");
                }
                System.out.println();
            }
        }

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 4: reverse an array list without creating a new array.");

            ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5, 4, 3, 2, 1));

            System.out.println("Original Array: " + numbers);

            sortArrayList(numbers);

            System.out.println("Reversed Array: " + numbers);

        }

        {

            System.out.println("--".repeat(10));
            System.out.println("Question 5: write a menu driven app.");

            /*
             *1- enter a data as input   but first take a size and he fills it
             *- if user entered a wrong number display the menu again
             * dont end loop until user enter 5
             * */


            int userInput = 0;

            do {
                System.out.print("Enter array size: ");
                userInput = scanner.nextInt();
                if (userInput <= 0)
                    System.out.println("\nArray size must be a positive number!");
            } while (userInput <= 0);
            int size = userInput;

            int[] numbers = new int[size];
            fillArray(numbers, scanner);

            do {
                System.out.println("===".repeat(10));
                System.out.print("""
                        1- Fill array
                        2- Display elements of array
                        3- Search the element within array
                        4- Sort array
                        5- Stop
                        ->""");
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        System.out.println("Array has a fixed Size of " + numbers.length + ".");
                        fillArray(numbers, scanner);
                        break;
                    case 2:
                        displayArray(numbers);
                        break;
                    case 3: {
                        System.out.print("Enter a number you want to search: ");
                        userInput = scanner.nextInt();
                        boolean result = searchForNumber(numbers, userInput);
                        if (result) {
                            System.out.println(userInput + " exist in the array.");
                        } else {
                            System.out.println(userInput + " does not exist.");
                        }
                        break;
                    }
                    case 4: {
                        System.out.println("Array before Sorting: ");
                        displayArray(numbers);

                        sortArray(numbers);

                        System.out.println("Array after Sorting: ");
                        displayArray(numbers);
                    }
                    break;
                    case 5:
                        break;
                    default:
                        System.out.println("Invalid input.");
                }
            } while (userInput != 5);


        }

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 6: create a method that generate a random number but with a given range.");

            System.out.print("Enter a the upper boundary inclusive: ");
            int upperBoundary = scanner.nextInt();

            System.out.print("Enter a the lower boundary inclusive: ");
            int lowerBoundary = scanner.nextInt();

            System.out.print("Enter the number of random numbers to generate: ");
            int counter = scanner.nextInt();


            for (int i = 0; i < counter; i++) {

                System.out.print(getRandomNumber(upperBoundary, lowerBoundary));

                if ((i + 1) >= (counter)) {
                    System.out.println();

                } else {
                    System.out.print(" - ");
                }
            }
        }

        scanner.nextLine();

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 7: write a method that evaluate a password strength.");
            /*
             * Three methods: checkLength, checkSpecialCharacters, checkUpperCaseLowerCase
             * total score is based on previous methods
             * Strong Password: > 8
             * moderately : > 5
             * else weak
             *
             * criteria for scoring
             * length 0-5 => 0, 6-7 => 2, > 8 => 3
             * special absence => 0, presence => 2
             * Upper case and Lower case absence => 0, both presence => 3
             * */

            System.out.print("Enter a password: ");
            String password = scanner.nextLine();
            int score = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);
            printPasswordRank(score);
        }


        {
            System.out.println("--".repeat(10));
            System.out.println("Question 8: write a method to calculate Fibonacci sequence.");

            System.out.print("Enter a number of Fibonacci terms to generate: ");
            int number = scanner.nextInt();
            if (number >= 2) {
                printFibonacci(number);
            } else {
                System.out.println("Invalid number, number must be at least 2");
            }

        }
    }

    private static void sortArrayList(ArrayList<Integer> numbers) {
        for (int i = numbers.size() - 1; i >= 0; i--) {
            numbers.add(numbers.get(i));
            numbers.remove(numbers.get(i));
        }
    }

    private static int longestWord(String[] dictionary) {
        String longest = dictionary[0];

        for (String word : dictionary) {
            if (word.length() > longest.length())
                longest = word;
        }
        return longest.length();
    }

    private static void fillArray(int[] numbers, Scanner scanner) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter a number for " + i + " index : ");
            numbers[i] = scanner.nextInt();
        }
    }

    private static void sortArray(int[] numbers) {

        int temp;
        for (int i = 0; i < numbers.length; i++) {
            for (int k = i; k < numbers.length; k++) {
                if (numbers[i] < numbers[k]) {
                    temp = numbers[i];
                    numbers[i] = numbers[k];
                    numbers[k] = temp;
                }

            }
        }
    }

    private static boolean searchForNumber(int[] numbers, int userInput) {

        for (int number : numbers) {
            if (number == userInput) {
                return true;
            }
        }
        return false;

    }

    private static void displayArray(int[] numbers) {
        for (int number : numbers) {
            System.out.print(number + ", ");
        }
        System.out.println();
    }

    private static void printFibonacci(int numberOfTerms) {
        int[] terms = fibonacci(numberOfTerms);

        for (int n : terms) {
            System.out.print(n + " ");
        }
    }

    private static int[] fibonacci(int number) {
        int[] terms = new int[number];
        terms[0] = 0;
        terms[1] = 1;

        for (int i = 2; i < terms.length; i++) {
            terms[i] = terms[i - 1] + terms[i - 2];

        }
        return terms;
    }


    private static void printPasswordRank(int score) {

        if (score >= 8) {
            System.out.println("Strong Password");
        } else if (score >= 5) {
            System.out.println("Moderately Strong Password");
        } else {
            System.out.println("Weak Password");
        }
    }

    private static int checkLength(String password) {
        int passwordLength = password.length();

        if (passwordLength >= 8)
            return 3;
        if (passwordLength >= 6)
            return 2;

        return 0;

    }

    private static int checkSpecialCharacters(String password) {
        boolean hasSpicalChar = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (!(Character.isDigit(c) || Character.isLetter(c))) {
                hasSpicalChar = true;
                break;
            }
        }
        return hasSpicalChar ? 2 : 0;
    }

    private static int checkUpperCaseLowerCase(String password) {
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowerCase = true;
            }
        }
        if (hasUpperCase && hasLowerCase)
            return 3;
        return 0;
    }


    private static int getRandomNumber(int upperBoundary, int lowerBoundary) {

        Random random = new Random();
        return random.nextInt(lowerBoundary, upperBoundary + 1);

    }
}