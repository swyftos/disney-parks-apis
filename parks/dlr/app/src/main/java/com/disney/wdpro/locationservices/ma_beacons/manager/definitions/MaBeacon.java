package com.disney.wdpro.locationservices.ma_beacons.manager.definitions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeacon;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "uuid", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getUuid", "()Ljava/lang/String;", "setUuid", "(Ljava/lang/String;)V", "major", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getMajor", "()I", "setMajor", "(I)V", "minor", "getMinor", "setMinor", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MaBeacon {
    int getMajor();

    int getMinor();

    @NotNull
    String getUuid();

    void setMajor(int i);

    void setMinor(int i);

    void setUuid(@NotNull String str);
}
