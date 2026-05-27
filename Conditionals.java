public class Conditionals {
    public static void main(String[] args) {
        int age = 20;
        age = 15;
        if (age >= 18) {
            System.out.println("You are an adult!");
        } else {
            System.out.println("you ara not an adult");
        }
        int grade = 85;
        grade = 65;
        if (grade >= 90) {
            System.out.println("A - Excellent!");
        } else if (grade >= 80) {
            System.out.println("B - Very Good");
        } else if (grade >= 70) {
            System.out.println("C - Good");
        } else {
            System.out.println("F - Failed");
        }
        boolean isLoggedIn = true;
        isLoggedIn = false;
        if (isLoggedIn) {
            System.out.println("Welcome back Bisrat!");
        } else {
            System.out.println("Please log in first");
        }

    }
    
}
