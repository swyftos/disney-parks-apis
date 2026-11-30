package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public DisneyLocationEventLogger m144get() {
        return provideLocationEventLogger(this.module, (Set) this.eventHandlersProvider.get());
    }
}
