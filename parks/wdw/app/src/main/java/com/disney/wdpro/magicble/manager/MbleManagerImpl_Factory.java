package com.disney.wdpro.magicble.manager;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.magicble.beacon.MbleBeaconManager;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.geofence.MbleGeofenceManager;
import com.disney.wdpro.magicble.utils.analytics.MbleAnalyticsHelper;
import com.disney.wdpro.magicble.utils.analytics.MbleCrashHelper;
import com.disney.wdpro.magicble.utils.analytics.MbleEventHelper;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleManagerImpl_Factory implements e<MbleManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MbleConfigProvider> configProvider;
    private final j<Context> contextProvider;
    private final j<DisneyLocationRegionsMonitor> disneyLocationMonitorProvider;
    private final j<LocationRegionsConfiguration> locationRegionConfigProvider;
    private final j<MbleAnalyticsHelper> mbleAnalyticsHelperProvider;
    private final j<MbleBeaconManager> mbleBeaconManagerProvider;
    private final j<MbleCoreManager> mbleCoreManagerProvider;
    private final j<MbleCrashHelper> mbleCrashHelperProvider;
    private final j<MbleEventHelper> mbleEventHelperProvider;
    private final j<MbleGeofenceManager> mbleGeofenceManagerProvider;
    private final j<MbleLocalStorageManager> mbleLocalStorageManagerProvider;
    private final j<StickyEventBus> stickyEventBusProvider;
    private final j<x> timeProvider;

    private MbleManagerImpl_Factory(j<Context> jVar, j<StickyEventBus> jVar2, j<AuthenticationManager> jVar3, j<MbleBeaconManager> jVar4, j<MbleGeofenceManager> jVar5, j<MbleCoreManager> jVar6, j<MbleEventHelper> jVar7, j<MbleCrashHelper> jVar8, j<MbleAnalyticsHelper> jVar9, j<MbleConfigProvider> jVar10, j<MbleLocalStorageManager> jVar11, j<x> jVar12, j<DisneyLocationRegionsMonitor> jVar13, j<LocationRegionsConfiguration> jVar14) {
        this.contextProvider = jVar;
        this.stickyEventBusProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.mbleBeaconManagerProvider = jVar4;
        this.mbleGeofenceManagerProvider = jVar5;
        this.mbleCoreManagerProvider = jVar6;
        this.mbleEventHelperProvider = jVar7;
        this.mbleCrashHelperProvider = jVar8;
        this.mbleAnalyticsHelperProvider = jVar9;
        this.configProvider = jVar10;
        this.mbleLocalStorageManagerProvider = jVar11;
        this.timeProvider = jVar12;
        this.disneyLocationMonitorProvider = jVar13;
        this.locationRegionConfigProvider = jVar14;
    }

    public static MbleManagerImpl_Factory create(j<Context> jVar, j<StickyEventBus> jVar2, j<AuthenticationManager> jVar3, j<MbleBeaconManager> jVar4, j<MbleGeofenceManager> jVar5, j<MbleCoreManager> jVar6, j<MbleEventHelper> jVar7, j<MbleCrashHelper> jVar8, j<MbleAnalyticsHelper> jVar9, j<MbleConfigProvider> jVar10, j<MbleLocalStorageManager> jVar11, j<x> jVar12, j<DisneyLocationRegionsMonitor> jVar13, j<LocationRegionsConfiguration> jVar14) {
        return new MbleManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static MbleManagerImpl newInstance(Context context, StickyEventBus stickyEventBus, AuthenticationManager authenticationManager, MbleBeaconManager mbleBeaconManager, MbleGeofenceManager mbleGeofenceManager, MbleCoreManager mbleCoreManager, MbleEventHelper mbleEventHelper, MbleCrashHelper mbleCrashHelper, MbleAnalyticsHelper mbleAnalyticsHelper, MbleConfigProvider mbleConfigProvider, MbleLocalStorageManager mbleLocalStorageManager, x xVar, DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, LocationRegionsConfiguration locationRegionsConfiguration) {
        return new MbleManagerImpl(context, stickyEventBus, authenticationManager, mbleBeaconManager, mbleGeofenceManager, mbleCoreManager, mbleEventHelper, mbleCrashHelper, mbleAnalyticsHelper, mbleConfigProvider, mbleLocalStorageManager, xVar, disneyLocationRegionsMonitor, locationRegionsConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleManagerImpl m35get() {
        return newInstance((Context) this.contextProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MbleBeaconManager) this.mbleBeaconManagerProvider.get(), (MbleGeofenceManager) this.mbleGeofenceManagerProvider.get(), (MbleCoreManager) this.mbleCoreManagerProvider.get(), (MbleEventHelper) this.mbleEventHelperProvider.get(), (MbleCrashHelper) this.mbleCrashHelperProvider.get(), (MbleAnalyticsHelper) this.mbleAnalyticsHelperProvider.get(), (MbleConfigProvider) this.configProvider.get(), (MbleLocalStorageManager) this.mbleLocalStorageManagerProvider.get(), (x) this.timeProvider.get(), (DisneyLocationRegionsMonitor) this.disneyLocationMonitorProvider.get(), (LocationRegionsConfiguration) this.locationRegionConfigProvider.get());
    }
}
