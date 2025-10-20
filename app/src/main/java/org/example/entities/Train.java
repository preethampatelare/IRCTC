package org.example.entities;

import java.sql.Time;
import java.util.ArrayList;
import java.util.HashMap;

public class Train {

    private String  trainID;

    private String trainNumber;

    private ArrayList<ArrayList<Integer>> seats;

    private HashMap<String, String> stationTimes;

    private ArrayList<String> stations;


    public String getTrainID() {
        return trainID;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public ArrayList<ArrayList<Integer>> getSeats() {
        return seats;
    }

    public HashMap<String, String> getStationTimes() {
        return stationTimes;
    }

    public ArrayList<String> getStations() {
        return stations;
    }

    public void setTrainID(String trainID) {
        this.trainID = trainID;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public void setSeats(ArrayList<ArrayList<Integer>> seats) {
        this.seats = seats;
    }

    public void setStationTimes(HashMap<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

    public void setStations(ArrayList<String> stations) {
        this.stations = stations;
    }

    public String getTrainInfo(){
        return String.format("Train ID: %s Train No: %s", trainID, trainNumber);
    }

}
