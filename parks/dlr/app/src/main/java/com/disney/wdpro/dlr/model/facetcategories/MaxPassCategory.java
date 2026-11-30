package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum MaxPassCategory implements j {
    MAX_PASS(j.a.MAX_PASS, t.max_pass_facet_id);

    private j.a categoryType;
    private int valueResourceId;

    MaxPassCategory(j.a aVar, int i) {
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
