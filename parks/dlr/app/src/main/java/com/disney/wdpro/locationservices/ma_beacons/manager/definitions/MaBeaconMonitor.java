package com.disney.wdpro.locationservices.ma_beacons.manager.definitions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import e5.d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001 J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lzm0/i;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;", "enteredBeaconRegionsFlow", "()Lzm0/i;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "name", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor$BeaconMonitorNotifier;", "beaconMonitorNotifier", "Lkotlin/Result;", "registerNotifier-gIAlu-s", "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor$BeaconMonitorNotifier;)Ljava/lang/Object;", "registerNotifier", "unregisterNotifier-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "unregisterNotifier", "beaconRegion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "beaconNotDetected", "(Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;)V", "beaconDetected", "getId", "()Ljava/lang/String;", "id", "Le5/d;", "getMonitorNames", "()Le5/d;", "monitorNames", "getDetectedBeacons", "detectedBeacons", "BeaconMonitorNotifier", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MaBeaconMonitor {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor$BeaconMonitorNotifier;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "name", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getName", "()Ljava/lang/String;", "monitoredBeaconRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;", "getMonitoredBeaconRegions", "()Ljava/util/List;", "beaconDetected", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "beaconRegion", "beaconNotDetected", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface BeaconMonitorNotifier {
        void beaconDetected(@NotNull MaBeaconRegion beaconRegion);

        void beaconNotDetected(@NotNull MaBeaconRegion beaconRegion);

        @NotNull
        List<MaBeaconRegion> getMonitoredBeaconRegions();

        @NotNull
        String getName();
    }

    void beaconDetected(@NotNull MaBeaconRegion beaconRegion);

    void beaconNotDetected(@NotNull MaBeaconRegion beaconRegion);

    @NotNull
    i<List<MaBeaconRegion>> enteredBeaconRegionsFlow();

    @NotNull
    d<MaBeaconRegion> getDetectedBeacons();

    @NotNull
    String getId();

    @NotNull
    d<BeaconMonitorNotifier> getMonitorNames();

    @NotNull
    /* JADX INFO: renamed from: registerNotifier-gIAlu-s */
    Object mo194registerNotifiergIAlus(@NotNull String name, @NotNull BeaconMonitorNotifier beaconMonitorNotifier);

    @NotNull
    /* JADX INFO: renamed from: unregisterNotifier-IoAF18A */
    Object mo195unregisterNotifierIoAF18A(@NotNull String name);
}
