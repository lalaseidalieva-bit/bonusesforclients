//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int account = 780;
        int topUpAmount = 1_000;

        int bonus;

        if (topUpAmount >= 1000) {
            bonus = topUpAmount / 100;
        } else {
            bonus = 0;
        }

        int finalAmount = account + topUpAmount + bonus;
        System.out.println("Итоговая сумма на счету: " + finalAmount);
        System.out.println("Начислено бонусов: " + bonus);
    }
}