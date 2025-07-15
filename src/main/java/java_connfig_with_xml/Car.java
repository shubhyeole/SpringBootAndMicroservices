package java_connfig_with_xml;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
    //manually creating the object iand injecting it into the Engine object
    Engine engine;

    public Car(){

    }
    public Car(Engine engine) {
        System.out.println("Constuctor Ineject");
        this.engine = engine;
    }


    public Engine getEngine() {
        return engine;
    }
    @Autowired
    public void setEngine(Engine engine) {
        System.out.println("Setter injection");
        this.engine = engine;
    }

    public void startCar() {
        engine.startEngine();
        System.out.println("Car started");

    }
}
