import java.sql.*;
import java.util.Scanner;

public class B {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";

    private static final String username = "root";

    private static final String password ="Sahil@1234" ;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Query You want to Perform : ");
        String str = sc.nextLine();

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con = DriverManager.getConnection(url,username,password);
            Statement sta = con.createStatement();
            String q = String.format(str);
            int affected = sta.executeUpdate(q);
            if(affected>0){
                System.out.println("Query Run successfully...!");
            }else{
                System.out.println("Error...!");
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
