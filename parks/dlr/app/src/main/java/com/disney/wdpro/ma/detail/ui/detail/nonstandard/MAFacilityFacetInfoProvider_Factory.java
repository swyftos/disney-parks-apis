package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAFacilityFacetInfoProvider_Factory implements tk0.e<MAFacilityFacetInfoProvider> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facilityCategoryConfigProvider;
    private final tk0.j<ParkDestinationSpecificHandler> parkDestinationHandlerProvider;

    private MAFacilityFacetInfoProvider_Factory(tk0.j<com.disney.wdpro.facilityui.manager.i> jVar, tk0.j<Context> jVar2, tk0.j<ParkDestinationSpecificHandler> jVar3) {
        this.facilityCategoryConfigProvider = jVar;
        this.contextProvider = jVar2;
        this.parkDestinationHandlerProvider = jVar3;
    }

    public static MAFacilityFacetInfoProvider_Factory create(tk0.j<com.disney.wdpro.facilityui.manager.i> jVar, tk0.j<Context> jVar2, tk0.j<ParkDestinationSpecificHandler> jVar3) {
        return new MAFacilityFacetInfoProvider_Factory(jVar, jVar2, jVar3);
    }

    public static MAFacilityFacetInfoProvider newInstance(com.disney.wdpro.facilityui.manager.i iVar, Context context, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        return new MAFacilityFacetInfoProvider(iVar, context, parkDestinationSpecificHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityFacetInfoProvider m109get() {
        return newInstance((com.disney.wdpro.facilityui.manager.i) this.facilityCategoryConfigProvider.get(), (Context) this.contextProvider.get(), (ParkDestinationSpecificHandler) this.parkDestinationHandlerProvider.get());
    }
}
