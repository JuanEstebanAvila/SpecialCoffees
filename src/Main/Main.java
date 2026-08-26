package Main;

import Observer.ConcreteCoffeeMaker;
import Observer.SpecialtyCoffeeCooperative;
import Subject.Producer;

public class Main {
    public static void main(String[] args) {
        Producer producer = new Producer("Finca La Esperanza");
        SpecialtyCoffeeCooperative cooperative = new SpecialtyCoffeeCooperative();

       
        producer.suscribe(cooperative);

        
        ConcreteCoffeeMaker juan = new ConcreteCoffeeMaker(1, "Juan");
        ConcreteCoffeeMaker maria = new ConcreteCoffeeMaker(2, "Maria");
        ConcreteCoffeeMaker pedro = new ConcreteCoffeeMaker(3, "Pedro");

        
        juan.suscribe(cooperative);
        maria.suscribe(cooperative);
        pedro.suscribe(cooperative);

       
        producer.registerNewLot(
                "Bourbon Rosado",
                "Red fruits, blackberry, cherry, caramel, medium-high acidity, cocoa finish",
                "Acevedo, Huila",
                1250,
                48
        );

        
        pedro.cancelSuscription(cooperative);

        
        producer.registerNewLot(
                "Geisha",
                "Jasmine, peach, citrus, honey",
                "Génova, Quindío",
                1800,
                32
        );
    }
}
