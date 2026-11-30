package com.disney.wdpro.dlr.beacon;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.beaconanalytics.BeaconAnalytics;
import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dlr.DLRApplication;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import javax.inject.Inject;
import javax.inject.Singleton;
import pn0.i;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
public class a {
    private static final String APP_VERSION = "appVersion";
    private static final String TAG = "a";
    private i adobeBeaconNotifier;

    @Inject
    k analyticsHelper;
    private final BeaconAnalytics beaconAnalytics;
    private final BeaconConfig beaconConfig;
    private final GeofenceManager beaconGeofenceManager;
    private final Context context;
    private final MbleSecretConfig mbleSecretConfig;

    @Inject
    n parkAppConfiguration;
    private final Vendomatic vendomatic;

    @Inject
    public a(Context context, GeofenceManager geofenceManager, BeaconConfig beaconConfig, BeaconAnalytics beaconAnalytics, Vendomatic vendomatic, MbleSecretConfig mbleSecretConfig) {
        this.context = context.getApplicationContext();
        this.beaconGeofenceManager = geofenceManager;
        this.beaconConfig = beaconConfig;
        this.beaconAnalytics = beaconAnalytics;
        this.vendomatic = vendomatic;
        this.mbleSecretConfig = mbleSecretConfig;
    }

    public void a(DLRApplication dLRApplication) {
    }
}
