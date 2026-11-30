package com.disney.wdpro.dlr.beacon;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.beaconanalytics.BeaconAnalytics;
import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements e<a> {
    private final j<k> analyticsHelperProvider;
    private final j<BeaconAnalytics> beaconAnalyticsProvider;
    private final j<BeaconConfig> beaconConfigProvider;
    private final j<GeofenceManager> beaconGeofenceManagerProvider;
    private final j<Context> contextProvider;
    private final j<MbleSecretConfig> mbleSecretConfigProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<Vendomatic> vendomaticProvider;

    private b(j<Context> jVar, j<GeofenceManager> jVar2, j<BeaconConfig> jVar3, j<BeaconAnalytics> jVar4, j<Vendomatic> jVar5, j<MbleSecretConfig> jVar6, j<k> jVar7, j<n> jVar8) {
        this.contextProvider = jVar;
        this.beaconGeofenceManagerProvider = jVar2;
        this.beaconConfigProvider = jVar3;
        this.beaconAnalyticsProvider = jVar4;
        this.vendomaticProvider = jVar5;
        this.mbleSecretConfigProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
    }

    public static b a(j<Context> jVar, j<GeofenceManager> jVar2, j<BeaconConfig> jVar3, j<BeaconAnalytics> jVar4, j<Vendomatic> jVar5, j<MbleSecretConfig> jVar6, j<k> jVar7, j<n> jVar8) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static a c(Context context, GeofenceManager geofenceManager, BeaconConfig beaconConfig, BeaconAnalytics beaconAnalytics, Vendomatic vendomatic, MbleSecretConfig mbleSecretConfig) {
        return new a(context, geofenceManager, beaconConfig, beaconAnalytics, vendomatic, mbleSecretConfig);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        a aVarC = c((Context) this.contextProvider.get(), (GeofenceManager) this.beaconGeofenceManagerProvider.get(), (BeaconConfig) this.beaconConfigProvider.get(), (BeaconAnalytics) this.beaconAnalyticsProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (MbleSecretConfig) this.mbleSecretConfigProvider.get());
        c.a(aVarC, (k) this.analyticsHelperProvider.get());
        c.b(aVarC, (n) this.parkAppConfigurationProvider.get());
        return aVarC;
    }
}
