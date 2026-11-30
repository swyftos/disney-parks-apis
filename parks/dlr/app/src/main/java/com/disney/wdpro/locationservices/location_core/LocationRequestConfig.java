package com.disney.wdpro.locationservices.location_core;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "intervalInMillis", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "smallestDisplacement", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "accuracy", "Lcom/disney/wdpro/locationservices/location_core/LocationRequestAccuracy;", "<init>", "(JFLcom/disney/wdpro/locationservices/location_core/LocationRequestAccuracy;)V", "getIntervalInMillis", "()J", "getSmallestDisplacement", "()F", "getAccuracy", "()Lcom/disney/wdpro/locationservices/location_core/LocationRequestAccuracy;", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationRequestConfig {

    @NotNull
    private final LocationRequestAccuracy accuracy;
    private final long intervalInMillis;
    private final float smallestDisplacement;

    public LocationRequestConfig() {
        this(0L, BitmapDescriptorFactory.HUE_RED, null, 7, null);
    }

    public static /* synthetic */ LocationRequestConfig copy$default(LocationRequestConfig locationRequestConfig, long j, float f, LocationRequestAccuracy locationRequestAccuracy, int i, Object obj) {
        if ((i & 1) != 0) {
            j = locationRequestConfig.intervalInMillis;
        }
        if ((i & 2) != 0) {
            f = locationRequestConfig.smallestDisplacement;
        }
        if ((i & 4) != 0) {
            locationRequestAccuracy = locationRequestConfig.accuracy;
        }
        return locationRequestConfig.copy(j, f, locationRequestAccuracy);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getIntervalInMillis() {
        return this.intervalInMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getSmallestDisplacement() {
        return this.smallestDisplacement;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocationRequestAccuracy getAccuracy() {
        return this.accuracy;
    }

    @NotNull
    public final LocationRequestConfig copy(long intervalInMillis, float smallestDisplacement, @NotNull LocationRequestAccuracy accuracy) {
        Intrinsics.checkNotNullParameter(accuracy, "accuracy");
        return new LocationRequestConfig(intervalInMillis, smallestDisplacement, accuracy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationRequestConfig)) {
            return false;
        }
        LocationRequestConfig locationRequestConfig = (LocationRequestConfig) other;
        return this.intervalInMillis == locationRequestConfig.intervalInMillis && Float.compare(this.smallestDisplacement, locationRequestConfig.smallestDisplacement) == 0 && this.accuracy == locationRequestConfig.accuracy;
    }

    @NotNull
    public final LocationRequestAccuracy getAccuracy() {
        return this.accuracy;
    }

    public final long getIntervalInMillis() {
        return this.intervalInMillis;
    }

    public final float getSmallestDisplacement() {
        return this.smallestDisplacement;
    }

    public int hashCode() {
        return (((Long.hashCode(this.intervalInMillis) * 31) + Float.hashCode(this.smallestDisplacement)) * 31) + this.accuracy.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationRequestConfig(intervalInMillis=" + this.intervalInMillis + ", smallestDisplacement=" + this.smallestDisplacement + ", accuracy=" + this.accuracy + ")";
    }

    public LocationRequestConfig(long j, float f, @NotNull LocationRequestAccuracy locationRequestAccuracy) {
        Intrinsics.checkNotNullParameter(locationRequestAccuracy, "accuracy");
        this.intervalInMillis = j;
        this.smallestDisplacement = f;
        this.accuracy = locationRequestAccuracy;
    }

    public /* synthetic */ LocationRequestConfig(long j, float f, LocationRequestAccuracy locationRequestAccuracy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TimeUnit.SECONDS.toMillis(5L) : j, (i & 2) != 0 ? BitmapDescriptorFactory.HUE_RED : f, (i & 4) != 0 ? LocationRequestAccuracy.HIGH_ACCURACY : locationRequestAccuracy);
    }
}
