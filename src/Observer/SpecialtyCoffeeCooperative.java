package Observer;

import Subject.Producer;
import Subject.Subject;
import java.util.ArrayList;
import java.util.List;

public class SpecialtyCoffeeCooperative implements Observer, Subject {
    private final List<CoffeeMaker> coffeeMakers = new ArrayList<>();
    private Producer lastProducer;

    @Override
    public void update(Subject subject) {
        if (subject instanceof Producer producer) {
            lastProducer = producer;
            notifyObservers();
        }
    }

    @Override
    public void createUser(int id, String name) {
        suscribe(new ConcreteCoffeeMaker(id, name));
    }

    @Override
    public void suscribe(Observer observer) {
        if (observer instanceof CoffeeMaker coffeeMaker && !coffeeMakers.contains(coffeeMaker)) {
            coffeeMakers.add(coffeeMaker);
        }
    }

    @Override
    public void cancelSuscription(Observer observer) {
        coffeeMakers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        if (lastProducer == null) {
            return;
        }

        for (CoffeeMaker coffeeMaker : new ArrayList<>(coffeeMakers)) {
            coffeeMaker.update(this);
        }
    }

    public Producer getLastProducer() {
        return lastProducer;
    }

    public List<CoffeeMaker> getCoffeeMakers() {
        return List.copyOf(coffeeMakers);
    }

    public void notifyAllBaristas() {
        notifyObservers();
    }
}
