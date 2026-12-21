package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.db.entities.IconContentImage;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Venue implements Serializable, Comparable<Venue>, Comparator<Venue> {
    private String area;
    private List<String> categories;
    private List<BookableCta> ctas;
    private String description;
    private String id;
    private IconContentImage images;
    private List<VenueLocation> locations;
    private boolean mainDining;
    private String name;
    private boolean onShip;
    private boolean roomService;
    private List<Schedule> schedules;
    private Map<String, List<String>> showtimes;
    private List<Special> specials;
    private String type;

    @Override // java.lang.Comparable
    public int compareTo(Venue ven) {
        return this.id.compareTo(ven.getId());
    }

    @Override // java.util.Comparator
    public int compare(Venue v1, Venue v2) {
        return v1.getId().compareTo(v2.getId());
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isMainDining() {
        return this.mainDining;
    }

    public void setMainDining(boolean mainDining) {
        this.mainDining = mainDining;
    }

    public boolean isRoomService() {
        return this.roomService;
    }

    public void setRoomService(boolean roomService) {
        this.roomService = roomService;
    }

    public boolean isOnShip() {
        return this.onShip;
    }

    public void setOnShip(boolean onShip) {
        this.onShip = onShip;
    }

    public String getArea() {
        return this.area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public List<VenueLocation> getLocations() {
        return this.locations;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getCategories() {
        return this.categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Schedule> getSchedules() {
        return this.schedules;
    }

    public IconContentImage getImages() {
        return this.images;
    }

    public void setImages(IconContentImage images) {
        this.images = images;
    }

    public List<BookableCta> getCtas() {
        return this.ctas;
    }

    public void setCtas(List<BookableCta> ctas) {
        this.ctas = ctas;
    }

    public List<Special> getSpecials() {
        return this.specials;
    }

    public Map<String, List<String>> getShowtimes() {
        return this.showtimes;
    }

    public String toString() {
        return "Venue [mainDining = " + this.mainDining + ", id = " + this.id + ", onShip = " + this.onShip + ", description = " + this.description + ", area = " + this.area + ", locations = " + this.locations + ", name = " + this.name + ", roomService = " + this.roomService + ", categories = " + this.categories + ", type = " + this.type + "]";
    }
}
