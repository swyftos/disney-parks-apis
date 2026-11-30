package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.facilityui.manager.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FacilityFacetHelper_Factory implements tk0.e<FacilityFacetHelper> {
    private final j<Context> contextProvider;
    private final j<i> facetCategoryConfigProvider;

    private FacilityFacetHelper_Factory(j<Context> jVar, j<i> jVar2) {
        this.contextProvider = jVar;
        this.facetCategoryConfigProvider = jVar2;
    }

    public static FacilityFacetHelper_Factory create(j<Context> jVar, j<i> jVar2) {
        return new FacilityFacetHelper_Factory(jVar, jVar2);
    }

    public static FacilityFacetHelper newInstance(Context context, i iVar) {
        return new FacilityFacetHelper(context, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityFacetHelper m595get() {
        return newInstance((Context) this.contextProvider.get(), (i) this.facetCategoryConfigProvider.get());
    }
}
