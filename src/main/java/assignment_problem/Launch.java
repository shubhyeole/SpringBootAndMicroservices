package assignment_problem;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Launch {
    public static void main(String[] args) {

        ApplicationContext contaier=new ClassPathXmlApplicationContext("assingment1-config.xml");
        UserController userController = contaier.getBean("user-controller", UserController.class);
        userController.printAllUser();
    }
}
