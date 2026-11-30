package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandlerImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideLocationServiceEventHandlerFactory implements e<LocationServicesEventHandler> {
    private final j<LocationServicesEventHandlerImpl> locationServicesEventHandlerImplProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideLocationServiceEventHandlerFactory(LocationRegionsModule locationRegionsModule, j<LocationServicesEventHandlerImpl> jVar) {
        this.module = locationRegionsModule;
        this.locationServicesEventHandlerImplProvider = jVar;
    }

    public static LocationRegionsModule_ProvideLocationServiceEventHandlerFactory create(LocationRegionsModule locationRegionsModule, j<LocationServicesEventHandlerImpl> jVar) {
        return new LocationRegionsModule_ProvideLocationServiceEventHandlerFactory(locationRegionsModule, jVar);
    }

    public static LocationServicesEventHandler provideLocationServiceEventHandler(LocationRegionsModule locationRegionsModule, LocationServicesEventHandlerImpl locationServicesEventHandlerImpl) {
        return (LocationServicesEventHandler) i.e(locationRegionsModule.provideLocationServiceEventHandler(locationServicesEventHandlerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesEventHandler m408get() {
        return provideLocationServiceEventHandler(this.module, (LocationServicesEventHandlerImpl) this.locationServicesEventHandlerImplProvider.get());
    }
}
