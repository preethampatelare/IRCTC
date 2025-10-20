package org.example.entities;
import java.util.ArrayList;


public class User {


    private String userID;

    private String userName;

    private String password;

    private String hashedPassword;

    private ArrayList<Ticket> ticketList;

    public User() {
    }

    public User(String userID, String userName, String password, String hashedPassword, ArrayList<Ticket> ticketList) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
        this.hashedPassword = hashedPassword;
        this.ticketList = ticketList;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ArrayList<Ticket> getTicketList() {
        return ticketList;
    }

    public void setTicketList(ArrayList<Ticket> ticketList) {
        this.ticketList = ticketList;
    }

    public void printTickets(){
        for(int i=0;i<ticketList.size();i++){
            System.out.println(ticketList.get(i).getTicketInfo());
        }
    }


}
