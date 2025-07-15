package assignment_problem;

public class UserController {
    UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    public void printAllUser() {
        userService.fetchAllUsers();
        System.out.println("print all user details ");
    }
}
