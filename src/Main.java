import config.DatabaseConfig;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {

        Connection c1 = DatabaseConfig.getInstance().getConnection();
        Connection c2 = DatabaseConfig.getInstance().getConnection();
        Connection c3 = DatabaseConfig.getInstance().getConnection();
        Connection c4 = DatabaseConfig.getInstance().getConnection();
        Connection c5 = DatabaseConfig.getInstance().getConnection();

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
        System.out.println(c5);
    }
}
