import models.Event;
import services.ConcertService;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask which option
        System.out.println("=== MENU ===");
        System.out.println("Choose an option:");
        System.out.println("1. See Your Calendar");
        System.out.println("2. Add Followed Band");
        System.out.println("3. Add Followed Venue");
        System.out.println("4. Add Followed City");

        int option = scanner.nextInt();

        switch (option) {
            case 1:
                generateCalendar();
                break;
            case 2:
                // Prompt for a band to follow
                break;
            case 3:
                // Prompt for a Venue to follow
                break;
            case 4:
                // Prompt for a City to follow
                break;
        }

    }

    private static void generateCalendar() {
        // Make our request for data (API call goes here)
        List<Event> upcomingEvents = ConcertService.getUpcomingEvents();

        // Filter by followed bands

        // Filter by followed venues

        // Filter by followed city

        // Output our Concert Calendar
        printEvents(upcomingEvents);
    }

    private static void printEvents(List<Event> events) {
        for (Event event : events) {
            System.out.println("=== EVENT ===");
            System.out.println("Venue: " + event.getVenue());
            System.out.println("Date: " + event.getDate().toString());
            System.out.println("Performer: " + event.getPerformer());
            System.out.println("=============");
            System.out.println("");
        }
    }
}