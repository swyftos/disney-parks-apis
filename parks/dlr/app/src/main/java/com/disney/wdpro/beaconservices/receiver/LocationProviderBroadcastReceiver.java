package com.disney.wdpro.beaconservices.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.disney.wdpro.beaconanalytics.models.ReportConfig;
import com.disney.wdpro.beaconservices.di.BeaconServicesComponentProvider;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class LocationProviderBroadcastReceiver extends BroadcastReceiver {

    @Inject
    GeofenceManager geofenceManager;

    public interface AvailabilityCallback {
        void onLocationProviderEnabled(boolean z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null || !action.equals("android.location.PROVIDERS_CHANGED")) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof BeaconServicesComponentProvider) {
            ((BeaconServicesComponentProvider) applicationContext).getBeaconServicesComponent().inject(this);
        }
        GeofenceManager geofenceManager = this.geofenceManager;
        if (geofenceManager == null || !(geofenceManager instanceof AvailabilityCallback)) {
            return;
        }
        ((AvailabilityCallback) this.geofenceManager).onLocationProviderEnabled(((LocationManager) applicationContext.getSystemService(ReportConfig.Values.LOCATION)).isProviderEnabled("gps"));
    }
}
