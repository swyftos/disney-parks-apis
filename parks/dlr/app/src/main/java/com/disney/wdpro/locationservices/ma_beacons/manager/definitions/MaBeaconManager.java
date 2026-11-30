package com.disney.wdpro.locationservices.ma_beacons.manager.definitions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.models.ScanConfig;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130\u000e2\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130\u000e2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0015\"\u00020\nH&¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconManager;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "scanConfig", "Lcom/disney/wdpro/locationservices/ma_beacons/models/ScanConfig;", "getScanConfig", "()Lcom/disney/wdpro/locationservices/ma_beacons/models/ScanConfig;", "setScanConfig", "(Lcom/disney/wdpro/locationservices/ma_beacons/models/ScanConfig;)V", "monitors", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;", "getMonitors", "()Ljava/util/List;", "addMonitorNotifier", "Lkotlin/Result;", "monitorNotifier", "addMonitorNotifier-IoAF18A", "(Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;)Ljava/lang/Object;", "startMonitoring", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "beaconRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;", "startMonitoring-IoAF18A", "([Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;)Ljava/lang/Object;", "stopMonitoring", "stopMonitoring-IoAF18A", "([Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;)Ljava/lang/Object;", "stopAllMonitoring", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "enableSimulatedBeacons", "enabled", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MaBeaconManager {
    @NotNull
    /* JADX INFO: renamed from: addMonitorNotifier-IoAF18A */
    Object mo191addMonitorNotifierIoAF18A(@NotNull MaBeaconMonitor monitorNotifier);

    void enableSimulatedBeacons(boolean enabled);

    @NotNull
    List<MaBeaconMonitor> getMonitors();

    @NotNull
    ScanConfig getScanConfig();

    void setScanConfig(@NotNull ScanConfig scanConfig);

    @NotNull
    /* JADX INFO: renamed from: startMonitoring-IoAF18A */
    Object mo192startMonitoringIoAF18A(@NotNull MaBeaconRegion... beaconRegions);

    void stopAllMonitoring();

    @NotNull
    /* JADX INFO: renamed from: stopMonitoring-IoAF18A */
    Object mo193stopMonitoringIoAF18A(@NotNull MaBeaconMonitor... monitors);
}
