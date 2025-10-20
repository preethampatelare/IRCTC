package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.Util.UserServiceUtil;
import org.example.entities.Train;
import org.example.entities.User;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserBookingService
{
    private ArrayList<User> userList;
    //global user because after login there will be only one user we can use this user everywhere.
    private User user;

    private static final String USER_PATH = "app/src/main/java/org/example/localDB/users.json";
    private ObjectMapper objectMapper = new ObjectMapper();
    public UserBookingService() throws IOException
    {
        loadUserListFromFile();
    }

    public UserBookingService(User user) throws IOException
    {
        this.user = user;
        loadUserListFromFile();
    }

    private void loadUserListFromFile() throws IOException {
        userList = objectMapper.readValue(new File(USER_PATH), new TypeReference<ArrayList<User>>() {});
    }

    public Boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getUserName().equalsIgnoreCase(user.getUserName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
        }).findFirst();
        return foundUser.isPresent();
    }

    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException{
        File userFile = new File(USER_PATH);
        objectMapper.writeValue(userFile, userList);
    }

    public void fetchBooking(){
        user.printTickets();
    }

    public ArrayList<Train> getTrains(String source, String destination){
        try{
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source,destination);
        }
        catch(Exception ex){
            System.out.println(ex);
            return new ArrayList<>();
        }
    }

    public ArrayList<ArrayList<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }

    public boolean bookSeat(Train train, int row, int col){
        ArrayList<ArrayList<Integer>> seats = fetchSeats(train);
        if(seats.size()>row || seats.get(row-1).size()>col)return false;
        if(seats.get(row-1).get(col-1)==1)return false;
        seats.get(row-1).set(col-1,1);
        return true;
    }
}
