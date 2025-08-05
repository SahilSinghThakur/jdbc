import java.sql.*;
import java.util.Scanner;

public class A{

    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";

    private static final String username = "root";

    private static final String password = "Sahil@1234";
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection connection = DriverManager.getConnection(url,username,password);

//             **************************CRUD OPERATION USING STATEMENT************************

            Statement statement = connection.createStatement();
            //***********READ****************
//            String query = "SELECT * FROM students";
//            ResultSet resultSet = statement.executeQuery(query);   // result set is only use when we retrieve data from data set
//            while(resultSet.next()){
//                int id = resultSet.getInt("id");
//                String name = resultSet.getString("name");
//                int age = resultSet.getInt("age");
//                double marks = resultSet.getDouble("marks");
//                System.out.println("ID : "+id);
//                System.out.println("Name : "+name);
//                System.out.println("Age : "+age);
//                System.out.println("Marks : "+marks);
//            }

            //***********INSERT***************
            String ch;
            do{
                System.out.println("Enter Name : ");
                String n = sc.nextLine();
                System.out.println("Enter Age : ");
                int a = sc.nextInt();
                System.out.println("Enter marks : ");
                double m = sc.nextDouble();
                sc.nextLine();

                String query = String.format("INSERT INTO STUDENTS(name,age,marks) VALUES ('%s',%d,%f)",n,a,m);
                int rowAffected = statement.executeUpdate(query);
                if(rowAffected>0){
                    System.out.println("Data Inserted Successfully...!");
                }else{
                    System.out.println("Data Not Inserted....!");
                }
                System.out.println("Do You Add More Data : ");
                ch = sc.nextLine();

            }while(ch.equalsIgnoreCase("yes"));

            //**********UPDATE*************
//            String query = String.format("UPDATE students SET name = '%s' WHERE ID = %d","Pankaj",3);
//            int rowAffected = statement.executeUpdate(query);
//            if(rowAffected>0){
//                System.out.println("Data Updated Successfully...!");
//            }else{
//                System.out.println("Data Not Updated....!");
//            }

            //***************DELETE******************
//            String query = String.format("DELETE FROM students WHERE id = %d",1);
//            int rowAffected = statement.executeUpdate(query);
//            if (rowAffected > 0) {
//                System.out.println("Deleted successfully...!");
//            }else{
//                System.out.println("Not Deleted....!");
//            }



        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
