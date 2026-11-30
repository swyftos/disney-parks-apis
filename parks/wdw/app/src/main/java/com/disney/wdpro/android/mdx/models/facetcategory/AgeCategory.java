package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum AgeCategory implements j {
    ALL_AGES(j.a.ALL_AGES, k.all_ages);

    private j.a categoryType;
    private int valueResourceId;

    AgeCategory(j.a aVar, int i) {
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
