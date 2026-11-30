package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum HeightCategory implements j {
    ANY_HEIGHT(j.a.ANY_HEIGHT, k.any_height);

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
