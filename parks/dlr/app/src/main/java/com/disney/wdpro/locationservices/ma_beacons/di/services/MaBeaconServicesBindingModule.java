package com.disney.wdpro.locationservices.ma_beacons.di.services;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconServiceProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/di/services/MaBeaconServicesBindingModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "bindBeaconMonitor", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconMonitorProvider;", "bindBeaconManager", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconManagerProvider;", "bindBeaconConfig", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconConfigProvider;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MaBeaconServicesBindingModule {
    @NotNull
    public abstract MaBeaconServiceProvider.MaBeaconConfigProvider bindBeaconConfig();

    @NotNull
    public abstract MaBeaconServiceProvider.MaBeaconManagerProvider bindBeaconManager();

    @NotNull
    public abstract MaBeaconServiceProvider.MaBeaconMonitorProvider bindBeaconMonitor();
}
