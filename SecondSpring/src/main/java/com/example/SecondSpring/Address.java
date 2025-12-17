package com.example.SecondSpring;

import org.springframework.stereotype.Component;

@Component
public class Address {
    int roadId = 101;
    String name = "BTM";
    String State = "Karnataka";

    public Address() {
    }

    public Address(int roadId, String name, String state) {
        this.roadId = roadId;
        this.name = name;
        State = state;
    }

    public int getRoadId() {
        return roadId;
    }

    public void setRoadId(int roadId) {
        this.roadId = roadId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return State;
    }

    public void setState(String state) {
        State = state;
    }

    @Override
    public String toString() {
        return "Address{" +
                "roadId=" + roadId +
                ", name='" + name + '\'' +
                ", State='" + State + '\'' +
                '}';
    }
}
