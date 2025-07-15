package bean_qualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Human {
    @Autowired
    @Qualifier("sprite")
    private ColdDrink coldDrink;

    public void drinkColdDrinks() {
        coldDrink.drink();
    }
}
