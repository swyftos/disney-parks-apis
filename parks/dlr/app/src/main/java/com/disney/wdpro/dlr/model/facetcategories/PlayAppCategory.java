package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum PlayAppCategory implements j {
    HIDE_MAP(j.a.HIDE_MAP, t.hide_map_facet_id),
    PLAY_APP_ENABLED(j.a.PLAY_APP_ENABLED, t.play_enabled_app_facet_id);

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
