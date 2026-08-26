package Observer;

import Subject.Producer;
import Subject.Subject;

public class ConcreteCoffeeMaker implements CoffeeMaker {
    private String name;
    private int id;

    public ConcreteCoffeeMaker(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void update(Subject subject) {
        if (subject instanceof SpecialtyCoffeeCooperative cooperative) {
            Producer producer = cooperative.getLastProducer();
            if (producer != null) {
                System.out.println("\nNEW SPECIALTY COFFEE LOT");
                System.out.println("Barista: " + name + " (ID: " + id + ")");
                System.out.println("Producer: " + producer.getProducerName());
                System.out.println("Varietal: " + producer.getCoffeeVarietal());
                System.out.println("Tasting notes: " + producer.getTastingNotes());
                System.out.println("Origin: " + producer.getPlaceOrigin());
                System.out.println("Crop height: " + producer.getCropHeight() + " masl");
                System.out.println("Available quantity: " + producer.getAvailableQuantity() + " lb");
            }
        }
    }

    @Override
    public void createUser(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void suscribe(Subject subject) {
        if (subject != null) {
            subject.suscribe(this);
        }
    }

    @Override
    public void cancelSuscription(Subject subject) {
        if (subject != null) {
            subject.cancelSuscription(this);
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getId() {
        return id;
    }
}
