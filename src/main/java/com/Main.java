package com;
import com.model.*;
import com.service.Club;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Main simulation class.
 */
public class Main {
    public static void main(String[] args) {
        try (FileWriter log = new FileWriter("simulation_log.txt")) {
            Club club = new Club();

            // 1) Create admin, members, and activities
            Admin admin = new Admin("Luca", "Bianchi", "luca@club.com", "admin123");
            Member m1 = new Member("Anna", "Rossi", "anna@club.com", "1234");
            Member m2 = new Member("Marco", "Verdi", "marco@club.com", "abcd");

            Course yoga = new Course("Yoga Course");
            Competition tennis = new Competition("Tennis Competition");

            log.write("Admin, members, and activities created.\n");

            // 2) Admin adds members and activities
            admin.addMember(club, m1);
            admin.addMember(club, m2);
            admin.addActivity(club, yoga);
            admin.addActivity(club, tennis);
            log.write("Admin added members and activities.\n");

            // 3) System selects a member
            Member selected = m1;
            log.write("Selected member: " + selected.getFullName() + "\n");

            // 4) Member enrolls and cancels
            selected.enroll(yoga);
            selected.enroll(tennis);
            selected.cancelEnrollment(tennis);
            log.write(selected.getFullName() + " enrolled in Yoga and cancelled Tennis.\n");

            // 5) Show info
            club.showClubInfo();
            log.write("Club info displayed.\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
