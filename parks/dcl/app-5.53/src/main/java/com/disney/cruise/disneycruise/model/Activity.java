package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.db.entities.IconContentImage;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Activity implements Serializable, Comparable<Activity>, Comparator<Activity> {
    private List<String> categories;
    private String description;
    private String id;
    private IconContentImage images;
    private String name;
    private List<Schedule> schedules;
    private String type;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Schedule> getSchedules() {
        return this.schedules;
    }

    public void setSchedules(List<Schedule> schedules) {
        this.schedules = schedules;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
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

    public IconContentImage getImages() {
        return this.images;
    }

    public void setImages(IconContentImage images) {
        this.images = images;
    }

    public String toString() {
        return "Activity [id = " + this.id + ", schedules = " + this.schedules.toString() + ", description = " + this.description + ", name = " + this.name + ", categories = " + this.categories.toString() + ", type = " + this.type + "]";
    }

    @Override // java.lang.Comparable
    public int compareTo(Activity activity) {
        return this.id.compareTo(activity.getId());
    }

    @Override // java.util.Comparator
    public int compare(Activity activityOne, Activity activityTwo) {
        return activityOne.getId().compareTo(activityTwo.getId());
    }
}
