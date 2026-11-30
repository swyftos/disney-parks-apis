package com.disney.wdpro.beaconanalytics.models;

import com.disney.wdpro.beaconanalytics.BeaconAnalytics;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class ConnectivityChangeReceiver_MembersInjector implements b<ConnectivityChangeReceiver> {
    private final j<BeaconAnalytics> beaconAnalyticsProvider;

    private ConnectivityChangeReceiver_MembersInjector(j<BeaconAnalytics> jVar) {
        this.beaconAnalyticsProvider = jVar;
    }

    public static b<ConnectivityChangeReceiver> create(j<BeaconAnalytics> jVar) {
        return new ConnectivityChangeReceiver_MembersInjector(jVar);
    }

    public static void injectBeaconAnalytics(ConnectivityChangeReceiver connectivityChangeReceiver, BeaconAnalytics beaconAnalytics) {
        connectivityChangeReceiver.beaconAnalytics = beaconAnalytics;
    }

    public void injectMembers(ConnectivityChangeReceiver connectivityChangeReceiver) {
        injectBeaconAnalytics(connectivityChangeReceiver, (BeaconAnalytics) this.beaconAnalyticsProvider.get());
    }
}
