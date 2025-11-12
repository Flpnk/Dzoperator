public class Main {
    public static void main(String[] args) {

        int balance = 100;
        int amount = 5500;
        int bonus = 0;

        if (amount > 1000) {
            bonus = amount / 100;
        }
        int finishbalance = balance + amount + bonus;

        System.out.println(bonus);
        System.out.println(finishbalance);
    }
}