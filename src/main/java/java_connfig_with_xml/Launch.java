package java_connfig_with_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Launch {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("annotation_with_xml_config.xml");
        Car car=context.getBean("car",Car.class);
        car.startCar();

    }
}
