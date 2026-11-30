package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum PlayAppCategory implements j {
    HIDE_MAP(j.a.HIDE_MAP, k.hide_map_facet_id),
    HIDE_GET_DIRECTION(j.a.HIDE_GET_DIRECTION, k.hide_get_directions_facet_id),
    HIDE_NEXT_BUS(j.a.HIDE_NEXT_BUS, k.hide_next_bus_facet_id),
    PLAY_APP_ENABLED(j.a.PLAY_APP_ENABLED, k.play_app_enabled_facet_id);

    private j.a categoryType;
    private int valueResourceId;

    PlayAppCategory(j.a aVar, int i) {
        this.categoryType = aVar;
        this.valueResourceId = i;
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
