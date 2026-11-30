package com.disney.wdpro.beaconservices.di;

import com.disney.wdpro.beaconservices.receiver.LocationProviderBroadcastReceiver;
import com.disney.wdpro.beaconservices.service.BeaconGeofenceTransitionWorker;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface BeaconServicesComponent {
    void inject(LocationProviderBroadcastReceiver locationProviderBroadcastReceiver);

    void inject(BeaconGeofenceTransitionWorker beaconGeofenceTransitionWorker);
}
