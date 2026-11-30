package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MAFacilityFacetInfoProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailsAccessibilitySectionViewTypesProvider_Factory implements e<MADetailsAccessibilitySectionViewTypesProvider> {
    private final j<Context> contextProvider;
    private final j<MAFacilityFacetInfoProvider> facilityFacetsInfoProvider;
    private final j<x> timeProvider;

    private MADetailsAccessibilitySectionViewTypesProvider_Factory(j<Context> jVar, j<MAFacilityFacetInfoProvider> jVar2, j<x> jVar3) {
        this.contextProvider = jVar;
        this.facilityFacetsInfoProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static MADetailsAccessibilitySectionViewTypesProvider_Factory create(j<Context> jVar, j<MAFacilityFacetInfoProvider> jVar2, j<x> jVar3) {
        return new MADetailsAccessibilitySectionViewTypesProvider_Factory(jVar, jVar2, jVar3);
    }

    public static MADetailsAccessibilitySectionViewTypesProvider newInstance(Context context, MAFacilityFacetInfoProvider mAFacilityFacetInfoProvider, x xVar) {
        return new MADetailsAccessibilitySectionViewTypesProvider(context, mAFacilityFacetInfoProvider, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsAccessibilitySectionViewTypesProvider m137get() {
        return newInstance((Context) this.contextProvider.get(), (MAFacilityFacetInfoProvider) this.facilityFacetsInfoProvider.get(), (x) this.timeProvider.get());
    }
}
