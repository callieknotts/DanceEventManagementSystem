import java.util.ArrayList;

public class Team {
    String danceTeamName;
    String state; //the teams' home state
    String teamNumber; //a team number that keeps all three numbers
    ArrayList<String> communityMembers = new ArrayList<>(); //community members that paid to watch
    double amtRaised; //amount raised (to be calculated)

    //No-arg method
    public Team(){
        danceTeamName = "";
        state = "";
        teamNumber = "";
        amtRaised = 0;
    }

    //Parameterized constructor
    public Team(String danceTeamName, String state, String teamNumber, double amtRaised){
        this.danceTeamName = danceTeamName;
        this.state = state;
        this.teamNumber = teamNumber;
        this.amtRaised = amtRaised;
    }

    //Mutator (setter) methods
    public void setDanceTeamName(String danceTeamName){
        this.danceTeamName = danceTeamName;
    }
    public void setState(String state){
        this.state = state;
    }
    public void setTeamNumber(String teamNumber){
        this.teamNumber = teamNumber;
    }
    public void setAmtRaised(double amtRaised){
        this.amtRaised = amtRaised;
    }

    //Accessor (getter) methods
    public String getDanceTeamName(){
        return danceTeamName;
    }
    public String getState(){
        return state;
    }
    public String getTeamNumber(){
        return teamNumber;
    }
    public double getAmtRaised(){
        return amtRaised;
    }
    public ArrayList<String> getCommunityMembers(){
        return communityMembers;
    }

    public String toString(){
        return String.format("Team Name: " + danceTeamName + "\nState: " + state + "\nTeam Number: " + teamNumber + "\nAmount Raised: " + amtRaised);
    }
}
