package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAFacilityFacetInfoProvider_Factory implements dl0.e<MAFacilityFacetInfoProvider> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qt.h> facilityCategoryConfigProvider;
    private final dl0.j<ParkDestinationSpecificHandler> parkDestinationHandlerProvider;

    private MAFacilityFacetInfoProvider_Factory(dl0.j<qt.h> jVar, dl0.j<Context> jVar2, dl0.j<ParkDestinationSpecificHandler> jVar3) {
        this.facilityCategoryConfigProvider = jVar;
        this.contextProvider = jVar2;
        this.parkDestinationHandlerProvider = jVar3;
    }

    public static MAFacilityFacetInfoProvider_Factory create(dl0.j<qt.h> jVar, dl0.j<Context> jVar2, dl0.j<ParkDestinationSpecificHandler> jVar3) {
        return new MAFacilityFacetInfoProvider_Factory(jVar, jVar2, jVar3);
    }

    public static MAFacilityFacetInfoProvider newInstance(qt.h hVar, Context context, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        return new MAFacilityFacetInfoProvider(hVar, context, parkDestinationSpecificHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityFacetInfoProvider m109get() {
        return newInstance((qt.h) this.facilityCategoryConfigProvider.get(), (Context) this.contextProvider.get(), (ParkDestinationSpecificHandler) this.parkDestinationHandlerProvider.get());
    }
}
