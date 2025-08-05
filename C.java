import java.sql.*;
import java.util.Scanner;
public class C {
        private static final String url = "jdbc:mysql://127.0.0.1:3306/USERS";
        private static final String username ="root" ;
        private static final String password = "Sahil@1234";
        public static void main(String[] args) throws Exception {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Your UserID : ");
            String user_ID = sc.nextLine();
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,username,password);

//            Statement stmt = con.createStatement();
            String query = "SELECT USER_NAME FROM USER WHERE USER_ID = ?";
            PreparedStatement psmt = con.prepareStatement(query);
            psmt.setString(1,user_ID);

            ResultSet rs = psmt.executeQuery();
                if(rs.next()) {
                    String name = rs.getString("USER_NAME");
                    System.out.println("Name : " + name);
                }else{
                    System.out.println("Invalid UserID");
                }

            con.close();
        }
}
