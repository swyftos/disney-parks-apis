package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.r;
import com.disney.wdpro.dlr.t;
import ro.a0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum ThemePark implements a0 {
    DISNEYLAND_PARK(t.disneyland_park, "330339;entityType=theme-park", r.parkhours_dlr),
    DISNEYLAND_CALIFORNIA(t.disneyland_california_park, "336894;entityType=theme-park", r.parkhours_cal);

    private String facilityId;
    private int iconResourceId;
    private int nameResourceId;

    ThemePark(int i, String str, int i2) {
        this.facilityId = str;
        this.iconResourceId = i2;
        this.nameResourceId = i;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getIconId() {
        return this.iconResourceId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
