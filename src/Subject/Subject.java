package Subject;

import Observer.*;

public interface Subject {
    void suscribe(Observer observer);
    void cancelSuscription(Observer observer);
    void notifyObservers();
}
