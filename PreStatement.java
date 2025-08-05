import java.sql.*;
public class PreStatement {
    private static final String url= "jdbc:mysql://127.0.0.1:3306/mydb";
    private static final String username = "root";
    private static final String password= "Sahil@1234";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con = DriverManager.getConnection(url,username,password);
            String query = "INSERT INTO students(name,age,marks) VALUES (?,?,?)";

//            Statement stmt = con.createStatement();  // here we do not pass any query
            PreparedStatement pstmt = con.prepareStatement(query); // here we need to pass the query
            pstmt.setString(1,"Rahul Gandhi");
            pstmt.setInt(2,60);
            pstmt.setDouble(3,66.66);

            int rowsAffected = pstmt.executeUpdate();
            if(rowsAffected>0){
                System.out.println("Data Inserted Successfully");
            }else{
                System.out.println("Error....!!");
            }

            String query1 = "SELECT marks FROM students WHERE name = ?";
            PreparedStatement pstmt1 = con.prepareStatement(query1);
            pstmt1.setString(1,"Rahul Gandhi");
            ResultSet rs = pstmt1.executeQuery();
            while(rs.next()){
                Double a = rs.getDouble("marks");
                System.out.println("Marks : "+ a);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
