package com.model;


import java.util.ArrayList;
import java.util.List;

/**
 * Represents a club member who can join and leave activities.
 */
public class Member extends Person {
    private List<Activity> enrolledActivities = new ArrayList<>();

    public Member(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password);
    }

    public void enroll(Activity activity) {
        enrolledActivities.add(activity);
        activity.addParticipant(this);
    }

    public void cancelEnrollment(Activity activity) {
        enrolledActivities.remove(activity);
        activity.removeParticipant(this);
    }

    public List<Activity> getEnrolledActivities() {
        return enrolledActivities;
    }
}
