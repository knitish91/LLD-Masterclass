// ================= BEFORE SRP =================

class BadInvoice {

    void calculateTotal() {
        System.out.println("Calculating total");
    }

    void printInvoice() {
        System.out.println("Printing invoice");
    }

    void saveToDatabase() {
        System.out.println("Saving invoice");
    }
}


// ================= AFTER SRP =================

// Responsibility: Calculation
class Invoice {

    void calculateTotal() {
        System.out.println("Calculating total");
    }
}

// Responsibility: Printing
class InvoicePrinter {

    void print(Invoice invoice) {
        System.out.println("Printing invoice");
    }
}

// Responsibility: Persistence
class InvoiceRepository {

    void save(Invoice invoice) {
        System.out.println("Saving invoice");
    }
}

public class SingleResponsibilityPrinciple {

    public static void main(String[] args) {

        System.out.println("========== BEFORE SRP ==========");

        BadInvoice badInvoice = new BadInvoice();

        badInvoice.calculateTotal();
        badInvoice.printInvoice();
        badInvoice.saveToDatabase();


        System.out.println("\n========== AFTER SRP ==========");

        // Responsibility: Calculation
        Invoice invoice = new Invoice();
        invoice.calculateTotal();

        // Responsibility: Printing
        InvoicePrinter printer = new InvoicePrinter();
        printer.print(invoice);

        // Responsibility: Persistence
        InvoiceRepository repository = new InvoiceRepository();
        repository.save(invoice);
    }
}
