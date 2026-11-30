package com.disney.wdpro.smed_ui.create_party.model;

import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.smed_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public enum ThemePark implements Property {
    DISNEYLAND_PARK(R.string.harmony_shanghai_disneyland_park, "desShanghaiDisneyland;entityType=theme-park;destination=shdr", R.drawable.parkhours_shdr);

    private String facilityId;
    private int iconResourceId;
    private int nameResourceId;

    ThemePark(int i, String str, int i2) {
        this.facilityId = str;
        this.iconResourceId = i2;
        this.nameResourceId = i;
    }

    @Override // com.disney.wdpro.facilityui.model.Property
    public String getFacilityId() {
        return this.facilityId;
    }

    public int getIconId() {
        return this.iconResourceId;
    }

    @Override // com.disney.wdpro.facilityui.model.Property
    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
