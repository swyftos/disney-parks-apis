package com.disney.cruise.disneycruise.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ScheduleMenu implements Serializable {
    private String activityId;
    private int id;
    private String menuId;
    private String scheduleTimeId;
    private String venueId;

    public ScheduleMenu(String scheduleTimeId, String venueId, String activityId, String menuId) {
        this.scheduleTimeId = scheduleTimeId;
        this.venueId = venueId;
        this.activityId = activityId;
        this.menuId = menuId;
    }

    public int getId() {
        return this.id;
    }

    public String getScheduleTimeId() {
        return this.scheduleTimeId;
    }

    public String getVenueId() {
        return this.venueId;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public String getMenuId() {
        return this.menuId;
    }
}
