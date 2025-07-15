package bean_qualifier;

import org.springframework.stereotype.Component;

@Component
public class Sprite implements ColdDrink
{
    @Override
    public void drink() {
        System.out.println("Drinking the Sprite");
    }
}
