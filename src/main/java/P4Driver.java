/*
Name: Callie Knotts
Current Date: 4/25/2025
Sources Consulted: I was tutored by Deen Knotts.

By submitting this work, I attest that it is my original work and that I did
not violate the University of Mississippi academic policies set forth in the
M book.
*/

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class P4Driver {
    public static void main(String[] args) throws IOException {

        //read and tokenize from Teams.txt file
        File teamFile = new File("Teams.txt");
        Scanner scan = new Scanner(teamFile);
        ArrayList<String[]> teamsArrayList = new ArrayList<>();
        String[] tokens;
        while (scan.hasNextLine()) {
            String line = scan.nextLine();
            tokens = line.trim().split(",");
            teamsArrayList.add(tokens);
        }
        scan.close();

        //read and tokenize from EntryAmounts.txt file
        File entryAmountsFile = new File("EntryAmounts.txt");
        scan = new Scanner(entryAmountsFile);
        ArrayList<String[]> entryAmtsArrayList = new ArrayList<>();
        String[] tokens2;
        while (scan.hasNextLine()) {
            String line2 = scan.nextLine();
            tokens2 = line2.trim().split(",");
            entryAmtsArrayList.add(tokens2);
        }
        scan.close();

        //Welcoming message
        System.out.println("\n\nThis program includes the data for the Dance, Dance Fever\nExtravaganza- a region wide dance event for Dance and\nCheer groups to raise money for new team uniforms.\n\nThe Mid-South Region Organizations.\nIncludes: \n\tAlabama\n\tMississippi\n\tTennessee");
        System.out.println("__________________________________________________________________");

        //Event object; setting event type, type of organization, and event date
        Event object = new Event("Fundraiser", "Dance Teams", "June 16, 2024");

        //passing team data to Event class
        for (int j = 0; j < 31; j++) {
            object.addToTeamArrayList(teamsArrayList.get(j)[0], teamsArrayList.get(j)[1], teamsArrayList.get(j)[2], 0);
        }

        //passing entry amounts data to Event class
        for (int i = 0; i < 106; i++) {
            object.addEntryAmtsToArrayList(entryAmtsArrayList.get(i));
        }

        object.calcAmtRaised();

        //sort
        object.recursiveSortByAmountRaised(0);

        //print event and team data
        for (int i = 0; i < 31; i++) {
            object.eventToString();
            object.teamToString(i);
            object.printAmtRaisedByTeam(i);
            object.printAvgPerTeam(i);
        }

        //print total money raised from the event
        object.totalMoney();

        //print total and average amount raised by teams from each state
        object.totalAndAvgByState();

        //team from each state that raised the most money with identifying information
        object.raisedMostByState();

        //close PrintWriter and FileWriter
        object.closeWriters();
        System.out.println("\nThe data has been written to the EventInfo.txt file.");

        //Goodbye message
        object.goodbyeMessage();
    }
}
