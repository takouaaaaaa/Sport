package com.model;


import com.service.Club;

/**
 * Represents an administrator who can manage members and activities.
 */
public class Admin extends Member {

    public Admin(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password);
    }

    public void addMember(Club club, Member member) {
        club.getMembers().add(member);
    }

    public void removeMember(Club club, Member member) {
        club.getMembers().remove(member);
    }

    public void addActivity(Club club, Activity activity) {
        club.getActivities().add(activity);
    }

    public void removeActivity(Club club, Activity activity) {
        club.getActivities().remove(activity);
    }
}
