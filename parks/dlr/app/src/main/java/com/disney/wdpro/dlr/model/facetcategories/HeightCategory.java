package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum HeightCategory implements j {
    ANY_HEIGHT(j.a.ANY_HEIGHT, t.any_height);

    private j.a categoryType;
    private int valueResourceId;

    HeightCategory(j.a aVar, int i) {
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
