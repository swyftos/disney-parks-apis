package com.disney.wdpro.locationservices.ma_beacons.providers;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "MaBeaconMonitorProvider", "MaBeaconManagerProvider", "MaBeaconConfigProvider", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MaBeaconServiceProvider {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconConfigProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getBeaconConfig", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MaBeaconConfigProvider {
        @NotNull
        MaBeaconConfig getBeaconConfig();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconManagerProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getBeaconManager", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconManager;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MaBeaconManagerProvider {
        @NotNull
        MaBeaconManager getBeaconManager();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconMonitorProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getBeaconMonitor", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MaBeaconMonitorProvider {
        @NotNull
        MaBeaconMonitor getBeaconMonitor();
    }
}
