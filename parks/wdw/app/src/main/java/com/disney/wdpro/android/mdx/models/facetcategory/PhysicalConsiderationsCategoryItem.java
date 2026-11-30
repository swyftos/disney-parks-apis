package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum PhysicalConsiderationsCategoryItem implements j {
    HEALTH_CONCERNS(j.a.HEALTH_CONCERNS, k.health_concerns),
    EXPECTANT_MOTHERS(j.a.EXPECTANT_MOTHERS, k.expectant_mothers);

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
