package com.disney.wdpro.android.mdx.models.finder.finderfilter;

import com.google.android.gms.maps.model.LatLngBounds;
import com.google.common.base.p;
import com.google.common.base.s;
import gp.b0;
import jl.a;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum ThemePark implements b0 {
    MAGIC_KINGDOM("80007944", k.magic_kingdom_label, k.magic_kingdom_api_location_name, a.b.MAGIC_KINGDOM_BOUNDS),
    EPCOT("80007838", k.epcot_label, k.epcot_api_location_name, a.b.EPCOT_BOUNDS),
    HOLLYWOOD_STUDIO("80007998", k.hollywood_studios_label, k.hollywood_studios_api_location_name, a.b.HOLLYWOOD_STUDIO_BOUNDS),
    ANIMAL_KINGDOM("80007823", k.animal_kingdom_label, k.animal_kingdom_api_location_name, a.b.ANIMAL_KINGDOM_BOUNDS);

    private int apiNameResourceId;
    private LatLngBounds bounds;
    private String facilityId;
    private int nameResourceId;

    ThemePark(String str, int i, int i2, LatLngBounds latLngBounds) {
        this.facilityId = str;
        this.nameResourceId = i;
        this.apiNameResourceId = i2;
        this.bounds = latLngBounds;
    }

    public static p<ThemePark> findById(String str) {
        s.s(str);
        p<ThemePark> pVarA = p.a();
        for (ThemePark themePark : values()) {
            if (themePark.getFacilityId().equalsIgnoreCase(str)) {
                pVarA = p.e(themePark);
            }
        }
        return pVarA;
    }

    public int getApiNameResourceId() {
        return this.apiNameResourceId;
    }

    public LatLngBounds getBounds() {
        return this.bounds;
    }

    public String getFacilityId() {
        return this.facilityId + ";entityType=theme-park";
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
