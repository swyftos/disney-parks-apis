package com.disney.wdpro.magicble.services;

import android.content.Context;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.geofence.MbleGeofenceManager;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class GeofenceUpdateScheduler_MembersInjector implements b<GeofenceUpdateScheduler> {
    private final j<MbleConfigProvider> configProvider;
    private final j<Context> contextProvider;
    private final j<l> locationMonitorProvider;
    private final j<MbleGeofenceManager> mbleGeofenceManagerProvider;

    private GeofenceUpdateScheduler_MembersInjector(j<l> jVar, j<MbleGeofenceManager> jVar2, j<MbleConfigProvider> jVar3, j<Context> jVar4) {
        this.locationMonitorProvider = jVar;
        this.mbleGeofenceManagerProvider = jVar2;
        this.configProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static b<GeofenceUpdateScheduler> create(j<l> jVar, j<MbleGeofenceManager> jVar2, j<MbleConfigProvider> jVar3, j<Context> jVar4) {
        return new GeofenceUpdateScheduler_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectConfigProvider(GeofenceUpdateScheduler geofenceUpdateScheduler, MbleConfigProvider mbleConfigProvider) {
        geofenceUpdateScheduler.configProvider = mbleConfigProvider;
    }

    public static void injectContext(GeofenceUpdateScheduler geofenceUpdateScheduler, Context context) {
        geofenceUpdateScheduler.context = context;
    }

    public static void injectLocationMonitor(GeofenceUpdateScheduler geofenceUpdateScheduler, l lVar) {
        geofenceUpdateScheduler.locationMonitor = lVar;
    }

    public static void injectMbleGeofenceManager(GeofenceUpdateScheduler geofenceUpdateScheduler, MbleGeofenceManager mbleGeofenceManager) {
        geofenceUpdateScheduler.mbleGeofenceManager = mbleGeofenceManager;
    }

    public void injectMembers(GeofenceUpdateScheduler geofenceUpdateScheduler) {
        injectLocationMonitor(geofenceUpdateScheduler, (l) this.locationMonitorProvider.get());
        injectMbleGeofenceManager(geofenceUpdateScheduler, (MbleGeofenceManager) this.mbleGeofenceManagerProvider.get());
        injectConfigProvider(geofenceUpdateScheduler, (MbleConfigProvider) this.configProvider.get());
        injectContext(geofenceUpdateScheduler, (Context) this.contextProvider.get());
    }
}
