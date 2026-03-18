import WebPrograming2Course.Customer;
import WebPrograming2Course.DataManager;
import com.google.gson.Gson;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;


class DataManagerTest {
    @Test
    void testExportCustomersSortsDataUsingMocks() {
        Customer mockCustomer1 = Mockito.mock(Customer.class);
        Customer mockCustomer2 = Mockito.mock(Customer.class);
        Mockito.when(mockCustomer1.getSurname()).thenReturn("Ryabokon");
        Mockito.when(mockCustomer2.getSurname()).thenReturn("Ditrikh");
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(mockCustomer1);
        customers.add(mockCustomer2);
        DataManager.exportCustomers(customers);
        Mockito.verify(mockCustomer1, Mockito.atLeastOnce()).getSurname();
        Mockito.verify(mockCustomer2, Mockito.atLeastOnce()).getSurname();
        Assertions.assertEquals(mockCustomer2, customers.get(0));
        Assertions.assertEquals(mockCustomer1, customers.get(1));
    }

    @Test
    void testImportCustomersWithBackup()  {
        Path realPath = Paths.get("customers.json");
        Path backupPath = Paths.get("customers_backup.json");
        if (Files.exists(realPath)) {
            try {
                Files.copy(realPath, backupPath, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            Customer testUser = new Customer("Elizabet", "Tarkovskya", "+380111");
            ArrayList<Customer> testList = new ArrayList<>(List.of(testUser));
            try (FileWriter writer = new FileWriter(realPath.toFile())) {
                new Gson().toJson(testList, writer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            ArrayList<Customer> result = DataManager.importCustomers();
            Customer mockComparison = Mockito.mock(Customer.class);
            Mockito.when(mockComparison.getSurname()).thenReturn("Tarkovskya");
            Assertions.assertEquals(mockComparison.getSurname(), result.get(0).getSurname());
            Mockito.verify(mockComparison).getSurname();
        } finally {
            if (Files.exists(backupPath)) {
                try {
                    Files.move(backupPath, realPath, StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                try {
                    Files.deleteIfExists(realPath);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
