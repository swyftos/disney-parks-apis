package com.disney.wdpro.dinecheckin.walkup;

import android.content.Context;
import com.disney.wdpro.facilityui.manager.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class FacilityFacetUtil_Factory implements tk0.e<FacilityFacetUtil> {
    private final j<Context> contextProvider;
    private final j<i> facetCategoryConfigProvider;

    private FacilityFacetUtil_Factory(j<Context> jVar, j<i> jVar2) {
        this.contextProvider = jVar;
        this.facetCategoryConfigProvider = jVar2;
    }

    public static FacilityFacetUtil_Factory create(j<Context> jVar, j<i> jVar2) {
        return new FacilityFacetUtil_Factory(jVar, jVar2);
    }

    public static FacilityFacetUtil newInstance(Context context, i iVar) {
        return new FacilityFacetUtil(context, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityFacetUtil m172get() {
        return newInstance((Context) this.contextProvider.get(), (i) this.facetCategoryConfigProvider.get());
    }
}
