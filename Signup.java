import java.sql.*;
import java.util.Scanner;
public class Signup {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/Data";
    private static final String username = "root";
    private static final String password ="Sahil@1234";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("***************************** INSTAGRAM **********************************");

        System.out.println("                1. SIGNUP   ");
        System.out.println("                2. LOGIN   ");
        System.out.println("                3. DELETE_MY_ACCOUNT");
        System.out.println("What You Want !");
        String choice = sc.nextLine().toUpperCase();
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        switch(choice){
            case "LOGIN" :
                System.out.println("****************** LOGIN ********************");
                System.out.print("Enter Your UserID : ");
                int userID = sc.nextInt();
                sc.nextLine() ; // for buffer issues
                System.out.print("Enter Your Password : ");
                String pass = sc.nextLine();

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
                break;

            case "SIGNUP" :
                System.out.println("*************************** SIGNUP *****************************");
                System.out.println("Enter UserID : ");
                int user_id = sc.nextInt();
                System.out.println("Enter User_Name : ");
                sc.nextLine();
                String user_name = sc.nextLine();
                System.out.println("Enter Password : ");
                String pass1 = sc.nextLine();

                try{
                    Connection con = DriverManager.getConnection(url,username,password);

                    String query = "SELECT user_id FROM users WHERE user_id = ?";
                    PreparedStatement pstmt = con.prepareStatement(query);
                    pstmt.setInt(1,user_id);
                    ResultSet res = pstmt.executeQuery();
                    if(res.next()){
                        System.out.println("User_id not Available....!!!");
                    }else{
                        String q1 = "INSERT INTO users (user_id,user_name,password) VALUES (?,?,?) ";
                        PreparedStatement p1 = con.prepareStatement(q1);
                        p1.setInt(1,user_id);
                        p1.setString(2,user_name);
                        p1.setString(3,pass1);
                        int result = p1.executeUpdate();
                        if(result>0){
                            System.out.println("Signup Completed....!!");
                            System.out.println("|| Thankyou....! ||");
                        }else{
                            System.out.println("Retry....!!");
                        }
                    }
                    con.close();
                }catch(SQLException e){
                    System.out.println(e.getMessage());
                }
                break;

            case "DELETE_MY_ACCOUNT"  :
                System.out.println("***************************** DEACTIVATE *********************************");
                System.out.println("Enter Your user_id : ");
                int uid = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Your Password : ");
                String psw = sc.nextLine();

                try{
                    Connection con = DriverManager.getConnection(url,username,password);
                    String que = "DELETE FROM users WHERE user_id = ? AND password = ?";
                    PreparedStatement ps = con.prepareStatement(que);
                    ps.setInt(1,uid);
                    ps.setString(2,psw);
                    int res = ps.executeUpdate();
                    if(res>0){
                        System.out.println("Account Deleted Successfully ...!!");
                    }else{
                        System.out.println("Account not Exist ....!!");
                    }
                    con.close();
                }catch(SQLException e){
                    System.out.println(e.getMessage());
                }
                break;

            default:
                System.out.println("Retry.....!!");
        }

    }
}
