/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MLN;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Contributor
 */

//q4
public class TutorManager {
    //q 4.1
    private Tutor [] arrT = new Tutor[100];
    private int size = 0;
    
    
    //4.2

    public TutorManager(String fName) {
        
        try {
            Scanner scFile = new Scanner (new File("tutors.txt"));
            scFile.nextLine();
            while(scFile.hasNext()){
                String line = scFile.nextLine();
                Scanner scLine = new Scanner(line).useDelimiter("#");
                String lastName = scLine.next();
                String firstName = scLine.next();
                String dob = scLine.next();
                int exp = scLine.nextInt();
                String subjects = scLine.next();
                
                if (scLine.hasNext()) {
                    scLine.next();
                    String comm;
                    if(scLine.hasNext()){
                        comm = scLine.next();
                    }else
                        comm = "email";
                    arrT[size] = new OnlineTutor(comm, comm, lastName, firstName, dob, exp, subjects);
                }else   
                    arrT[size] = new Tutor(lastName,firstName,dob,exp,subjects);
                size++;
                scLine.close();
                
            }
            
            scFile.close();
        } catch (FileNotFoundException ex) {
            System.out.println("File not found");
        }
            }
        
        //q4.3b
        public void Sort(){
            for (int j = 0; j < size-1; j++) {
                for (int i = j+1; i < size; i++) {
                    if (arrT[j].getLastName().compareToIgnoreCase(arrT[i].getLastName())>0 
                            && arrT[j].getFirstName().compareToIgnoreCase(arrT[i].getFirstName())>0) {
                        Tutor temp = arrT[j];
                        arrT[j] = arrT[i];
                        arrT[i] = temp;
                    }//if
                }//i looop
            }//j loop
        }
        
        
        //q4.3 c typecast
        public String displayOT(){
            String ans = " headings \n";
            for (int j = 0; j < size; j++) {
                if (arrT[j] instanceof OnlineTutor) 
                {
                    OnlineTutor temp = (OnlineTutor) arrT[j];
                    ans = ans + arrT[j].getLastName() + arrT[j].getFirstName() +temp.getZoomID()+"\n";
                }
            }
            return ans;
        }

    @Override
    public String toString() {
        return "TutorManager{" + "arrT=" + arrT + ", size=" + size + '}';
    }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }//end of class
    
    
    

