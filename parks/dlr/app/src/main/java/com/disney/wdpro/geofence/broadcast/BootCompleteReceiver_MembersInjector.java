package com.disney.wdpro.geofence.broadcast;

import com.disney.wdpro.geofence.GeofenceManager;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class BootCompleteReceiver_MembersInjector implements b<BootCompleteReceiver> {
    private final j<GeofenceManager> geofenceManagerProvider;

    private BootCompleteReceiver_MembersInjector(j<GeofenceManager> jVar) {
        this.geofenceManagerProvider = jVar;
    }

    public static b<BootCompleteReceiver> create(j<GeofenceManager> jVar) {
        return new BootCompleteReceiver_MembersInjector(jVar);
    }

    public static void injectGeofenceManager(BootCompleteReceiver bootCompleteReceiver, GeofenceManager geofenceManager) {
        bootCompleteReceiver.geofenceManager = geofenceManager;
    }

    public void injectMembers(BootCompleteReceiver bootCompleteReceiver) {
        injectGeofenceManager(bootCompleteReceiver, (GeofenceManager) this.geofenceManagerProvider.get());
    }
}
