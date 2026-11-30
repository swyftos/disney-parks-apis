package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CurrentPlaceInfo;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "currentPlace", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "timeSaved", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;J)V", "getCurrentPlace", "()Ljava/lang/String;", "getTimeSaved", "()J", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CurrentPlaceInfo {

    @NotNull
    private final String currentPlace;
    private final long timeSaved;

    public CurrentPlaceInfo(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, "currentPlace");
        this.currentPlace = str;
        this.timeSaved = j;
    }

    public static /* synthetic */ CurrentPlaceInfo copy$default(CurrentPlaceInfo currentPlaceInfo, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = currentPlaceInfo.currentPlace;
        }
        if ((i & 2) != 0) {
            j = currentPlaceInfo.timeSaved;
        }
        return currentPlaceInfo.copy(str, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentPlace() {
        return this.currentPlace;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeSaved() {
        return this.timeSaved;
    }

    @NotNull
    public final CurrentPlaceInfo copy(@NotNull String currentPlace, long timeSaved) {
        Intrinsics.checkNotNullParameter(currentPlace, "currentPlace");
        return new CurrentPlaceInfo(currentPlace, timeSaved);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentPlaceInfo)) {
            return false;
        }
        CurrentPlaceInfo currentPlaceInfo = (CurrentPlaceInfo) other;
        return Intrinsics.areEqual(this.currentPlace, currentPlaceInfo.currentPlace) && this.timeSaved == currentPlaceInfo.timeSaved;
    }

    @NotNull
    public final String getCurrentPlace() {
        return this.currentPlace;
    }

    public final long getTimeSaved() {
        return this.timeSaved;
    }

    public int hashCode() {
        return (this.currentPlace.hashCode() * 31) + Long.hashCode(this.timeSaved);
    }

    @NotNull
    public String toString() {
        return "CurrentPlaceInfo(currentPlace=" + this.currentPlace + ", timeSaved=" + this.timeSaved + ")";
    }
}
