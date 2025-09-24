//This is a simple Java program that connects to a MySQL database and retrieves data from a table.
//Before Java 25, you would typically use the following code:
//import java.util.sql.Connection;
//import java.util.sql.DriverManager;
//import java.util.sql.ResultSet;
//import java.util.sql.Statement;
//
//class ModuleExample {
//    public static void main(String[] args) {
//        String url = "jdbc:mysql://localhost:3306/mydatabase";
//    }
//}

//Now, with Java 25's enhanced module system, you can simplify the code as follows:
import module java.base;
import module java.sql;

public class ModuleExample {
    public static void main(String[] args) {
        IO.println("Java 25 LTS - Module Example Running!");
        IO.println(Driver.class);
    }
}