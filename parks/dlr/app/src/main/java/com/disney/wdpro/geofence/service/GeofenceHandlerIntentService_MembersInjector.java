package com.disney.wdpro.geofence.service;

import com.disney.wdpro.geofence.GeofenceManager;
import com.disney.wdpro.geofence.handler.GeofenceHandler;
import com.disney.wdpro.geofence.service.event.GeofencingEventWrapper;
import java.util.Map;
import java.util.Set;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceHandlerIntentService_MembersInjector implements b<GeofenceHandlerIntentService> {
    private final j<Set<GeofenceHandler>> genericGeofenceHandlersProvider;
    private final j<Map<String, GeofenceHandler>> geofenceHandlersProvider;
    private final j<GeofenceManager> geofenceManagerProvider;
    private final j<GeofencingEventWrapper> geofencingEventProvider;

    private GeofenceHandlerIntentService_MembersInjector(j<Map<String, GeofenceHandler>> jVar, j<Set<GeofenceHandler>> jVar2, j<GeofenceManager> jVar3, j<GeofencingEventWrapper> jVar4) {
        this.geofenceHandlersProvider = jVar;
        this.genericGeofenceHandlersProvider = jVar2;
        this.geofenceManagerProvider = jVar3;
        this.geofencingEventProvider = jVar4;
    }

    public static b<GeofenceHandlerIntentService> create(j<Map<String, GeofenceHandler>> jVar, j<Set<GeofenceHandler>> jVar2, j<GeofenceManager> jVar3, j<GeofencingEventWrapper> jVar4) {
        return new GeofenceHandlerIntentService_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectGenericGeofenceHandlers(GeofenceHandlerIntentService geofenceHandlerIntentService, Set<GeofenceHandler> set) {
        geofenceHandlerIntentService.genericGeofenceHandlers = set;
    }

    public static void injectGeofenceHandlers(GeofenceHandlerIntentService geofenceHandlerIntentService, Map<String, GeofenceHandler> map) {
        geofenceHandlerIntentService.geofenceHandlers = map;
    }

    public static void injectGeofenceManager(GeofenceHandlerIntentService geofenceHandlerIntentService, GeofenceManager geofenceManager) {
        geofenceHandlerIntentService.geofenceManager = geofenceManager;
    }

    public static void injectGeofencingEvent(GeofenceHandlerIntentService geofenceHandlerIntentService, GeofencingEventWrapper geofencingEventWrapper) {
        geofenceHandlerIntentService.geofencingEvent = geofencingEventWrapper;
    }

    public void injectMembers(GeofenceHandlerIntentService geofenceHandlerIntentService) {
        injectGeofenceHandlers(geofenceHandlerIntentService, (Map) this.geofenceHandlersProvider.get());
        injectGenericGeofenceHandlers(geofenceHandlerIntentService, (Set) this.genericGeofenceHandlersProvider.get());
        injectGeofenceManager(geofenceHandlerIntentService, (GeofenceManager) this.geofenceManagerProvider.get());
        injectGeofencingEvent(geofenceHandlerIntentService, (GeofencingEventWrapper) this.geofencingEventProvider.get());
    }
}
