package bean_qualifier;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ExampleOfQualifire {
    /*TODO:
     In Spring, when you have multiple beans of the same type,
     the @Qualifier annotation is used along with @Autowired
     to specify exactly which bean should be injected.

     It helps resolve the ambiguity problem when Spring is unsure which bean to inject.
     */

    public static void main(String[] args) {
        ApplicationContext context=new AnnotationConfigApplicationContext("bean_qualifier");
        Human shubham = context.getBean(Human.class);
        shubham.drinkColdDrinks();

    }

}
