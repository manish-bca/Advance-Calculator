package Projects;
import java.util.*;

class InputHelper {

    static int readInt(Scanner sc) {
        while(true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch(Exception e) {
                System.out.print("Invalid input! Enter number: ");
            }
        }
    }

    static double readDouble(Scanner sc) {
        while(true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch(Exception e) {
                System.out.print("Invalid input! Enter number: ");
            }
        }
    }
}

class BasicCalculator {

    double add(double a,double b){ return a+b; }
    double sub(double a,double b){ return a-b; }
    double mul(double a,double b){ return a*b; }

    double div(double a,double b){
        if(b==0){
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return a/b;
    }
}

class FinanceCalculator {

    double salary(double perDay,double days){
        return perDay*days;
    }

    void profitLoss(double cp,double sp){

        if(sp>cp){
            double profit=sp-cp;
            System.out.println("Profit = "+profit);
            System.out.println("Profit % = "+(profit*100/cp));
        }
        else if(cp>sp){
            double loss=cp-sp;
            System.out.println("Loss = "+loss);
            System.out.println("Loss % = "+(loss*100/cp));
        }
        else{
            System.out.println("No Profit No Loss");
        }
    }

    void discount(double mp,double sp){

        double disc=mp-sp;
        System.out.println("Discount = "+disc);
        System.out.println("Discount % = "+(disc*100/mp));
    }

    double simpleInterest(double p,double r,double t){
        return (p*r*t)/100;
    }

    double compoundInterest(double p,double r,double t){
        return p*Math.pow((1+r/100),t)-p;
    }

    double emi(double loan,double rate,int months){

        double monthlyRate=rate/(12*100);

        return (loan*monthlyRate*Math.pow(1+monthlyRate,months))/
                (Math.pow(1+monthlyRate,months)-1);
    }
}

class ExpressionCalculator {

    public double evaluate(String exp){

        Stack<Double> numbers=new Stack<>();
        Stack<Character> ops=new Stack<>();

        exp=exp.replaceAll(" ","");

        for(int i=0;i<exp.length();i++){

            char c=exp.charAt(i);

            if(Character.isDigit(c)||c=='.'){

                StringBuilder num=new StringBuilder();

                while(i<exp.length() &&
                        (Character.isDigit(exp.charAt(i))||exp.charAt(i)=='.')){
                    num.append(exp.charAt(i));
                    i++;
                }

                numbers.push(Double.parseDouble(num.toString()));
                i--;
            }

            else if(c=='('){
                ops.push(c);
            }

            else if(c==')'){

                while(!ops.isEmpty() && ops.peek()!='('){

                    numbers.push(apply(
                            ops.pop(),
                            numbers.pop(),
                            numbers.pop()));
                }

                ops.pop();
            }

            else if(isOperator(c)){

                while(!ops.isEmpty() &&
                        precedence(ops.peek())>=precedence(c)){

                    numbers.push(apply(
                            ops.pop(),
                            numbers.pop(),
                            numbers.pop()));
                }

                ops.push(c);
            }
        }

        while(!ops.isEmpty()){

            numbers.push(apply(
                    ops.pop(),
                    numbers.pop(),
                    numbers.pop()));
        }

        return numbers.pop();
    }

    boolean isOperator(char c){
        return c=='+'||c=='-'||c=='*'||c=='/';
    }

    int precedence(char op){
        if(op=='+'||op=='-') return 1;
        if(op=='*'||op=='/') return 2;
        return 0;
    }

    double apply(char op,double b,double a){

        switch(op){
            case '+': return a+b;
            case '-': return a-b;
            case '*': return a*b;
            case '/':
                if(b==0){
                    System.out.println("Cannot divide by zero");
                    return 0;
                }
                return a/b;
        }

        return 0;
    }
}

public class Calculator {

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        BasicCalculator bc=new BasicCalculator();
        FinanceCalculator fc=new FinanceCalculator();
        ExpressionCalculator ec=new ExpressionCalculator();

        List<String> history=new ArrayList<>();

        while(true){

            System.out.println("\n===== SMART CALCULATOR =====");
            System.out.println("1 Basic Calculator");
            System.out.println("2 Expression Calculator");
            System.out.println("3 Finance Calculator");
            System.out.println("4 History");
            System.out.println("5 Exit");

            int choice=InputHelper.readInt(sc);

            switch(choice){

                case 1:

                    System.out.println("1 Add");
                    System.out.println("2 Subtract");
                    System.out.println("3 Multiply");
                    System.out.println("4 Divide");

                    int op=InputHelper.readInt(sc);

                    System.out.print("Enter first number: ");
                    double a=InputHelper.readDouble(sc);

                    System.out.print("Enter second number: ");
                    double b=InputHelper.readDouble(sc);

                    double result=0;

                    if(op==1) result=bc.add(a,b);
                    else if(op==2) result=bc.sub(a,b);
                    else if(op==3) result=bc.mul(a,b);
                    else if(op==4) result=bc.div(a,b);

                    System.out.println("Result = "+result);

                    history.add(a+" "+op+" "+b+" = "+result);

                    break;

                case 2:

                    System.out.print("Enter expression: ");
                    String exp=sc.nextLine();

                    try{
                        double r=ec.evaluate(exp);
                        System.out.println("Result = "+r);
                        history.add(exp+" = "+r);
                    }
                    catch(Exception e){
                        System.out.println("Invalid expression");
                    }

                    break;

                case 3:

                    System.out.println("1 Salary");
                    System.out.println("2 Profit Loss");
                    System.out.println("3 Discount");
                    System.out.println("4 Simple Interest");
                    System.out.println("5 Compound Interest");
                    System.out.println("6 EMI");

                    int f=InputHelper.readInt(sc);

                    if(f==1){

                        System.out.print("Salary per day: ");
                        double s=InputHelper.readDouble(sc);

                        System.out.print("Working days: ");
                        double d=InputHelper.readDouble(sc);

                        System.out.println("Monthly Salary = "+fc.salary(s,d));
                    }

                    else if(f==2){

                        System.out.print("Cost price: ");
                        double cp=InputHelper.readDouble(sc);

                        System.out.print("Selling price: ");
                        double sp=InputHelper.readDouble(sc);

                        fc.profitLoss(cp,sp);
                    }

                    else if(f==3){

                        System.out.print("Market price: ");
                        double mp=InputHelper.readDouble(sc);

                        System.out.print("Selling price: ");
                        double sp=InputHelper.readDouble(sc);

                        fc.discount(mp,sp);
                    }

                    else if(f==4){

                        System.out.print("Principal: ");
                        double p=InputHelper.readDouble(sc);

                        System.out.print("Rate: ");
                        double r=InputHelper.readDouble(sc);

                        System.out.print("Time: ");
                        double t=InputHelper.readDouble(sc);

                        System.out.println("SI = "+fc.simpleInterest(p,r,t));
                    }

                    else if(f==5){

                        System.out.print("Principal: ");
                        double p=InputHelper.readDouble(sc);

                        System.out.print("Rate: ");
                        double r=InputHelper.readDouble(sc);

                        System.out.print("Time: ");
                        double t=InputHelper.readDouble(sc);

                        System.out.println("CI = "+fc.compoundInterest(p,r,t));
                    }

                    else if(f==6){

                        System.out.print("Loan amount: ");
                        double loan=InputHelper.readDouble(sc);

                        System.out.print("Interest rate: ");
                        double rate=InputHelper.readDouble(sc);

                        System.out.print("Months: ");
                        int m=InputHelper.readInt(sc);

                        System.out.println("Monthly EMI = "+fc.emi(loan,rate,m));
                    }

                    break;

                case 4:

                    System.out.println("\n--- History ---");

                    for(String h:history)
                        System.out.println(h);

                    break;

                case 5:

                    System.out.println("Calculator Closed");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}