package com.disney.wdpro.locationservices.ma_beacons.manager.services;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconRegion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/services/MaSimpleBeaconRegionImpl;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;", "uniqueIdentifier", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;)V", "getUniqueIdentifier", "()Ljava/lang/String;", "setUniqueIdentifier", "toString", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MaSimpleBeaconRegionImpl implements MaBeaconRegion {

    @NotNull
    private String uniqueIdentifier;

    public MaSimpleBeaconRegionImpl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "uniqueIdentifier");
        this.uniqueIdentifier = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MaSimpleBeaconRegionImpl) && Intrinsics.areEqual(getUniqueIdentifier(), ((MaSimpleBeaconRegionImpl) other).getUniqueIdentifier());
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconRegion
    @NotNull
    public String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public int hashCode() {
        return getUniqueIdentifier().hashCode();
    }

    public void setUniqueIdentifier(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueIdentifier = str;
    }

    @NotNull
    public String toString() {
        return getUniqueIdentifier();
    }
}
