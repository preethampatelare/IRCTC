package org.example.entities;

import java.sql.Time;
import java.util.ArrayList;
import java.util.HashMap;

public class Train {

    private String  trainID;

    private String trainNumber;

    private ArrayList<ArrayList<Integer>> seats;

    private HashMap<String, Time> stationTimes;

    private ArrayList<String> stations;

}
