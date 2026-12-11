import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class InvoiceWriter {
    public static void saveInvoice(Rental rental) {
        File folder = new File("invoices");
        if (!folder.exists()) {
            folder.mkdir();
        }

        String fileName = "invoices/invoice_" + System.currentTimeMillis() + ".txt";

        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write(rental.makeInvoiceText());
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save invoice: " + e.getMessage());
        }
    }
}
