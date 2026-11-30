package com.disney.wdpro.locationservices.ma_beacons.manager.definitions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\fJ\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getConfig", "name", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "loadFrom", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "content", "registerListener", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig$BeaconConfigListener;", "beaconConfigListener", "unregisterListener", "BeaconConfigListener", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MaBeaconConfig {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig$BeaconConfigListener;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onHandleConfig", "Lkotlin/Result;", "Lcom/disney/wdpro/locationservices/ma_beacons/models/ScanConfig;", "config", "onHandleConfig-IoAF18A", "(Ljava/lang/Object;)Ljava/lang/Object;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface BeaconConfigListener {
        @NotNull
        /* JADX INFO: renamed from: onHandleConfig-IoAF18A, reason: not valid java name */
        Object mo200onHandleConfigIoAF18A(@Nullable Object config);
    }

    @Nullable
    Object getConfig(@NotNull String name);

    boolean loadFrom(@NotNull String content);

    @Nullable
    BeaconConfigListener registerListener(@NotNull String name, @NotNull BeaconConfigListener beaconConfigListener);

    @Nullable
    BeaconConfigListener unregisterListener(@NotNull String name);
}
