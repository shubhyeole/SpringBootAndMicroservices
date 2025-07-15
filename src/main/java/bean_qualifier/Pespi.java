package bean_qualifier;

import org.springframework.stereotype.Component;

@Component
public class Pespi implements ColdDrink{
    @Override
    public void drink() {
        System.out.println("Drinking the Pepsi");
    }
}
