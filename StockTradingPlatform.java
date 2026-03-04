import java.util.Scanner;

public class StockTradingPlatform {

    // Initial stock price and user balance
    static double stockPrice = 100.0;
    static int stocksOwned = 0;
    static double balance = 10000.0;

    public static void viewStockPrice() {
        System.out.println("Current Stock Price: $" + stockPrice);
    }

    public static void buyStock(Scanner sc) {

        System.out.print("Enter number of stocks to buy: ");
        int quantity = sc.nextInt();

        double cost = quantity * stockPrice;

        if (cost <= balance) {
            stocksOwned += quantity;
            balance -= cost;
            System.out.println("Stocks purchased successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void sellStock(Scanner sc) {

        System.out.print("Enter number of stocks to sell: ");
        int quantity = sc.nextInt();

        if (quantity <= stocksOwned) {
            stocksOwned -= quantity;
            balance += quantity * stockPrice;
            System.out.println("Stocks sold successfully.");
        } else {
            System.out.println("You do not own that many stocks.");
        }
    }

    public static void viewPortfolio() {

        System.out.println("\n------ Portfolio ------");
        System.out.println("Stocks Owned: " + stocksOwned);
        System.out.println("Balance: $" + balance);
        System.out.println("Total Stock Value: $" + (stocksOwned * stockPrice));
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n=== Stock Trading Platform ===");
            System.out.println("1 View Stock Price");
            System.out.println("2 Buy Stock");
            System.out.println("3 Sell Stock");
            System.out.println("4 View Portfolio");
            System.out.println("5 Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewStockPrice();
                    break;

                case 2:
                    buyStock(sc);
                    break;

                case 3:
                    sellStock(sc);
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    System.out.println("Exiting Trading Platform...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}