package ew;

import au.z;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum e implements z {
    DISNEYLAND_PARK(j0.hong_kong_disneyland_park, "desHongKongDisneyland;entityType=theme-park;destination=hkdl", j0.icon_hong_kong_disney);

    private final String facilityId;
    private final int iconResourceId;
    private final int nameResourceId;

    e(int i, String str, int i2) {
        this.facilityId = str;
        this.iconResourceId = i2;
        this.nameResourceId = i;
    }

    @Override // au.a0
    public String getFacilityId() {
        return this.facilityId;
    }

    @Override // au.z
    public int getIconResourceId() {
        return this.iconResourceId;
    }

    @Override // au.a0
    public int getNameResourceId() {
        return this.nameResourceId;
    }

    @Override // au.z
    public /* bridge */ /* synthetic */ int getSelectedTodaysInfoIcon() {
        return super.getSelectedTodaysInfoIcon();
    }

    @Override // au.z
    public /* bridge */ /* synthetic */ int getTodaysInfoTabIndicatorColor() {
        return super.getTodaysInfoTabIndicatorColor();
    }

    @Override // au.z
    public /* bridge */ /* synthetic */ int getUnselectedTodaysInfoIcon() {
        return super.getUnselectedTodaysInfoIcon();
    }
}
