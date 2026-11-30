package com.disney.wdpro.beaconservices.receiver;

import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class LocationProviderBroadcastReceiver_MembersInjector implements b<LocationProviderBroadcastReceiver> {
    private final j<GeofenceManager> geofenceManagerProvider;

    private LocationProviderBroadcastReceiver_MembersInjector(j<GeofenceManager> jVar) {
        this.geofenceManagerProvider = jVar;
    }

    public static b<LocationProviderBroadcastReceiver> create(j<GeofenceManager> jVar) {
        return new LocationProviderBroadcastReceiver_MembersInjector(jVar);
    }

    public static void injectGeofenceManager(LocationProviderBroadcastReceiver locationProviderBroadcastReceiver, GeofenceManager geofenceManager) {
        locationProviderBroadcastReceiver.geofenceManager = geofenceManager;
    }

    public void injectMembers(LocationProviderBroadcastReceiver locationProviderBroadcastReceiver) {
        injectGeofenceManager(locationProviderBroadcastReceiver, (GeofenceManager) this.geofenceManagerProvider.get());
    }
}
