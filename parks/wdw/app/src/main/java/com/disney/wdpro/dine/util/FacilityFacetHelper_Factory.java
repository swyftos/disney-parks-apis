package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.facilityui.manager.k;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class FacilityFacetHelper_Factory implements jm0.e<FacilityFacetHelper> {
    private final j<Context> contextProvider;
    private final j<k> facetCategoryConfigProvider;

    private FacilityFacetHelper_Factory(j<Context> jVar, j<k> jVar2) {
        this.contextProvider = jVar;
        this.facetCategoryConfigProvider = jVar2;
    }

    public static FacilityFacetHelper_Factory create(j<Context> jVar, j<k> jVar2) {
        return new FacilityFacetHelper_Factory(jVar, jVar2);
    }

    public static FacilityFacetHelper newInstance(Context context, k kVar) {
        return new FacilityFacetHelper(context, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityFacetHelper m159get() {
        return newInstance((Context) this.contextProvider.get(), (k) this.facetCategoryConfigProvider.get());
    }
}
