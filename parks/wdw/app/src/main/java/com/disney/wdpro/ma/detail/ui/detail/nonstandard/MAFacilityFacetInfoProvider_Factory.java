package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;

/* JADX INFO: loaded from: classes8.dex */
public final class MAFacilityFacetInfoProvider_Factory implements jm0.e<MAFacilityFacetInfoProvider> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facilityCategoryConfigProvider;
    private final jm0.j<ParkDestinationSpecificHandler> parkDestinationHandlerProvider;

    private MAFacilityFacetInfoProvider_Factory(jm0.j<com.disney.wdpro.facilityui.manager.k> jVar, jm0.j<Context> jVar2, jm0.j<ParkDestinationSpecificHandler> jVar3) {
        this.facilityCategoryConfigProvider = jVar;
        this.contextProvider = jVar2;
        this.parkDestinationHandlerProvider = jVar3;
    }

    public static MAFacilityFacetInfoProvider_Factory create(jm0.j<com.disney.wdpro.facilityui.manager.k> jVar, jm0.j<Context> jVar2, jm0.j<ParkDestinationSpecificHandler> jVar3) {
        return new MAFacilityFacetInfoProvider_Factory(jVar, jVar2, jVar3);
    }

    public static MAFacilityFacetInfoProvider newInstance(com.disney.wdpro.facilityui.manager.k kVar, Context context, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        return new MAFacilityFacetInfoProvider(kVar, context, parkDestinationSpecificHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityFacetInfoProvider m109get() {
        return newInstance((com.disney.wdpro.facilityui.manager.k) this.facilityCategoryConfigProvider.get(), (Context) this.contextProvider.get(), (ParkDestinationSpecificHandler) this.parkDestinationHandlerProvider.get());
    }
}
