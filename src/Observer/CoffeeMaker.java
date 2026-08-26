package Observer;

import Subject.Subject;

public interface CoffeeMaker extends Observer {
    String getName();
    int getId();
    void suscribe(Subject subject);
    void cancelSuscription(Subject subject);
}
