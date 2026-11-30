package com.disney.wdpro.beaconservices.service;

import com.disney.wdpro.beaconservices.manager.BeaconMonitor;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class BeaconGeofenceTransitionWorker_MembersInjector implements b<BeaconGeofenceTransitionWorker> {
    private final j<BeaconMonitor> beaconMonitorProvider;
    private final j<GeofenceManager> geofenceManagerProvider;

    private BeaconGeofenceTransitionWorker_MembersInjector(j<GeofenceManager> jVar, j<BeaconMonitor> jVar2) {
        this.geofenceManagerProvider = jVar;
        this.beaconMonitorProvider = jVar2;
    }

    public static b<BeaconGeofenceTransitionWorker> create(j<GeofenceManager> jVar, j<BeaconMonitor> jVar2) {
        return new BeaconGeofenceTransitionWorker_MembersInjector(jVar, jVar2);
    }

    public static void injectBeaconMonitor(BeaconGeofenceTransitionWorker beaconGeofenceTransitionWorker, BeaconMonitor beaconMonitor) {
        beaconGeofenceTransitionWorker.beaconMonitor = beaconMonitor;
    }

    public static void injectGeofenceManager(BeaconGeofenceTransitionWorker beaconGeofenceTransitionWorker, GeofenceManager geofenceManager) {
        beaconGeofenceTransitionWorker.geofenceManager = geofenceManager;
    }

    public void injectMembers(BeaconGeofenceTransitionWorker beaconGeofenceTransitionWorker) {
        injectGeofenceManager(beaconGeofenceTransitionWorker, (GeofenceManager) this.geofenceManagerProvider.get());
        injectBeaconMonitor(beaconGeofenceTransitionWorker, (BeaconMonitor) this.beaconMonitorProvider.get());
    }
}
