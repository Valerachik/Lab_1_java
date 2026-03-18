package WebPrograming2Course;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class DataManager {
    private static final String FileNameCustomer = "customers.json";
    private static final String FileNameMenu = "menu.json";
    private static final String FileNamePizzeria = "pizzeria.json";
    private static final String FileNameStorage = "storage.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void exportCustomers(ArrayList<Customer> customers) {
        customers.sort(Comparator.comparing(Customer::getSurname));
        try (FileWriter writer = new FileWriter(FileNameCustomer)) {
            gson.toJson(customers, writer);
            System.out.println("Data was successfully saved in " + FileNameCustomer);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
    public static void exportPizzeria(Pizzeria Pizzeria) {
        try (FileWriter writer = new FileWriter(FileNamePizzeria)) {
            gson.toJson(Pizzeria, writer);
            System.out.println("Data was successfully saved in " + FileNamePizzeria);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
    public static void exportMenu() {
        ArrayList<Pizza> Menu = new ArrayList<>(Pizza.Menu.values());
        Menu.sort(Comparator.comparing(Pizza::getName));
        try (FileWriter writer = new FileWriter(FileNameMenu)) {
            gson.toJson(Menu, writer);
            System.out.println("Data was successfully saved in " + FileNameMenu);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
    public static void exportStorage() {
        ArrayList<String> Storage = new ArrayList<>(Pizza.Ingredients.values());
        Storage.sort(Comparator.comparing(String::valueOf));
        try (FileWriter writer = new FileWriter(FileNameStorage)) {
            gson.toJson(Storage, writer);
            System.out.println("Data was successfully saved in " + FileNameStorage);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }

    public static ArrayList<Customer> importCustomers() {
        File file = new File(FileNameCustomer);
        if (!file.exists()) return new ArrayList<>();
        try (FileReader reader = new FileReader(FileNameCustomer)) {
            return gson.fromJson(reader, new TypeToken<ArrayList<Customer>>(){}.getType());
        } catch (IOException e) {
            System.out.println("Import error: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    public static void importMenu() {
        File file = new File(FileNameMenu);
        if (!file.exists()){
            return;
        }
        try (FileReader reader = new FileReader(FileNameMenu)) {
            ArrayList<Pizza> importedMenu = gson.fromJson(reader, new TypeToken<ArrayList<Pizza>>(){}.getType());
            Pizza.Menu.clear();
            for (int i = 0; i < importedMenu.size(); i++) {
                Pizza.Menu.put(i + 1, importedMenu.get(i));
            }
            Main.pizzaIndex = Pizza.Menu.size() + 1;
            System.out.println("Data was successfully saved in " + FileNameMenu);
        } catch (IOException e) {
            System.out.println("Import error: " + e.getMessage());
        }
    }
    public static Pizzeria importPizzeria(Pizzeria defaultPizzeria) {
        File file = new File(FileNamePizzeria);
        if (!file.exists()) {
            return defaultPizzeria;
        }
        try (FileReader reader = new FileReader(FileNamePizzeria)) {
            return gson.fromJson(reader, Pizzeria.class);
        } catch (IOException e) {
            System.out.println("Import error: " + e.getMessage());
            return defaultPizzeria;
        }
    }
    public static void importStorage() {
        File file = new File(FileNameStorage);
        if (!file.exists()){
            return;
        }
        try (FileReader reader = new FileReader(FileNameStorage)) {
            ArrayList<String> importedStorage = gson.fromJson(reader, new TypeToken<ArrayList<String>>(){}.getType());
            Pizza.Ingredients.clear();
            for (int i = 0; i < importedStorage.size(); i++) {
                Pizza.Ingredients.put(i + 1, importedStorage.get(i));
            }
            Main.pizzaIndex = Pizza.Ingredients.size() + 1;
            System.out.println("Data was successfully saved in " + FileNameStorage);
        } catch (IOException e) {
            System.out.println("Import error: " + e.getMessage());
        }
    }
}
