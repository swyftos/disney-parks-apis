package com.disney.wdpro.dinecheckin.walkup;

import android.content.Context;
import com.disney.wdpro.facilityui.manager.k;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class FacilityFacetUtil_Factory implements jm0.e<FacilityFacetUtil> {
    private final j<Context> contextProvider;
    private final j<k> facetCategoryConfigProvider;

    private FacilityFacetUtil_Factory(j<Context> jVar, j<k> jVar2) {
        this.contextProvider = jVar;
        this.facetCategoryConfigProvider = jVar2;
    }

    public static FacilityFacetUtil_Factory create(j<Context> jVar, j<k> jVar2) {
        return new FacilityFacetUtil_Factory(jVar, jVar2);
    }

    public static FacilityFacetUtil newInstance(Context context, k kVar) {
        return new FacilityFacetUtil(context, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityFacetUtil m172get() {
        return newInstance((Context) this.contextProvider.get(), (k) this.facetCategoryConfigProvider.get());
    }
}
