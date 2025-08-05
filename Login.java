import java.sql.*;
import java.util.*;
import java.util.Scanner;

public class Login {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/Data";
    private static final String username = "root";
    private static final String password = "Sahil@1234" ;
    public static void main(String[] args) {

        System.out.println("****************** LOGIN ********************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your UserID : ");
        int userID = sc.nextInt();
        sc.nextLine() ; // for buffer issues
        System.out.print("Enter Your Password : ");
        String pass = sc.nextLine();

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con = DriverManager.getConnection(url,username,password);

            String query = "SELECT * FROM users WHERE user_id = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1,userID);
            pst.setString(2,pass);

            ResultSet rs = pst.executeQuery();
            if(rs.next()){
                System.out.println("Login SuccessFully .....!!");
                String name = rs.getString("user_name");
                System.out.println("Welcome "+name);
            }else{
                System.out.println("Invalid UserID or Password.....!!");
            }
            con.close();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


    }
}
