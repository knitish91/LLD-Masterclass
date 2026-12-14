// ================= BEFORE LSP =================

class BadBird {

    void fly() {
        System.out.println("Flying");
    }
}

class BadSparrow extends BadBird {

    @Override
    void fly() {
        System.out.println("Sparrow is flying");
    }
}

class BadOstrich extends BadBird {

    @Override
    void fly() {
        throw new UnsupportedOperationException(
                "Ostrich cannot fly");
    }
}


// ================= AFTER LSP =================

class Bird {

    void eat() {
        System.out.println("Eating");
    }
}

interface Flyable {
    void fly();
}

class Sparrow extends Bird implements Flyable {

    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Ostrich extends Bird {

    void run() {
        System.out.println("Ostrich is running");
    }
}


public class LiskovSubstitutionPrinciple {

    public static void main(String[] args) {

        System.out.println("========== BEFORE LSP ==========");

        BadBird sparrow = new BadSparrow();
        sparrow.fly();

        BadBird ostrich = new BadOstrich();

        try {
            ostrich.fly();
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("\n========== AFTER LSP ==========");

        // Sparrow can fly
        Sparrow sparrowBird = new Sparrow();

        sparrowBird.eat();
        sparrowBird.fly();

        // Ostrich cannot fly, but it can eat and run
        Ostrich ostrichBird = new Ostrich();

        ostrichBird.eat();
        ostrichBird.run();

        // Both can be substituted wherever Bird is expected
        Bird bird1 = new Sparrow();
        Bird bird2 = new Ostrich();

        bird1.eat();
        bird2.eat();
    }
}