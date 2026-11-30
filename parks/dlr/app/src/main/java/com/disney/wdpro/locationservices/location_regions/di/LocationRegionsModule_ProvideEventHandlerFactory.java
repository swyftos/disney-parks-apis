package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventDebugHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsModule_ProvideEventHandlerFactory implements e<DisneyLocationEventHandler> {
    private final j<DisneyLocationEventDebugHandler> eventDebugHandlerProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideEventHandlerFactory(LocationRegionsModule locationRegionsModule, j<DisneyLocationEventDebugHandler> jVar) {
        this.module = locationRegionsModule;
        this.eventDebugHandlerProvider = jVar;
    }

    public static LocationRegionsModule_ProvideEventHandlerFactory create(LocationRegionsModule locationRegionsModule, j<DisneyLocationEventDebugHandler> jVar) {
        return new LocationRegionsModule_ProvideEventHandlerFactory(locationRegionsModule, jVar);
    }

    public static DisneyLocationEventHandler provideEventHandler(LocationRegionsModule locationRegionsModule, DisneyLocationEventDebugHandler disneyLocationEventDebugHandler) {
        return (DisneyLocationEventHandler) i.e(locationRegionsModule.provideEventHandler(disneyLocationEventDebugHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationEventHandler m139get() {
        return provideEventHandler(this.module, (DisneyLocationEventDebugHandler) this.eventDebugHandlerProvider.get());
    }
}
