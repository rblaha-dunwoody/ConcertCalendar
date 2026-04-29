package services;

import data.Concerts;
import models.Event;

import java.util.List;

public class ConcertService {

    public static List<Event> getUpcomingEvents() {
        return Concerts.upcomingEvents;
    }
}
