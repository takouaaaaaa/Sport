package com.service;

import com.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the entire club with its members and activities.
 */
public class Club {
    private List<Member> members = new ArrayList<>();
    private List<Activity> activities = new ArrayList<>();

    public List<Member> getMembers() {
        return members;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public void showClubInfo() {
        System.out.println("=== CLUB INFORMATION ===");
        System.out.println("Members:");
        for (Member m : members) {
            System.out.println("- " + m);
        }
        System.out.println("\nActivities:");
        for (Activity a : activities) {
            System.out.println("- " + a);
        }
    }
}
