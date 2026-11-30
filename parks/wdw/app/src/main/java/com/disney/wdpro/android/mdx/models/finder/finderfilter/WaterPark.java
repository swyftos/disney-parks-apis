package com.disney.wdpro.android.mdx.models.finder.finderfilter;

import gp.b0;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum WaterPark implements b0 {
    TYPHOON_LAGOON(k.typhoon_lagoon_label, "80007981;entityType=water-park"),
    BLIZZARD_BEACH(k.blizzard_beach_label, "80007834;entityType=water-park");

    private String facilityId;
    private int nameResourceId;

    WaterPark(int i, String str) {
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
