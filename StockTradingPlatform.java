import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Portfolio {
    HashMap<String, Integer> holdings = new HashMap<>();

    void buy(String stock, int quantity) {
        holdings.put(stock, holdings.getOrDefault(stock, 0) + quantity);
    }

    void sell(String stock, int quantity) {
        holdings.put(stock, holdings.getOrDefault(stock, 0) - quantity);
    }

    void displayPortfolio() {
        System.out.println("--- Portfolio ---");
        for (String stock : holdings.keySet()) {
            System.out.println(stock + ": " + holdings.get(stock) + " shares");
        }
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Portfolio portfolio = new Portfolio();
        HashMap<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("Apple", 175.0));
        market.put("GOOGL", new Stock("Google", 2800.0));

        while (true) {
            System.out.print("Enter command (buy/sell/show/exit): ");
            String command = scanner.next();

            if (command.equalsIgnoreCase("exit")) break;

            if (command.equalsIgnoreCase("buy") || command.equalsIgnoreCase("sell")) {
                System.out.print("Enter stock symbol: ");
                String symbol = scanner.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = scanner.nextInt();
                if (market.containsKey(symbol)) {
                    if (command.equalsIgnoreCase("buy")) {
                        portfolio.buy(symbol, qty);
                    } else {
                        portfolio.sell(symbol, qty);
                    }
                } else {
                    System.out.println("Stock not found.");
                }
            } else if (command.equalsIgnoreCase("show")) {
                portfolio.displayPortfolio();
            }
        }
    }
}