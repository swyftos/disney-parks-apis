package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum PhysicalConsiderationsCategoryItem implements j {
    HEALTH_CONCERNS(j.a.HEALTH_CONCERNS, t.health_concerns),
    EXPECTANT_MOTHERS(j.a.EXPECTANT_MOTHERS, t.expectant_mothers);

    private j.a categoryType;
    private int valueResourceId;

    PhysicalConsiderationsCategoryItem(j.a aVar, int i) {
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
