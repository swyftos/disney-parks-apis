package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum AudioToursCategory implements j {
    LISTEN_NOW(j.a.LISTEN_NOW, k.listen_now_facet_id);

    private j.a categoryType;
    private int valueResourceId;

    AudioToursCategory(j.a aVar, int i) {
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
