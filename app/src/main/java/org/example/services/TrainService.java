package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService {
    private ArrayList<Train> trainList = new ArrayList<Train>();
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String TRAIN_PATH = "app/src/main/java/org/example/localDB/trains.json";

    public TrainService(){
        try {
            loadAllTrains();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private void loadAllTrains() throws IOException {
        trainList = objectMapper.readValue(new File(TRAIN_PATH), new TypeReference<ArrayList<Train>>() {});
    }

    public ArrayList<Train> searchTrains(String source, String destination){
        return (ArrayList<Train>) trainList.stream().filter(train -> validTrain(train, source, destination)).collect(Collectors.toList());
    }

    private static boolean validTrain(Train train, String source, String destination){
        ArrayList<String> stationOrder = train.getStations();
        int sourceIndex = stationOrder.indexOf(source.toLowerCase());
        int destinationIndex = stationOrder.indexOf(destination.toLowerCase());

        return sourceIndex != -1 && destinationIndex != -1 && sourceIndex < destinationIndex;
    }
}
