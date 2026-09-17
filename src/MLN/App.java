/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MLN;

/**
 *
 * @author Contributor
 */
public class App {
    public static void main(String[] args) {
        TutorManager link = new TutorManager("tutors.txt");
        link.Sort();
        System.out.println("EEEEEE" + link.toString());
        System.out.println("DDDDDD" + link.displayOT());
    }
}
