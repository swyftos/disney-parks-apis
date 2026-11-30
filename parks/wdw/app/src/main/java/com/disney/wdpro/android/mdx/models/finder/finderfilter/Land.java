package com.disney.wdpro.android.mdx.models.finder.finderfilter;

import gp.b0;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum Land implements b0 {
    STAR_WARS("19025682;entityType=land", k.star_wars_land);

    private String facilityId;
    private int nameResourceId;

    Land(String str, int i) {
        this.facilityId = str;
        this.nameResourceId = i;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
