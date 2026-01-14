import java.util.Scanner;

class Calculator {
    int num1, num2;
    Scanner sc = new Scanner(System.in);

    void input() {
        System.out.println("Enter first number:");
        num1 = sc.nextInt();
        System.out.println("Enter second number:");
        num2 = sc.nextInt();
    }

    int operation() {
        return 0;   // will be overridden
    }
}
class Add extends Calculator {
    @Override
    int operation() {
        int res = num1 + num2;
        System.out.println("Addition = " + res);
        return res;
    }
}
class Sub extends Calculator {
    @Override
    int operation() {
        int res = num1 - num2;
        System.out.println("Subtraction = " + res);
        return res;
    }
}
class Mul extends Calculator {
    @Override
    int operation() {
        int res = num1 * num2;
        System.out.println("Multiplication = " + res);
        return res;
    }
}
class Div extends Calculator {
    @Override
    int operation() {
        if(num2 == 0){
            System.out.println("Cannot divide by zero");
            return 0;
        }
        int res = num1 / num2;
        System.out.println("Division = " + res);
        return res;
        }



    }
    public class MainCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 Add\n2 Sub\n3 Mul\n4 Div");
        int ch = sc.nextInt();

        Calculator c;

        switch(ch) {
            case 1: c = new Add(); break;
            case 2: c = new Sub(); break;
            case 3: c = new Mul(); break;
            case 4: c = new Div(); break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        c.input();
        c.operation();    // Runtime Polymorphism happens here 🔥
    }
}

 

