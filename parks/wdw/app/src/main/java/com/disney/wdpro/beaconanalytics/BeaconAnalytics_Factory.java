package com.disney.wdpro.beaconanalytics;

import android.content.Context;
import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.BeaconMonitor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class BeaconAnalytics_Factory implements e<BeaconAnalytics> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<BeaconAnalyticsEnvironment> beaconAnalyticsEnvironmentProvider;
    private final j<BeaconConfig> beaconConfigProvider;
    private final j<BeaconMonitor> beaconMonitorProvider;
    private final j<Context> contextProvider;
    private final j<x> httpApiClientProvider;

    private BeaconAnalytics_Factory(j<Context> jVar, j<BeaconConfig> jVar2, j<BeaconMonitor> jVar3, j<AuthenticationManager> jVar4, j<x> jVar5, j<BeaconAnalyticsEnvironment> jVar6) {
        this.contextProvider = jVar;
        this.beaconConfigProvider = jVar2;
        this.beaconMonitorProvider = jVar3;
        this.authManagerProvider = jVar4;
        this.httpApiClientProvider = jVar5;
        this.beaconAnalyticsEnvironmentProvider = jVar6;
    }

    public static BeaconAnalytics_Factory create(j<Context> jVar, j<BeaconConfig> jVar2, j<BeaconMonitor> jVar3, j<AuthenticationManager> jVar4, j<x> jVar5, j<BeaconAnalyticsEnvironment> jVar6) {
        return new BeaconAnalytics_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static BeaconAnalytics newInstance(Context context, BeaconConfig beaconConfig, BeaconMonitor beaconMonitor, AuthenticationManager authenticationManager, x xVar, BeaconAnalyticsEnvironment beaconAnalyticsEnvironment) {
        return new BeaconAnalytics(context, beaconConfig, beaconMonitor, authenticationManager, xVar, beaconAnalyticsEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BeaconAnalytics m27get() {
        return newInstance((Context) this.contextProvider.get(), (BeaconConfig) this.beaconConfigProvider.get(), (BeaconMonitor) this.beaconMonitorProvider.get(), (AuthenticationManager) this.authManagerProvider.get(), (x) this.httpApiClientProvider.get(), (BeaconAnalyticsEnvironment) this.beaconAnalyticsEnvironmentProvider.get());
    }
}
