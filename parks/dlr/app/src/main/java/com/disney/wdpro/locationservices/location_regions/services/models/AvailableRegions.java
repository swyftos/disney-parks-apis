package com.disney.wdpro.locationservices.location_regions.services.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ(\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/AvailableRegions;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionsTimestamp", "Ljava/util/Date;", "availableRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", "<init>", "(Ljava/util/Date;[Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;)V", "getRegionsTimestamp", "()Ljava/util/Date;", "getAvailableRegions", "()[Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", "[Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "component1", "component2", "copy", "(Ljava/util/Date;[Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;)Lcom/disney/wdpro/locationservices/location_regions/services/models/AvailableRegions;", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailableRegions {

    @NotNull
    private final Region[] availableRegions;

    @NotNull
    private final Date regionsTimestamp;

    public AvailableRegions(@NotNull Date date, @NotNull Region[] regionArr) {
        Intrinsics.checkNotNullParameter(date, "regionsTimestamp");
        Intrinsics.checkNotNullParameter(regionArr, "availableRegions");
        this.regionsTimestamp = date;
        this.availableRegions = regionArr;
    }

    public static /* synthetic */ AvailableRegions copy$default(AvailableRegions availableRegions, Date date, Region[] regionArr, int i, Object obj) {
        if ((i & 1) != 0) {
            date = availableRegions.regionsTimestamp;
        }
        if ((i & 2) != 0) {
            regionArr = availableRegions.availableRegions;
        }
        return availableRegions.copy(date, regionArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getRegionsTimestamp() {
        return this.regionsTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Region[] getAvailableRegions() {
        return this.availableRegions;
    }

    @NotNull
    public final AvailableRegions copy(@NotNull Date regionsTimestamp, @NotNull Region[] availableRegions) {
        Intrinsics.checkNotNullParameter(regionsTimestamp, "regionsTimestamp");
        Intrinsics.checkNotNullParameter(availableRegions, "availableRegions");
        return new AvailableRegions(regionsTimestamp, availableRegions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AvailableRegions.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.locationservices.location_regions.services.models.AvailableRegions");
        AvailableRegions availableRegions = (AvailableRegions) other;
        return Intrinsics.areEqual(this.regionsTimestamp, availableRegions.regionsTimestamp) && Arrays.equals(this.availableRegions, availableRegions.availableRegions);
    }

    @NotNull
    public final Region[] getAvailableRegions() {
        return this.availableRegions;
    }

    @NotNull
    public final Date getRegionsTimestamp() {
        return this.regionsTimestamp;
    }

    public int hashCode() {
        return (this.regionsTimestamp.hashCode() * 31) + Arrays.hashCode(this.availableRegions);
    }

    @NotNull
    public String toString() {
        return "AvailableRegions(regionsTimestamp=" + this.regionsTimestamp + ", availableRegions=" + Arrays.toString(this.availableRegions) + ")";
    }
}
