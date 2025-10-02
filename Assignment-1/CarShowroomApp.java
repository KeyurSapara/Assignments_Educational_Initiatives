// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// class SerialNumberGenerator {
//     private static SerialNumberGenerator instance;
//     private int currentSerialNumber = 1000; 

//     private SerialNumberGenerator() {
//         System.out.println("-> [Singleton]: SerialNumberGenerator initialized.");
//     }

//     public static SerialNumberGenerator getInstance() {
//         if (instance == null) {
//             instance = new SerialNumberGenerator();
//         }
//         return instance;
//     }

//     public String getNextSerialNumber() {
//         return "CS-" + currentSerialNumber++;
//     }
// }

// interface Car {
//     String getModelType();
//     double getBasePrice();
//     String getDescription();
//     String getSerialNumber();
//     void assemble();
// }

// class Sedan implements Car {
//     private String serialNumber;
//     private final double basePrice = 25000.00;

//     public Sedan() {
//         this.serialNumber = SerialNumberGenerator.getInstance().getNextSerialNumber();
//     }

//     @Override
//     public String getModelType() { return "Sedan"; }

//     @Override
//     public double getBasePrice() { return basePrice; }

//     @Override
//     public String getDescription() { return "A comfortable 4-door Sedan."; }

//     @Override
//     public String getSerialNumber() { return serialNumber; }

//     @Override
//     public void assemble() {
//         System.out.println("  - Assembling Sedan " + serialNumber + "...");
//     }
// }

// class SUV implements Car {
//     private String serialNumber;
//     private final double basePrice = 38000.00;

//     public SUV() {
//         this.serialNumber = SerialNumberGenerator.getInstance().getNextSerialNumber();
//     }

//     @Override
//     public String getModelType() { return "SUV"; }

//     @Override
//     public double getBasePrice() { return basePrice; }

//     @Override
//     public String getDescription() { return "A rugged 4x4 SUV."; }

//     @Override
//     public String getSerialNumber() { return serialNumber; }

//     @Override
//     public void assemble() {
//         System.out.println("  - Assembling SUV " + serialNumber + "...");
//     }
// }

// class CarFactory {
//     public static Car createCar(String type) {
//         String normalizedType = type.trim().toLowerCase(); 

//         if (normalizedType.equals("sedan") || normalizedType.equals("s")) {
//             return new Sedan();
//         } else if (normalizedType.equals("suv") || normalizedType.equals("u")) {
//             return new SUV();
//         } else {
//             throw new IllegalArgumentException("Unknown car type: " + type + ". Please enter 'Sedan', 'S', 'SUV', or 'U'.");
//         }
//     }
// }

// interface PaymentSystem {
//     void pay(double amount);
// }

// class LegacyPaymentProcessor {
//     public boolean processOldFormat(int totalCents) {
//         System.out.println("-> [Adaptee]: Legacy system processing payment of " + (totalCents / 100.0) + " USD.");
//         if (totalCents > 0) {
//             System.out.println("-> [Adaptee]: Legacy payment successful.");
//             return true;
//         }
//         return false;
//     }
// }

// class PaymentAdapter implements PaymentSystem {
//     private LegacyPaymentProcessor legacyProcessor;

//     public PaymentAdapter(LegacyPaymentProcessor processor) {
//         this.legacyProcessor = processor;
//         System.out.println("-> [Adapter]: PaymentAdapter wrapping LegacyProcessor.");
//     }

//     @Override
//     public void pay(double amount) {
//         int totalCents = (int) (amount * 100);
//         legacyProcessor.processOldFormat(totalCents);
//     }
// }

// abstract class CarFeatureDecorator implements Car {
//     protected Car decoratedCar;

//     public CarFeatureDecorator(Car car) {
//         this.decoratedCar = car;
//     }

//     @Override
//     public String getModelType() { return decoratedCar.getModelType(); }

//     @Override
//     public String getDescription() { return decoratedCar.getDescription(); }

//     @Override
//     public String getSerialNumber() { return decoratedCar.getSerialNumber(); }

//     @Override
//     public void assemble() { decoratedCar.assemble(); }
// }

// class GPSDecorator extends CarFeatureDecorator {
//     private final double featureCost = 1500.00;

//     public GPSDecorator(Car car) {
//         super(car);
//     }

//     @Override
//     public double getBasePrice() {
//         return decoratedCar.getBasePrice() + featureCost;
//     }

//     @Override
//     public String getDescription() {
//         return decoratedCar.getDescription() + " - Added GPS Navigation ($" + featureCost + ")";
//     }
// }

// class SunroofDecorator extends CarFeatureDecorator {
//     private final double featureCost = 2500.00;

//     public SunroofDecorator(Car car) {
//         super(car);
//     }

//     @Override
//     public double getBasePrice() {
//         return decoratedCar.getBasePrice() + featureCost;
//     }

//     @Override
//     public String getDescription() {
//         return decoratedCar.getDescription() + " - Added Panoramic Sunroof ($" + featureCost + ")";
//     }
// }

// interface DiscountStrategy {
//     double applyDiscount(double originalPrice);
//     String getStrategyName();
// }

// class FixedDiscount implements DiscountStrategy {
//     private final double fixedAmount = 500.00;

//     @Override
//     public double applyDiscount(double originalPrice) {
//         return originalPrice - fixedAmount;
//     }

//     @Override
//     public String getStrategyName() { return "Fixed $500 Discount"; }
// }

// class PercentageDiscount implements DiscountStrategy {
//     private final double percentage = 0.10;

//     @Override
//     public double applyDiscount(double originalPrice) {
//         return originalPrice * (1 - percentage);
//     }

//     @Override
//     public String getStrategyName() { return "10% Loyalty Discount"; }
// }

// class SaleContext {
//     private DiscountStrategy strategy;
//     private Car carForSale;

//     public SaleContext(Car car) {
//         this.carForSale = car;
//     }

//     public void setDiscountStrategy(DiscountStrategy strategy) {
//         this.strategy = strategy;
//     }

//     public double getFinalPrice() {
//         double price = carForSale.getBasePrice();
//         if (strategy != null) {
//             double finalPrice = strategy.applyDiscount(price);
//             System.out.printf("  - [Strategy]: Applying %s. New Price: $%.2f%n", strategy.getStrategyName(), finalPrice);
//             return finalPrice;
//         }
//         return price;
//     }
// }

// interface InventoryObservable {
//     void attach(InventoryObserver observer);
//     void detach(InventoryObserver observer);
//     void notifyObservers(String message);
// }

// interface InventoryObserver {
//     void update(String message);
// }

// class CarInventory implements InventoryObservable {
//     private List<Car> cars = new ArrayList<>();
//     private List<InventoryObserver> observers = new ArrayList<>();

//     public void addCar(Car car) {
//         cars.add(car);
//         System.out.println("\n[Inventory]: New " + car.getModelType() + " (" + car.getSerialNumber() + ") arrived!");
//         notifyObservers("New Car Arrived: " + car.getModelType() + " (" + car.getSerialNumber() + ")");
//     }

//     public void displayInventory() {
//         System.out.println("\n--- Current Showroom Inventory ---");
//         if (cars.isEmpty()) {
//             System.out.println("Inventory is empty.");
//             return;
//         }
//         for (Car car : cars) {
//             Car finalCar = car;
//             double finalPrice = finalCar.getBasePrice();

//             String decoratorStatus = (finalCar instanceof CarFeatureDecorator) ? " (Customized)" : " (Standard)";
            
//             System.out.printf(" | %-8s | SN: %-8s | Price: $%,.2f | %s%n",
//                               finalCar.getModelType(), finalCar.getSerialNumber(), finalPrice, decoratorStatus);
//         }
//         System.out.println("----------------------------------");
//     }

//     @Override
//     public void attach(InventoryObserver observer) {
//         observers.add(observer);
//         System.out.println("-> [Observer]: Attached " + observer.getClass().getSimpleName());
//     }

//     @Override
//     public void detach(InventoryObserver observer) {
//         observers.remove(observer);
//         System.out.println("-> [Observer]: Detached " + observer.getClass().getSimpleName());
//     }

//     @Override
//     public void notifyObservers(String message) {
//         for (InventoryObserver observer : observers) {
//             observer.update(message);
//         }
//     }
// }

// class SalesTeam implements InventoryObserver {
//     @Override
//     public void update(String message) {
//         System.out.println("  [Sales Team Alert]: Inventory Update - " + message + ". Time to contact potential buyers!");
//     }
// }

// class MarketingDepartment implements InventoryObserver {
//     @Override
//     public void update(String message) {
//         System.out.println("  [Marketing Dept Alert]: Inventory Update - " + message + ". Preparing new online campaign.");
//     }
// }

// public class CarShowroomApp {

//     private static CarInventory inventory;
//     private static Scanner scanner;

//     public static void main(String[] args) {
//         System.out.println("--- Car Showroom Management System ---");

//         inventory = new CarInventory();
//         scanner = new Scanner(System.in);

//         System.out.println("\n[SETUP: Observer Pattern]");
//         inventory.attach(new SalesTeam());
//         inventory.attach(new MarketingDepartment());

//         System.out.println("\n[SECTION 1: Storing Existing Data (Singleton & Factory)]");
//         Car s1 = CarFactory.createCar("Sedan");
//         s1.assemble();
//         inventory.addCar(s1);

//         Car u1 = CarFactory.createCar("SUV");
//         u1.assemble();
//         inventory.addCar(u1);
        
//         inventory.displayInventory();

//         System.out.println("\n[DEMO: Decorator and Strategy Patterns on a Customized Car]");

//         Car u2 = CarFactory.createCar("SUV");
//         Car customizedCar = new SunroofDecorator(new GPSDecorator(u2));
//         System.out.println("  - Base SUV Price: $" + u2.getBasePrice());
//         System.out.println("  - Customized Car Final Price: $" + customizedCar.getBasePrice());

//         SaleContext sale = new SaleContext(customizedCar);
//         sale.setDiscountStrategy(new PercentageDiscount());
//         double finalPrice = sale.getFinalPrice(); 
        
//         inventory.addCar(customizedCar);

//         String continueInput;
        
//         do {
//             addNewCarFromUserInput();
            
//             simulateSaleAndPayment(finalPrice);
            
//             System.out.println("\nDo you need to enter anything else? (yes/no): ");
//             continueInput = scanner.nextLine().trim().toLowerCase();
            
//         } while (continueInput.equals("yes"));
        
//         System.out.println("\n==============================================");
//         System.out.println("CLOSING APPLICATION - FINAL INVENTORY REPORT");
//         System.out.println("==============================================");
//         inventory.displayInventory(); 

//         scanner.close();
//         System.out.println("\n--- Car Showroom Application Closed ---");
//     }

//     private static void addNewCarFromUserInput() {
//         System.out.println("\n[Action: User Input - Add a New Car to Inventory]");
//         System.out.print("Enter car type to store (Sedan/SUV): ");
//         String type = scanner.nextLine().trim();

//         try {
//             Car newCar = CarFactory.createCar(type);
//             newCar.assemble();

//             inventory.addCar(newCar);
            
//             System.out.println("Success! Added " + newCar.getModelType() + " with SN: " + newCar.getSerialNumber());
//         } catch (IllegalArgumentException e) {
//             System.out.println("Error: " + e.getMessage());
//         }
//     }

//     private static void simulateSaleAndPayment(double amount) {
//         System.out.println("\n[Action: User Input - Simulate Sale Payment using Adapter]");
//         System.out.printf("Total sale amount to process: $%.2f%n", amount);
//         System.out.println("Choose payment method (1: Standard, 2: Legacy Adapter): ");
//         System.out.print("Your choice: ");
//         String choice = scanner.nextLine().trim();

//         PaymentSystem paymentProcessor;

//         if ("2".equals(choice)) {
//             paymentProcessor = new PaymentAdapter(new LegacyPaymentProcessor());
//             System.out.println("Using Legacy System Adapter for payment.");
//         } else {
//             paymentProcessor = (amt) -> System.out.printf("-> [Standard]: Processing payment of $%.2f via modern gateway.%n", amt);
//             System.out.println("Using Standard Payment System for payment.");
//         }

//         paymentProcessor.pay(amount);
//     }
// }

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class SerialNumberGenerator {
    private static SerialNumberGenerator instance;
    private int currentSerialNumber = 1000; 

    private SerialNumberGenerator() {
        System.out.println("-> [Singleton]: SerialNumberGenerator initialized.");
    }

    public static SerialNumberGenerator getInstance() {
        if (instance == null) {
            instance = new SerialNumberGenerator();
        }
        return instance;
    }

    public String getNextSerialNumber() {
        return "CS-" + currentSerialNumber++;
    }
}

interface Car {
    String getModelType();
    double getBasePrice();
    String getDescription();
    String getSerialNumber();
    void assemble();
}

class Sedan implements Car {
    private String serialNumber;
    private final double basePrice = 2500000.00; // INR

    public Sedan() {
        this.serialNumber = SerialNumberGenerator.getInstance().getNextSerialNumber();
    }

    @Override
    public String getModelType() { return "Sedan"; }
    @Override
    public double getBasePrice() { return basePrice; }
    @Override
    public String getDescription() { return "A comfortable 4-door Sedan."; }
    @Override
    public String getSerialNumber() { return serialNumber; }
    @Override
    public void assemble() {
        System.out.println("  - Assembling Sedan " + serialNumber + "...");
    }
}

class SUV implements Car {
    private String serialNumber;
    private final double basePrice = 3800000.00; // INR

    public SUV() {
        this.serialNumber = SerialNumberGenerator.getInstance().getNextSerialNumber();
    }

    @Override
    public String getModelType() { return "SUV"; }
    @Override
    public double getBasePrice() { return basePrice; }
    @Override
    public String getDescription() { return "A rugged 4x4 SUV."; }
    @Override
    public String getSerialNumber() { return serialNumber; }
    @Override
    public void assemble() {
        System.out.println("  - Assembling SUV " + serialNumber + "...");
    }
}

class CarFactory {
    public static Car createCar(String type) {
        String normalizedType = type.trim().toLowerCase(); 
        if (normalizedType.equals("sedan") || normalizedType.equals("s")) {
            return new Sedan();
        } else if (normalizedType.equals("suv") || normalizedType.equals("u")) {
            return new SUV();
        } else {
            return null; // changed: return null instead of throwing exception
        }
    }
}

interface PaymentSystem {
    void pay(double amount);
}

class LegacyPaymentProcessor {
    public boolean processOldFormat(int totalPaise) {
        System.out.println("-> [Adaptee]: Legacy system processing payment of ₹" + (totalPaise / 100.0));
        if (totalPaise > 0) {
            System.out.println("-> [Adaptee]: Legacy payment successful.");
            return true;
        }
        return false;
    }
}

class PaymentAdapter implements PaymentSystem {
    private LegacyPaymentProcessor legacyProcessor;
    public PaymentAdapter(LegacyPaymentProcessor processor) {
        this.legacyProcessor = processor;
        System.out.println("-> [Adapter]: PaymentAdapter wrapping LegacyProcessor.");
    }
    @Override
    public void pay(double amount) {
        int totalPaise = (int) (amount * 100);
        legacyProcessor.processOldFormat(totalPaise);
    }
}

abstract class CarFeatureDecorator implements Car {
    protected Car decoratedCar;
    public CarFeatureDecorator(Car car) {
        this.decoratedCar = car;
    }
    @Override
    public String getModelType() { return decoratedCar.getModelType(); }
    @Override
    public String getDescription() { return decoratedCar.getDescription(); }
    @Override
    public String getSerialNumber() { return decoratedCar.getSerialNumber(); }
    @Override
    public void assemble() { decoratedCar.assemble(); }
}

class GPSDecorator extends CarFeatureDecorator {
    private final double featureCost = 150000.00; // INR
    public GPSDecorator(Car car) { super(car); }
    @Override
    public double getBasePrice() { return decoratedCar.getBasePrice() + featureCost; }
    @Override
    public String getDescription() {
        return decoratedCar.getDescription() + " - Added GPS Navigation (₹" + featureCost + ")";
    }
}

class SunroofDecorator extends CarFeatureDecorator {
    private final double featureCost = 250000.00; // INR
    public SunroofDecorator(Car car) { super(car); }
    @Override
    public double getBasePrice() { return decoratedCar.getBasePrice() + featureCost; }
    @Override
    public String getDescription() {
        return decoratedCar.getDescription() + " - Added Panoramic Sunroof (₹" + featureCost + ")";
    }
}

interface DiscountStrategy {
    double applyDiscount(double originalPrice);
    String getStrategyName();
}

class FixedDiscount implements DiscountStrategy {
    private final double fixedAmount = 50000.00; // INR
    @Override
    public double applyDiscount(double originalPrice) { return originalPrice - fixedAmount; }
    @Override
    public String getStrategyName() { return "Fixed ₹50,000 Discount"; }
}

class PercentageDiscount implements DiscountStrategy {
    private final double percentage = 0.10;
    @Override
    public double applyDiscount(double originalPrice) { return originalPrice * (1 - percentage); }
    @Override
    public String getStrategyName() { return "10% Loyalty Discount"; }
}

class SaleContext {
    private DiscountStrategy strategy;
    private Car carForSale;
    public SaleContext(Car car) { this.carForSale = car; }
    public void setDiscountStrategy(DiscountStrategy strategy) { this.strategy = strategy; }
    public double getFinalPrice() {
        double price = carForSale.getBasePrice();
        if (strategy != null) {
            double finalPrice = strategy.applyDiscount(price);
            System.out.printf("  - [Strategy]: Applying %s. New Price: ₹%.2f%n", strategy.getStrategyName(), finalPrice);
            return finalPrice;
        }
        return price;
    }
}

interface InventoryObservable {
    void attach(InventoryObserver observer);
    void detach(InventoryObserver observer);
    void notifyObservers(String message);
}

interface InventoryObserver {
    void update(String message);
}

class CarInventory implements InventoryObservable {
    private List<Car> cars = new ArrayList<>();
    private List<InventoryObserver> observers = new ArrayList<>();
    public void addCar(Car car) {
        cars.add(car);
        System.out.println("\n[Inventory]: New " + car.getModelType() + " (" + car.getSerialNumber() + ") arrived!");
        notifyObservers("New Car Arrived: " + car.getModelType() + " (" + car.getSerialNumber() + ")");
    }
    public void displayInventory() {
        System.out.println("\n--- Current Showroom Inventory ---");
        if (cars.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Car car : cars) {
            Car finalCar = car;
            double finalPrice = finalCar.getBasePrice();
            String decoratorStatus = (finalCar instanceof CarFeatureDecorator) ? " (Customized)" : " (Standard)";
            System.out.printf(" | %-8s | SN: %-8s | Price: ₹%,.2f | %s%n",
                              finalCar.getModelType(), finalCar.getSerialNumber(), finalPrice, decoratorStatus);
        }
        System.out.println("----------------------------------");
    }
    @Override
    public void attach(InventoryObserver observer) { observers.add(observer); }
    @Override
    public void detach(InventoryObserver observer) { observers.remove(observer); }
    @Override
    public void notifyObservers(String message) { for (InventoryObserver o : observers) { o.update(message); } }
}

class SalesTeam implements InventoryObserver {
    @Override
    public void update(String message) {
        System.out.println("  [Sales Team Alert]: Inventory Update - " + message);
    }
}
class MarketingDepartment implements InventoryObserver {
    @Override
    public void update(String message) {
        System.out.println("  [Marketing Dept Alert]: Inventory Update - " + message);
    }
}

public class CarShowroomApp {
    private static CarInventory inventory;
    private static Scanner scanner;
    public static void main(String[] args) {
        System.out.println("--- Car Showroom Management System ---");
        inventory = new CarInventory();
        scanner = new Scanner(System.in);
        inventory.attach(new SalesTeam());
        inventory.attach(new MarketingDepartment());

        Car s1 = CarFactory.createCar("Sedan");
        s1.assemble();
        inventory.addCar(s1);

        Car u1 = CarFactory.createCar("SUV");
        u1.assemble();
        inventory.addCar(u1);

        Car u2 = CarFactory.createCar("SUV");
        Car customizedCar = new SunroofDecorator(new GPSDecorator(u2));
        System.out.println("  - Base SUV Price: ₹" + u2.getBasePrice());
        System.out.println("  - Customized Car Final Price: ₹" + customizedCar.getBasePrice());

        SaleContext sale = new SaleContext(customizedCar);
        sale.setDiscountStrategy(new PercentageDiscount());
        double finalPrice = sale.getFinalPrice();
        inventory.addCar(customizedCar);

        String continueInput;
        do {
            addNewCarFromUserInput();
            simulateSaleAndPayment(finalPrice);
            System.out.println("\nDo you need to enter anything else? (yes/no): ");
            continueInput = scanner.nextLine().trim().toLowerCase();
        } while (continueInput.equals("yes"));

        System.out.println("\n==============================================");
        System.out.println("CLOSING APPLICATION - FINAL INVENTORY REPORT");
        System.out.println("==============================================");
        inventory.displayInventory(); 
        scanner.close();
        System.out.println("\n--- Car Showroom Application Closed ---");
    }

    private static void addNewCarFromUserInput() {
        System.out.println("\n[Action: User Input - Add a New Car to Inventory]");
        System.out.print("Enter car type to store (Sedan/SUV): ");
        String type = scanner.nextLine().trim();
        Car newCar = CarFactory.createCar(type);
        if (newCar == null) {
            System.out.println("Error: Unknown car type: " + type + ". Please enter 'Sedan', 'S', 'SUV', or 'U'.");
            return; // bug fixed: stop here
        }
        newCar.assemble();
        inventory.addCar(newCar);
        System.out.println("Success! Added " + newCar.getModelType() + " with SN: " + newCar.getSerialNumber());
    }

    private static void simulateSaleAndPayment(double amount) {
        System.out.println("\n[Action: User Input - Simulate Sale Payment using Adapter]");
        System.out.printf("Total sale amount to process: ₹%.2f%n", amount);
        System.out.println("Choose payment method (1: Standard, 2: Legacy Adapter): ");
        System.out.print("Your choice: ");
        String choice = scanner.nextLine().trim();
        PaymentSystem paymentProcessor;
        if ("2".equals(choice)) {
            paymentProcessor = new PaymentAdapter(new LegacyPaymentProcessor());
            System.out.println("Using Legacy System Adapter for payment.");
        } else {
            paymentProcessor = (amt) -> System.out.printf("-> [Standard]: Processing payment of ₹%.2f via modern gateway.%n", amt);
            System.out.println("Using Standard Payment System for payment.");
        }
        paymentProcessor.pay(amount);
    }
}