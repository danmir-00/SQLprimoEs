/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alunniclassesql;
import java.sql.*;
/**
 *
 * @author mirica.daniel
 */
public class DBManager {
    String url = "jdbc:sqlite:scuola.db";
    void viewStudentsXClass(String className) {
        

        try (Connection conn = DriverManager.getConnection(url);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM alunni")) {
            System.out.println(className);
            while (rs.next()) {
                if(rs.getString("id_classe").equals(className))
                System.out.println(
                    rs.getString("id_alunno") + " - " +
                    rs.getString("nome") + " "+
                    rs.getString("cognome")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   void viewClasses(){
        

        try (Connection conn = DriverManager.getConnection(url);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM classi")) {

            while (rs.next()) {
                System.out.println(
                    rs.getString("id_classe") + " - " +
                    rs.getString("indirizzo")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//   void viewNonPaidPartecipants(){
//       
//        try (Connection conn = DriverManager.getConnection(url);
//                String query = """
//                SELECT users.name, orders.total
//                FROM users
//                 INNER JOIN orders ON users.id = orders.user_id
//                 """;
//             Statement st = conn.createStatement();
//             ResultSet rs = st.executeQuery("SELECT * FROM partecipanti")) {
//
//            while (rs.next()) {
//                if(rs.getString("pagato").equals("0")){
//                 System.out.println(
//                    rs.getString("id_alunno") + " - " +
//                    rs.getString("id_gita")
//                );   
//                }
//                
//            }
//       
//       } catch (Exception e) {
//            e.printStackTrace();
//        }
//   }
   
   void addStudenteClasse(String classe, String nome, String cognome){
       String query = """
    INSERT INTO alunni (nome, cognome, id_classe)
    VALUES (?, ?, ?)
""";
           try (Connection conn = DriverManager.getConnection(url);
             
              PreparedStatement ps = conn.prepareStatement(query)) {
               ps.setString(1, nome);
               ps.setString(2, cognome);
               ps.setString(3,cognome);
               
               ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }      
   }
}
