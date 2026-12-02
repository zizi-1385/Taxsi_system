import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Location {
    private double x;
    private double y;

    public Location(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Location other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

class Driver {
    private String firstName;
    private String lastName;
    private String carName;
    private String plateNumber;
    private Location location;

    public Driver(String firstName, String lastName, String carName, String plateNumber, Location location) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.carName = carName;
        this.plateNumber = plateNumber;
        this.location = location;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getCarName() { return carName; }
    public String getPlateNumber() { return plateNumber; }
    public Location getLocation() { return location; }

    @Override
    public String toString() {
        return firstName + " " + lastName + " | ماشین: " + carName + " | پلاک: " + plateNumber +
               " | موقعیت: " + location;
    }
}

class Passenger {
    private String firstName;
    private String lastName;
    private Location origin;
    private Location destination;

    public Passenger(String firstName, String lastName, Location origin, Location destination) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.origin = origin;
        this.destination = destination;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Location getOrigin() {
        return origin;
    }

    public Location getDestination() {
        return destination;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}

class TaxiSystem {
    private List<Driver> drivers;

    public TaxiSystem() {
        drivers = new ArrayList<>();
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
        System.out.println("راننده با موفقیت اضافه شد.");
    }

    public void requestRide(Passenger passenger) {
        if (drivers.isEmpty()) {
            System.out.println("هیچ راننده‌ای در دسترس نیست. لطفاً ابتدا راننده اضافه کنید.");
            return;
        }

        Location origin = passenger.getOrigin();
        Location destination = passenger.getDestination();
        
        System.out.println("مسافر: " + passenger.getFirstName() + " " + passenger.getLastName());

        double distance = origin.distanceTo(destination);
        double price = calculatePrice(distance);
        System.out.printf("هزینه سفر: %.2f تومان (فاصله: %.2f واحد)%n", price, distance);

        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;
        for (Driver d : drivers) {
            double dist = d.getLocation().distanceTo(origin);
            if (dist < minDistance) {
                minDistance = dist;
                nearestDriver = d;
            }
        }

        System.out.println("نزدیک‌ترین راننده به مبدأ شما:");
        System.out.println("نام: " + nearestDriver.getFirstName() + " " + nearestDriver.getLastName());
        System.out.println("ماشین: " + nearestDriver.getCarName());
        System.out.println("شماره پلاک: " + nearestDriver.getPlateNumber());
        System.out.println("درخواست شما توسط راننده پذیرفته شد.");
    }

    private double calculatePrice(double distance) {
        double baseFare = 5000;
        double ratePerUnit = 1000;
        return baseFare + distance * ratePerUnit;
    }
}

public class Main {
  // لیست مکان‌های پیش‌فرض
  hMap<>();

    static {
        places.put("میدان آزادی", new Location(0, 0));
        places.put("فرودگاه", new Location(20, 15));
        places.put("ایستگاه راه‌آهن", new Location(5, 25));
        places.put("پارک ملت", new Location(12, 8));
        places.put("برج میلاد", new Location(8, 20));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaxiSystem system = new TaxiSystem();

        while (true) {
            System.out.println("\n=== سیستم تاکسی اینترنتی ===");
            System.out.println("1. افزودن راننده جدید");
            System.out.println("2. درخواست سفر");
            System.out.println("3. خروج");
            System.out.print("انتخاب کنید: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addDriver(scanner, system);
                    break;
                case 2:
                    requestRide(scanner, system);
                    break;
                case 3:
                    System.out.println("خروج از برنامه...");
                    scanner.close();
                    return;
                default:
                    System.out.println("ورودی نامعتبر. لطفاً دوباره تلاش کنید.");
            }
        }
    }

    private static void addDriver(Scanner scanner, TaxiSystem system) {
        System.out.print("نام: ");
        String firstName = scanner.nextLine();
        System.out.print("نام خانوادگی: ");
        String lastName = scanner.nextLine();
        System.out.print("نام ماشین: ");
        String carName = scanner.nextLine();

        // دریافت و اعتبارسنجی شماره پلاک
        String plate;
        while (true) {
            System.out.print("شماره پلاک (دقیقاً ۸ کاراکتر، سومین کاراکتر باید حرف باشد): ");
            plate = scanner.nextLine().trim();

            // بررسی طول
            if (plate.length() != 8) {
                System.out.println("خطا: شماره پلاک باید دقیقاً ۸ کاراکتر باشد.");
                continue;
            }

            // بررسی سومین کاراکتر (ایندکس ۲ از چپ)
            char thirdChar = plate.charAt(2);
            if (!Character.isLetter(thirdChar)) {
                System.out.println("خطا: سومین کاراکتر از سمت چپ باید حرف باشد.");
                continue;
            }

            // اگر همه چیز درست بود، از حلقه خارج می‌شویم
            break;
        }

        System.out.print("موقعیت مکانی (مختصات x و y با فاصله): ");
        double x = scanner.nextDouble();
        double y = scanner.nextDouble();
        scanner.nextLine();

        Location loc = new Location(x, y);
        Driver driver = new Driver(firstName, lastName, carName, plate, loc);
        system.addDriver(driver);
    }

    private static void requestRide(Scanner scanner, TaxiSystem system) {
        System.out.print("نام مسافر: ");
        String firstName = scanner.nextLine();
        System.out.print("نام خانوادگی مسافر: ");
        String lastName = scanner.nextLine();

        // --- دریافت مبدأ ---
        System.out.println("\nمکان‌های موجود:");
        for (String name : places.keySet()) {
            System.out.println("- " + name);
        }
        System.out.print("نام مبدأ را وارد کنید (یا 'دستی' برای وارد کردن مختصات): ");
        String originName = scanner.nextLine();
        Location origin;
        if (originName.equalsIgnoreCase("دستی")) {
            System.out.print("مختصات مبدأ (x y): ");
            double ox = scanner.nextDouble();
            double oy = scanner.nextDouble();
            scanner.nextLine();
            origin = new Location(ox, oy);
        } else {
            origin = places.get(originName);
            if (origin == null) {
                System.out.println("مکان مورد نظر یافت نشد. لطفاً مختصات را وارد کنید:");
                System.out.print("مختصات مبدأ (x y): ");
                double ox = scanner.nextDouble();
                double oy = scanner.nextDouble();
                scanner.nextLine();
                origin = new Location(ox, oy);
            } else {
             System.out.println("مبدأ " + originName + " با مختصات " + origin + " انتخاب شد.");
            }
        }

        // --- دریافت مقصد ---
        System.out.print("نام مقصد را وارد کنید (یا 'دستی' برای وارد کردن مختصات): ");
        String destName = scanner.nextLine();
        Location destination;
        boolean isDestinationFromList = false;
        if (destName.equalsIgnoreCase("دستی")) {
            System.out.print("مختصات مقصد (x y): ");
            double dx = scanner.nextDouble();
            double dy = scanner.nextDouble();
            scanner.nextLine();
            destination = new Location(dx, dy);
        } else {
            destination = places.get(destName);
            if (destination == null) {
                System.out.println("مکان مورد نظر یافت نشد. لطفاً مختصات را وارد کنید:");
                System.out.print("مختصات مقصد (x y): ");
                double dx = scanner.nextDouble();
                double dy = scanner.nextDouble();
                scanner.nextLine();
                destination = new Location(dx, dy);
            } else {
                System.out.println("مقصد " + destName + " با مختصات " + destination + " انتخاب شد.");
                isDestinationFromList = true;
            }
        }

        // --- سوال برای ذخیره کردن مقصد (فقط در صورتی که مقصد از لیست انتخاب نشده باشد) ---
        if (!isDestinationFromList) {
            System.out.print("\nآیا می‌خواهید این مقصد را با یک نام دلخواه ذخیره کنید؟ (y/n): ");
            String answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("y")) {
                System.out.print("یک نام برای این مکان وارد کنید: ");
                String newName = scanner.nextLine();
                if (places.containsKey(newName)) {
                    System.out.println("این نام قبلاً در لیست وجود دارد. آیا می‌خواهید جایگزین شود؟ (y/n): ");
                    String replace = scanner.nextLine();
                    if (replace.equalsIgnoreCase("y")) {
                        places.put(newName, destination);
                        System.out.println("مکان با موفقیت به‌روزرسانی شد.");
                    } else {
                        System.out.println("ذخیره‌سازی لغو شد.");
                    }
                } else {
                    places.put(newName, destination);
                    System.out.println("مکان جدید با نام '" + newName + "' ذخیره شد.");
                }
            }
        } else {
            System.out.println("این مقصد قبلاً در لیست مکان‌ها وجود دارد، بنابراین نیازی به ذخیره‌سازی مجدد نیست.");
        }

        // ایجاد مسافر و درخواست سفر
        Passenger passenger = new Passenger(firstName, lastName, origin, destination);
        system.requestRide(passenger);
    }
} 
