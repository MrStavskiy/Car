import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import static jdk.internal.org.jline.utils.AttributedStringBuilder.append;

public class Car {
    private String number;
    private String model;
    private String color;
    private long mileage;
    private long cost;

    public Car(String number, String model, String color, long mileage, long cost) {

        this.number = number;
        this.model = model;
        this.color = color;
        this.mileage = mileage;
        this.cost = cost;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color =color;
    }
    public long getMileage() {
        return mileage;
    }
    public void setMileage(long mileage) {
        this.mileage = mileage;
    }

    @Override
    public String toString() {
        return number + " " + model + " " + color + " " + mileage + " " + cost;
    }
}

package repository;

import model.Car;

import java.util.List;
public interface CarsRepository {
    List<Car> getAllCars();

    void writeResultToFile(String string, String outputPath);
}

packege repository;

import model.Car;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CarsRepositoryImpl implements CarsRepository {
    private final String filePath;

    public CarRepositoriImpl(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Car> getAllCars() {
        List<Car> cars = new ArrayList<>();
        try {
            List<String> lines = Fales.readAlllines(Path.of(filePath));
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                String number = parts[0];
                String model = parts[1];
                String color = parts[2];
                long mileage = long.parselong(parts[3]);
                long cost = long.parselong(parts[4]);
                cars.add(new Car(number, model, color,mileage, cost));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cars;
    }
}

//запись в файл...??
public void writeResultsToFile(String result, String outputPath) {
    try {
        Files.white(Path.of(outputPath),results.getBytes));
    } catch (IOException e) {
        e.printStackTrace();
    }
}

import model.Car;
import repository.CarsRepository;
import repository.CarsRepositoryImpl;

import java.util.List;
import java.util.Scanner;
import java.unit.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        String filePath = "data/cars.txt";//файл с вводными данными
        String outputPath = "output.txt";//файл с выходными
        CarsRepository repo = new CarsRepositoryImpl(filePath);
        List<Car> cars = repo.getAllCars();

        StringBuilder result = new StringBuilder();

        //добавляется заголовок
        result.append("Автомобили в базе:\n");
               .append("Number Model Color Mileage Cost:\n);
        cars.forEach(car -> result.append(car).append("\n"));

        //значения
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ввести цвет для поиска: ");
        String colorToFind = scanner.nextLine();
        System.out.println("Ввести пробег для поиска: ");
        long mileageToFind = scanner.nextLong();
        scanner.nextLine(); //очистка
        System.out.println("Ввести нижнюю границу поиска: ");
        long minCost = scanner.nextLong();
        System.out.println("Ввести верхнюю границу стоимости: ");
        long maxCost = scanner.nextLong();
        scanner.nextLine(); // очистка
        System.out.println("Введите модель для поиска средней стоимости: ");
        String modelToFind = scanner.nextLine();
        System.out.println("Введите модель для проверки средней стоимости: ");
        String anotherModel = scanner.nextLine();

        //1. номера авто по цвету и пробегу
        List<String> numberByColorOrMileage = cars.stream()
                .filter(car -> car.getColor().equalsIgnoreCase(colorToFind) || car.getMileage() == mileageToFind)
                .map(Car :: getNumber)
                .collect(Collectors.toList());
        result.append("\nНомера авто по цвету или пробегу: ").append(String.join(" ", numberByColorOrMileage)).append("\n");

                //2. количество уникальных моделей в ценовом диапазоне
        long uniqueModelsCount = cars.stream()
                .filter(car -> car.getCost() >= minCost && car.getCost() <= maxCost)
                .map(Car::getColor)
                .distinct()
                .count();
         result.append("Уникальные автомобили: ").append(uniqueModelsCount).append(" шт.\");

                //3. Цвет авто с мин. стоимостью

                String colorMinCost = cars.stream()
                        .min((c1, c2) -> long.compare(c1.getCost(), c2.getCost()))
                        .map(Car::getColor)
                        .orElse("не найдено");
        result.append("цвет авто с мин стоимостью: ").append(colorMinCost).append("\n"));

        //4. средняя стоимость модели
        double avgCostModel = cars.stream()
                .filter(car -> car.getModel().equalsIgnoreCase(modelToFind))
                .mapToLong(Car::getCost)
                .average()
                .orElse(0);
        result.append(String.format("средняя стоимость модели %s: %.2f%n", modelToFind, avgCostModel));

        //средняя стоимость другой модели
        double avgCostAnotherModel = cars.stream()
                .filter(car -> car.getModel().equalsIgnoreCase(anotherModel))
                .mapToLong(Car::getCost)
                .average()
                .orElse(0);
        result.append(String.format("Средняя стоимость модели %s: %.2f%n", anotherModel, avgCostAnotherModel));

        //охранение в файл
        repo.writeResultToFile(result.toString(), outputPath);

        System.out.println("Результаты записаны в файл: " + outputPath);
    }
}

void main() {
}

void main() {
}



