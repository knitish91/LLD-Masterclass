// ================= BEFORE ISP =================

interface Machine {

    void print();
    void scan();
    void fax();
}

class BadPrinter implements Machine {

    public void print() {
        System.out.println("Printing");
    }

    public void scan() {
        throw new UnsupportedOperationException();
    }

    public void fax() {
        throw new UnsupportedOperationException();
    }
}


// ================= AFTER ISP =================

// Separate interface for printing
interface Printer {
    void print();
}

// Separate interface for scanning
interface Scanner {
    void scan();
}

// Separate interface for fax
interface FaxMachine {
    void fax();
}

// Basic printer supports only printing
class BasicPrinter implements Printer {

    public void print() {
        System.out.println("Printing");
    }
}

// Advanced printer supports all functionalities
class AdvancedPrinter
        implements Printer, Scanner, FaxMachine {

    public void print() {
        System.out.println("Printing");
    }

    public void scan() {
        System.out.println("Scanning");
    }

    public void fax() {
        System.out.println("Sending fax");
    }
}

public class InterfaceSegregationPrinciple {

    public static void main(String[] args) {

        System.out.println("========== BEFORE ISP ==========");

        BadPrinter badPrinter = new BadPrinter();

        badPrinter.print();

        try {
            badPrinter.scan();
        } catch (UnsupportedOperationException e) {
            System.out.println("Scanner functionality not supported");
        }

        try {
            badPrinter.fax();
        } catch (UnsupportedOperationException e) {
            System.out.println("Fax functionality not supported");
        }


        System.out.println("\n========== AFTER ISP ==========");

        // Basic Printer supports only printing
        BasicPrinter basicPrinter = new BasicPrinter();

        basicPrinter.print();


        // Advanced Printer supports printing, scanning and fax
        AdvancedPrinter advancedPrinter = new AdvancedPrinter();

        advancedPrinter.print();
        advancedPrinter.scan();
        advancedPrinter.fax();
    }
}

