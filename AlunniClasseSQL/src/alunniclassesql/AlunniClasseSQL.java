/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alunniclassesql;

/**
 *
 * @author mirica.daniel
 */
public class AlunniClasseSQL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//        TestQuery.prova();
        DBManager m = new DBManager();
        m.viewStudentsXClass("3C");
        m.viewClasses();
//        m.viewNonPaidPartecipants();
    }
    
}
