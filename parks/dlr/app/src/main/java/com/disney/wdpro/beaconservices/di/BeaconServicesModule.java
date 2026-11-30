package com.disney.wdpro.beaconservices.di;

import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.BeaconConfigImpl;
import com.disney.wdpro.beaconservices.manager.BeaconMonitor;
import com.disney.wdpro.beaconservices.manager.BeaconMonitorImpl;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import com.disney.wdpro.beaconservices.manager.GeofenceManagerImpl;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class BeaconServicesModule {
    @Singleton
    BeaconConfig provideBeaconConfig(BeaconConfigImpl beaconConfigImpl) {
        return beaconConfigImpl;
    }

    @Singleton
    BeaconMonitor provideBeaconMonitor(BeaconMonitorImpl beaconMonitorImpl) {
        return beaconMonitorImpl;
    }

    @Singleton
    GeofenceManager provideGeofenceManager(GeofenceManagerImpl geofenceManagerImpl) {
        return geofenceManagerImpl;
    }
}
