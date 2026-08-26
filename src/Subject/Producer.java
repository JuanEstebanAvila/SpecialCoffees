package Subject;

import Observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class Producer implements Subject {
    private String name;
    private String coffeeVarietal;
    private String tastingNotes;
    private String placeOrigin;
    private int cropHeight;
    private double availableQuantity;

    private final List<Observer> observers = new ArrayList<>();

    public Producer(String name) {
        this.name = name;
    }

    public Producer(String name, String coffeeVarietal, String tastingNotes,
                     String placeOrigin, int cropHeight, double availableQuantity) {
        this.name = name;
        this.coffeeVarietal = coffeeVarietal;
        this.tastingNotes = tastingNotes;
        this.placeOrigin = placeOrigin;
        this.cropHeight = cropHeight;
        this.availableQuantity = availableQuantity;
    }

    public void registerNewLot(String coffeeVarietal, String tastingNotes,
                               String placeOrigin, int cropHeight,
                               double availableQuantity) {
        this.coffeeVarietal = coffeeVarietal;
        this.tastingNotes = tastingNotes;
        this.placeOrigin = placeOrigin;
        this.cropHeight = cropHeight;
        this.availableQuantity = availableQuantity;

        notifyObservers();
    }

    @Override
    public void suscribe(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void cancelSuscription(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(this);
        }
    }

    public String getName() {
        return name;
    }

    public String getCoffeeVarietal() {
        return coffeeVarietal;
    }

    public String getTastingNotes() {
        return tastingNotes;
    }

    public String getPlaceOrigin() {
        return placeOrigin;
    }

    public int getCropHeight() {
        return cropHeight;
    }

    public String getProducerName() {
        return name;
    }

    public double getAvailableQuantity() {
        return availableQuantity;
    }

    @Override
    public String toString() {
        return "Producer{" +
                "name='" + name + '\'' +
                ", varietal='" + coffeeVarietal + '\'' +
                ", origin='" + placeOrigin + '\'' +
                ", height=" + cropHeight +
                ", quantity=" + availableQuantity +
                '}';
    }
}
