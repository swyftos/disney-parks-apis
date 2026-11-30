package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideLocationEventLoggerFactory implements e<DisneyLocationEventLogger> {
    private final j<Set<DisneyLocationEventHandler>> eventHandlersProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideLocationEventLoggerFactory(LocationRegionsModule locationRegionsModule, j<Set<DisneyLocationEventHandler>> jVar) {
        this.module = locationRegionsModule;
        this.eventHandlersProvider = jVar;
    }

    public static LocationRegionsModule_ProvideLocationEventLoggerFactory create(LocationRegionsModule locationRegionsModule, j<Set<DisneyLocationEventHandler>> jVar) {
        return new LocationRegionsModule_ProvideLocationEventLoggerFactory(locationRegionsModule, jVar);
    }

    public static DisneyLocationEventLogger provideLocationEventLogger(LocationRegionsModule locationRegionsModule, Set<DisneyLocationEventHandler> set) {
        return (DisneyLocationEventLogger) i.e(locationRegionsModule.provideLocationEventLogger(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationEventLogger m406get() {
        return provideLocationEventLogger(this.module, (Set) this.eventHandlersProvider.get());
    }
}
