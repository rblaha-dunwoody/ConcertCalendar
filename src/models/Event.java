package models;

import java.util.Date;

public class Event {

    private String venue;
    private Date date;
    private String performer;

    public Event(String venue, Date date, String performer) {
        this.venue = venue;
        this.date = date;
        this.performer = performer;
    }

    public String getVenue() {
        return venue;
    }

    public Date getDate() {
        return date;
    }

    public String getPerformer() {
        return performer;
    }
}
