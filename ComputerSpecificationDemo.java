class Computer {

    static class Specification {
        String processor;
        int ram;

        Specification(String processor, int ram) {
            this.processor = processor;
            this.ram = ram;
        }

        void display() {
            System.out.println("Processor: " + processor);
            System.out.println("RAM: " + ram + " GB");
        }
    }
}

public class ComputerSpecificationDemo {
    public static void main(String[] args) {

        Computer.Specification s =
                new Computer.Specification("Intel i5", 8);

        s.display();
    }
}
