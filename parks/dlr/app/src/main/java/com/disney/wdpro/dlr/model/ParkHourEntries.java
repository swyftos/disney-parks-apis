package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.q;
import com.disney.wdpro.dlr.r;
import com.disney.wdpro.dlr.t;
import ro.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum ParkHourEntries implements z {
    DISNEYLAND_PARK(t.disneyland_park, "330339;entityType=theme-park", t.icon_disney_resort, r.disneyland_color, r.disneyland_outline, q.disneyland_tab_indicator_color),
    DISNEYLAND_CALIFORNIA(t.disneyland_california_park, "336894;entityType=theme-park", t.icon_california_adventure, r.californiaadventure_color, r.californiaadventure_outline, q.californiaadventure_tab_indicator_color),
    DOWNTOWN_DISNEY(t.disneyland_downtown, "336978;entityType=Entertainment-Venue", t.icon_downtown_disney);

    private String facilityId;
    private int iconResourceId;
    private int nameResourceId;
    private int selectedTodaysInfoIcon;
    private int todaysInfoTabIndicatorColor;
    private int unselectedTodaysInfoIcon;

    ParkHourEntries(int i, String str, int i2, int i3, int i4, int i5) {
        this.facilityId = str;
        this.iconResourceId = i2;
        this.nameResourceId = i;
        this.selectedTodaysInfoIcon = i3;
        this.unselectedTodaysInfoIcon = i4;
        this.todaysInfoTabIndicatorColor = i5;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getIconResourceId() {
        return this.iconResourceId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }

    public int getSelectedTodaysInfoIcon() {
        return this.selectedTodaysInfoIcon;
    }

    public int getTodaysInfoTabIndicatorColor() {
        return this.todaysInfoTabIndicatorColor;
    }

    public int getUnselectedTodaysInfoIcon() {
        return this.unselectedTodaysInfoIcon;
    }

    ParkHourEntries(int i, String str, int i2) {
        this(i, str, i2, -1, -1, -1);
    }
}
