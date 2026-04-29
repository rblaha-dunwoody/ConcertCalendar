package data;

import models.Event;

import java.util.Date;
import java.util.List;

public class Concerts {
    public static List<Event> upcomingEvents = List.of(
            new Event(
                    "First Avenue",
                    new Date(126, 4, 20, 7, 0),
                    "Lizzo"
            ),
            new Event(
                    "Target Center",
                    new Date(126, 4, 23, 7, 0),
                    "Metallica"
            ),
            new Event(
                    "Myth",
                    new Date(126, 4, 18, 7, 0),
                    "Bob Marley Tribute Band"
            ),
            new Event(
                    "First Avenue",
                    new Date(126, 4, 24, 7, 0),
                    "Atmosphere"
            ),
            new Event(
                    "Fineline",
                    new Date(126, 4, 19, 7, 0),
                    "Emo Nite"
            )
    );
}
