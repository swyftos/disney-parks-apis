package ew;

import au.a0;
import pv.g0;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum g implements a0 {
    DISNEYLAND_PARK(j0.hong_kong_disneyland_park, "desHongKongDisneyland;entityType=theme-park;destination=hkdl", g0.parkhours_hkdl);

    private final String facilityId;
    private final int iconResourceId;
    private final int nameResourceId;

    g(int i, String str, int i2) {
        this.facilityId = str;
        this.iconResourceId = i2;
        this.nameResourceId = i;
    }

    @Override // au.a0
    public String getFacilityId() {
        return this.facilityId;
    }

    public int getIconId() {
        return this.iconResourceId;
    }

    @Override // au.a0
    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
