/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MLN;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import static java.time.temporal.TemporalQueries.localDate;
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class Tutor {

    //q2.1
    private String lastName;
    private String firstName;
    private LocalDate dob;
    private int exp;
    private String[] subject = new String[10];
    private int subjectCount;
    //q 2.4
    public static final int BASE = 150;

    //q2.2
    public Tutor(String inlastName, String infirstName, String indob, int inexp, String insubjects) {
        lastName = inlastName;
        firstName = infirstName;
        //nb
        dob = LocalDate.parse(indob, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        exp = inexp;
        splitsubjects(insubjects);
        checkExperience();
    }

    //c
    private void splitsubjects(String subjects) {
        Scanner scLine = new Scanner(subjects).useDelimiter(",");
        while (scLine.hasNext()) {
            subject[subjectCount] = scLine.next();
            subjectCount++;
        }
    }

    //d
    private void checkExperience() {
        //stores the local date in the obj called now
        LocalDate now = LocalDate.now();
        int difference = now.getYear() - dob.getYear() - 18;
        if (exp > difference) {
            exp = 1;
        }
    }

    //q2.3
    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public int getExp() {
        return exp;
    }

    public String[] getSubject() {
        return subject;
    }

    public int getSubjectCount() {
        return subjectCount;
    }

    //q 2.5
    public int calcFee() {
        int fee = BASE;
        if (exp > 5) {
            fee = 200;
        }
        //all subjects are stored in the array
        boolean maths = false;
        boolean other = false;
        for (int i = 0; i < subjectCount; i++) {
            if (subject[i].equals("Maths")) {
                maths = true;
            }

            if (subject[i].equals("IT") || subject[i].equals("Physical Science")) {
                other = true;
            }
            if (maths && other == true) {
                fee = fee + 100;
            }
        }
        return fee;
    }

    //q 2.6
    @Override
    public String toString() {
        String subj = "";
        String ans = firstName + " " + lastName + " (" + exp + " Years" + ") Fee:R" + calcFee() + "\n\tcan tutor";
        for (int j = 0; j < subjectCount; j++) {
            subj = subj + subject[j] + "\n";
        }
        return (ans + subj);
    }

}
