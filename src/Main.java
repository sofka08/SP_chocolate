public class Main {
    public static void main(String[] args) {
        int money = 15;
        int price = 1;
        int wrap = 3;

        int chocolates = money / price;
        int wrappers = chocolates;

        while (wrappers >= wrap) {
            int newChoco = wrappers / wrap;
            chocolates += newChoco;
            wrappers = wrappers % wrap + newChoco;
        }
        System.out.println("Максимальное количество шоколадок: " + chocolates);
    }
}