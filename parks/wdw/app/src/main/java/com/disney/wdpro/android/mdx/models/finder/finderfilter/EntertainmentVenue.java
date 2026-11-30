package com.disney.wdpro.android.mdx.models.finder.finderfilter;

import gp.b0;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum EntertainmentVenue implements b0 {
    DISNEY_SPRINGS(k.disney_springs, "10460;entityType=Entertainment-Venue", k.disney_springs_api_location_name),
    BOARDWALK(k.boardwalk, "80008259;entityType=Entertainment-Venue", 0),
    ESPN_SPORTS_COMPLEX(k.epsn_wide_world_sports_complex, "80008033;entityType=Entertainment-Venue", k.espn_world_wide_sports_api_location_name);

    private int apiNameResourceId;
    private String facilityId;
    private int nameResourceId;

    EntertainmentVenue(int i, String str, int i2) {
        this.nameResourceId = i;
        this.facilityId = str;
        this.apiNameResourceId = i2;
    }

    public int getApiNameResourceId() {
        return this.apiNameResourceId;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
