package com.model;


import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all activities (courses, competitions, etc.)
 */
public abstract class Activity {
    protected String type;
    protected List<Member> participants = new ArrayList<>();

    public Activity(String type) {
        this.type = type;
    }

    public void addParticipant(Member member) {
        participants.add(member);
    }

    public void removeParticipant(Member member) {
        participants.remove(member);
    }

    public List<Member> getParticipants() {
        return participants;
    }

    @Override
    public String toString() {
        return type + " with " + participants.size() + " participant(s)";
    }
}
