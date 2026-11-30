package com.disney.wdpro.beaconanalytics;

import android.content.Context;
import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.BeaconMonitor;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class BeaconAnalytics_Factory implements e<BeaconAnalytics> {
    private final j<f> authManagerProvider;
    private final j<BeaconAnalyticsEnvironment> beaconAnalyticsEnvironmentProvider;
    private final j<BeaconConfig> beaconConfigProvider;
    private final j<BeaconMonitor> beaconMonitorProvider;
    private final j<Context> contextProvider;
    private final j<y> httpApiClientProvider;

    private BeaconAnalytics_Factory(j<Context> jVar, j<BeaconConfig> jVar2, j<BeaconMonitor> jVar3, j<f> jVar4, j<y> jVar5, j<BeaconAnalyticsEnvironment> jVar6) {
        this.contextProvider = jVar;
        this.beaconConfigProvider = jVar2;
        this.beaconMonitorProvider = jVar3;
        this.authManagerProvider = jVar4;
        this.httpApiClientProvider = jVar5;
        this.beaconAnalyticsEnvironmentProvider = jVar6;
    }

    public static BeaconAnalytics_Factory create(j<Context> jVar, j<BeaconConfig> jVar2, j<BeaconMonitor> jVar3, j<f> jVar4, j<y> jVar5, j<BeaconAnalyticsEnvironment> jVar6) {
        return new BeaconAnalytics_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static BeaconAnalytics newInstance(Context context, BeaconConfig beaconConfig, BeaconMonitor beaconMonitor, f fVar, y yVar, BeaconAnalyticsEnvironment beaconAnalyticsEnvironment) {
        return new BeaconAnalytics(context, beaconConfig, beaconMonitor, fVar, yVar, beaconAnalyticsEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BeaconAnalytics m257get() {
        return newInstance((Context) this.contextProvider.get(), (BeaconConfig) this.beaconConfigProvider.get(), (BeaconMonitor) this.beaconMonitorProvider.get(), (f) this.authManagerProvider.get(), (y) this.httpApiClientProvider.get(), (BeaconAnalyticsEnvironment) this.beaconAnalyticsEnvironmentProvider.get());
    }
}
