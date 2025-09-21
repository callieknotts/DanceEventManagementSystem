import java.io.*;
import java.util.ArrayList;

public class Event {
    String eventType;
    String organizationType;
    String eventDate;
    ArrayList<Team> team = new ArrayList<>();

    //creating PrintWriter and FileWriter objects
    public static PrintWriter pw1;
    public static FileWriter file;

    static {
        try {
            pw1 = new PrintWriter("EventInfo.txt");
            file = new FileWriter("EventInfo.txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static PrintWriter pw = new PrintWriter(file);

    //No-Arg method
    public Event(){
        eventType = "";
        organizationType = "";
        eventDate = "";
    }
    //Parameterized constructor
    public Event(String eventType, String organizationType, String eventDate){
        this.eventType = eventType;
        this.organizationType = organizationType;
        this.eventDate = eventDate;
    }

    //Mutator (setter) methods
    public void setEventType(String eventType){
        this.eventType = eventType;
    }
    public void setOrganizationType(String organizationType){
        this.organizationType = organizationType;
    }
    public void setEventDate(String eventDate){
        this.eventDate = eventDate;
    }
    //Accessor (getter) methods
    public String getEventType(){
        return eventType;
    }
    public String getOrganizationType(){
        return organizationType;
    }
    public String getEventDate(){
        return eventDate;
    }

    //add team data to the team arrayList
    public void addToTeamArrayList(String danceTeamName, String state ,String teamNumber, double amtRaised){
        team.add(new Team(danceTeamName, state, teamNumber, amtRaised));
    }

    ArrayList<String[]> entryAmts = new ArrayList<>();
    //calculating total amount raised by a team from community members
    public void addEntryAmtsToArrayList(String[] entryAmts2){
        entryAmts.add(entryAmts2);
    }

    //recursive sort
    public void recursiveSortByAmountRaised(int startIndex){
        if(startIndex >= team.size() - 1){
            return;
        }

        //moving through the arrayList
        int maxIndex = startIndex;
        for(int i = startIndex + 1; i < team.size(); i++){
            if(team.get(i).getAmtRaised() > team.get(maxIndex).getAmtRaised()){
                maxIndex = i;
            }
        }

        //actual sort
        if(maxIndex != startIndex){
            Team temp = team.get(startIndex);
            team.set(startIndex, team.get(maxIndex));
            team.set(maxIndex, temp);
        }

        recursiveSortByAmountRaised(startIndex + 1);
    }

    public void calcAmtRaised(){
        for(String[] j : entryAmts){
            String name = j[0];
            double amtDonated = Double.parseDouble(j[1]);
            String teamNumber = j[2];

            //find team with the matching team number
            for(int i = 0; i < team.size(); i++){
                if(team.get(i).getTeamNumber().equals(teamNumber)){
                    double currentAmt = team.get(i).getAmtRaised();
                    team.get(i).setAmtRaised(currentAmt + amtDonated);

                    //add donor to communityMembers arrayList
                    team.get(i).communityMembers.add(name);
                }
            }
        }
    }
    public int countTeamDonors(int teamIndex){
        int count = 0;
        for(int i = 0; i < team.size(); i++){
            count = team.get(teamIndex).communityMembers.size();

        }
        return count;
    }

    //print amount raised by team and the donors' names
    public void printAmtRaisedByTeam(int teamIndex) throws IOException {

        System.out.printf("Had %d community members attend and raised $%.2f.", countTeamDonors(teamIndex), team.get(teamIndex).getAmtRaised());
        pw.printf("Had %d community members attend and raised $%.2f.", countTeamDonors(teamIndex), team.get(teamIndex).getAmtRaised());
        for(String j : team.get(teamIndex).communityMembers){
            System.out.printf("\n\t%s", j);
            pw.printf("\n\t%s", j);
        }
        System.out.println("\n");
        pw.println("\n");

    }

    //Total the amount of money raised by all the teams for the event
    public void totalMoney(){
        double totalMoney = 0;
        for(int i = 0; i < team.size(); i++){
            totalMoney += team.get(i).getAmtRaised();
        }
        System.out.println("\n__________________________________________________________________");
        pw.println("\n__________________________________________________________________");
        System.out.printf("\nThe total amount of money raised from the event was $%.2f", totalMoney);
        pw.printf("\nThe total amount of money raised from the event was $%.2f", totalMoney);
        System.out.println("\n__________________________________________________________________");
        pw.println("\n__________________________________________________________________");

    }

    //print the total and average amount by state
    public void totalAndAvgByState() {
        double MSSum = 0;
        double MSAvg = 0;
        int MSCount = 0;

        double TNSum = 0;
        double TNAvg = 0;
        int TNCount = 0;

        double ALSum = 0;
        double ALAvg = 0;
        int ALCount = 0;

        for(int i = 0; i < team.size(); i++){
            if(team.get(i).getState().equals("MS")){
                MSSum += team.get(i).getAmtRaised();
                MSCount++;
            }
            else if(team.get(i).getState().equals("TN")){
                TNSum += team.get(i).getAmtRaised();
                TNCount++;
            }
            else if(team.get(i).getState().equals("AL")){
                ALSum += team.get(i).getAmtRaised();
                ALCount++;
            }
        }
        MSAvg = MSSum / MSCount;
        TNAvg = TNSum / TNCount;
        ALAvg = ALSum / ALCount;


        System.out.printf("\nThe total amount raised by each state: \n\tAlabama: $%.2f\n\tMississippi: $%.2f\n\tTennessee: $%.2f", ALSum, MSSum, TNSum);
        pw.printf("\nThe total amount raised by each state: \n\tAlabama: $%.2f\n\tMississippi: $%.2f\n\tTennessee: $%.2f", ALSum, MSSum, TNSum);

        System.out.println("\n__________________________________________________________________");
        pw.println("\n__________________________________________________________________");

        System.out.printf("\nThe average amount raised by teams from each state: \n\tAlabama: $%.2f\n\tMississippi: $%.2f\n\tTennessee: $%.2f", ALAvg, MSAvg, TNAvg);
        pw.printf("\nThe average amount raised by teams from each state: \n\tAlabama: $%.2f\n\tMississippi: $%.2f\n\tTennessee: $%.2f", ALAvg, MSAvg, TNAvg);

    }

    //team from each state that raised the most money with identifying information
    public void raisedMostByState() throws IOException {
        double MSCurrentAmt = 0;
        double TNCurrentAmt = 0;
        double ALCurrentAmt = 0;


        for(int i = 0; i < team.size(); i++){
            if(team.get(i).getState().equals("MS")){
                //MSCurrentAmt = team.get(i).getAmtRaised();
                if(MSCurrentAmt < team.get(i).getAmtRaised()){
                    MSCurrentAmt = team.get(i).getAmtRaised();
                }
            }
            else if(team.get(i).getState().equals("TN")){
                if(TNCurrentAmt < team.get(i).getAmtRaised()){
                    TNCurrentAmt = team.get(i).getAmtRaised();
                }
            }
            else if(team.get(i).getState().equals("AL")){
                if(ALCurrentAmt < team.get(i).getAmtRaised()){
                    ALCurrentAmt = team.get(i).getAmtRaised();
                }
            }
        }
        System.out.println("\n__________________________________________________________________");
        pw.println("\n__________________________________________________________________");

        System.out.println("\nTeam that raised the most money from each state:\n");
        pw.println("\nTeam that raised the most money from each state:\n");


        for(int j = 0; j < team.size(); j++){
            if(team.get(j).getAmtRaised() == ALCurrentAmt){
                teamToString(j);
                printAmtRaisedByTeam(j);
            }
            else if(team.get(j).getAmtRaised() == MSCurrentAmt){
                teamToString(j);
                printAmtRaisedByTeam(j);
            }
            else if(team.get(j).getAmtRaised() == TNCurrentAmt){
                teamToString(j);
                printAmtRaisedByTeam(j);
            }
        }

    }

    //calculate average per team
    public double calcAvgPerTeam(int teamIndex){
        int donorsCount = 0;
        double teamAvg;

        for(int j = 0; j < team.get(teamIndex).communityMembers.size(); j++){
            donorsCount++;
        }

        teamAvg = team.get(teamIndex).getAmtRaised() / donorsCount;
        return teamAvg;
    }

    //print average per team
    public void printAvgPerTeam(int teamIndex){
            System.out.printf("Team's average donor contribution: $%.2f\n\n", calcAvgPerTeam(teamIndex));
            pw.printf("Team's average donor contribution: $%.2f\n\n", calcAvgPerTeam(teamIndex));
            System.out.println("..........................................");
            pw.println("..........................................");

    }

    //Goodbye message
    public void goodbyeMessage() {
        System.out.println("Thank you for using the program.");
    }

    //toString
    public void eventToString() throws IOException{
        System.out.println("\nThe event was a " + eventType + " for " + organizationType + " held on " + eventDate + ".");
        pw.println("\nThe event was a " + eventType + " for " + organizationType + " held on " + eventDate + ".");

    }

    public void teamToString(int teamIndex) {
        System.out.println(team.get(teamIndex).getDanceTeamName() + " from " + team.get(teamIndex).getState() + ". Team number: " + team.get(teamIndex).getTeamNumber());
        pw.println(team.get(teamIndex).getDanceTeamName() + " from " + team.get(teamIndex).getState() + ". Team number: " + team.get(teamIndex).getTeamNumber());
    }

    public void closeWriters(){
        pw.close();
    }
}