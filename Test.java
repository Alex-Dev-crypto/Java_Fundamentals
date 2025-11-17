public class Test {
    public static void main(String[] args) {
        // int y = 10;
        // int x = 7;

        // System.out.println("x+y");
        // System.out.println((x+y));

        //If Statement
        int age;
        age = 15;
        if (age >= 18) {
            System.out.println("You are eligible to vote!");
        }else if (age < 18) {
            System.out.println("You should be in Primary school!");

        }else {
            System.out.println("You are Young");
        }
        

        // If Statement using Char
        int score = 49;
        char grade;
        
        if(score>=90) {
            grade = 'A';
        }else if(score>=80) {
            grade = 'B';
        }else if(score>=70) {
            grade = 'C';
        }else if(score>=60) {
            grade = 'D';
        }else if(score>=50) {
            grade = 'E';
        }else {
            grade = 'F';
        }

        System.out.println("Your score is: " + score);
        System.out.println("Your grade is: " + grade);



    }
}
