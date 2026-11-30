package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SimpleLocation;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "latitude", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "longitude", "provider", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "time", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(DDLjava/lang/String;J)V", "getLatitude", "()D", "getLongitude", "getProvider", "()Ljava/lang/String;", "getTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SimpleLocation {
    private final double latitude;
    private final double longitude;

    @Nullable
    private final String provider;
    private final long time;

    public SimpleLocation(double d, double d2, @Nullable String str, long j) {
        this.latitude = d;
        this.longitude = d2;
        this.provider = str;
        this.time = j;
    }

    public static /* synthetic */ SimpleLocation copy$default(SimpleLocation simpleLocation, double d, double d2, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            d = simpleLocation.latitude;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = simpleLocation.longitude;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            str = simpleLocation.provider;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            j = simpleLocation.time;
        }
        return simpleLocation.copy(d3, d4, str2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final SimpleLocation copy(double latitude, double longitude, @Nullable String provider, long time) {
        return new SimpleLocation(latitude, longitude, provider, time);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleLocation)) {
            return false;
        }
        SimpleLocation simpleLocation = (SimpleLocation) other;
        return Double.compare(this.latitude, simpleLocation.latitude) == 0 && Double.compare(this.longitude, simpleLocation.longitude) == 0 && Intrinsics.areEqual(this.provider, simpleLocation.provider) && this.time == simpleLocation.time;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getProvider() {
        return this.provider;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31;
        String str = this.provider;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.time);
    }

    @NotNull
    public String toString() {
        return "SimpleLocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ", provider=" + this.provider + ", time=" + this.time + ")";
    }
}
