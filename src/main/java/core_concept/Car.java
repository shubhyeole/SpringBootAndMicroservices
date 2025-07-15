package core_concept;

public class Car {
    //manually creating the object iand injecting it into the Engine object
    Engine engine;


    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void startCar() {
        engine.startEngine();
        System.out.println("Car started");
    }
}
