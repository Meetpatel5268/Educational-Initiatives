interface OldPrinter {
    void printText(String text);
}

class LegacyPrinter implements OldPrinter {
    public void printText(String text) {
        System.out.println("Legacy Printer: " + text);
    }
}

interface ModernPrinter {
    void printDocument(String document);
}

class PrinterAdapter implements ModernPrinter {
    private OldPrinter oldPrinter;
    public PrinterAdapter(OldPrinter oldPrinter) {
        this.oldPrinter = oldPrinter;
    }
    public void printDocument(String document) {
        oldPrinter.printText(document);
    }
}

public class Structural1_AdapterDemo {
    public static void main(String[] args) {
        OldPrinter legacy = new LegacyPrinter();
        ModernPrinter modern = new PrinterAdapter(legacy);
        modern.printDocument("Adapter Pattern Working");
    }
}

// Adapts an old printer interface to work with a modern system expecting a different interface.