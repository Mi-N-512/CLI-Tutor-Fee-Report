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
public class OnlineTutor extends Tutor {

 private String zoomID;
 private String comm;

    public OnlineTutor(String inzoomID, String incomm, String inlastName, String infirstName, String indob, int inexp, String insubjects) {
        super(inlastName, infirstName, indob, inexp, insubjects);
        zoomID = inzoomID;
        comm = incomm;
        createZoomID();
    }
 
 private void createZoomID()
 {
     String ans = "";
     ans = super.getLastName() + super.getFirstName().substring(0,3);
     zoomID = ans.toLowerCase();
 }
    
  //q 3.4  
    public String getZoomID() {
        return zoomID;
    }

    public String getComm() {
        return comm;
    }

    public static int getBASE() {
        return BASE;
    }
  //q3.5

    @Override
    public int calcFee() {
        return super.calcFee() + 100; 
    }
 
    //q3.6

    @Override
    public String toString() {
        return super.toString() + "\n ZoomID" + zoomID + ". communicate via" + comm;
    }

    
}
