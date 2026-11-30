package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.CoordinatesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0017\u001a\u00020\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/LatLongRect;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "origin", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "width", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "height", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;DD)V", "getOrigin", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getWidth", "()D", "getHeight", "contains", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "coordinatesData", "union", "rect", "transcribingRadius", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "provider", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "center", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LatLongRect {
    private final double height;

    @NotNull
    private final Coordinates origin;
    private final double width;

    public LatLongRect(@NotNull Coordinates coordinates, double d, double d2) {
        Intrinsics.checkNotNullParameter(coordinates, "origin");
        this.origin = coordinates;
        this.width = d;
        this.height = d2;
    }

    public static /* synthetic */ LatLongRect copy$default(LatLongRect latLongRect, Coordinates coordinates, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            coordinates = latLongRect.origin;
        }
        if ((i & 2) != 0) {
            d = latLongRect.width;
        }
        if ((i & 4) != 0) {
            d2 = latLongRect.height;
        }
        return latLongRect.copy(coordinates, d, d2);
    }

    @NotNull
    public final Coordinates center() {
        return new Coordinates(this.origin.getLatitude() + (this.height / 2.0d), this.origin.getLongitude() + (this.width / 2.0d));
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Coordinates getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getHeight() {
        return this.height;
    }

    public final boolean contains(@NotNull Coordinates coordinatesData) {
        Intrinsics.checkNotNullParameter(coordinatesData, "coordinatesData");
        return coordinatesData.getLatitude() >= this.origin.getLatitude() && coordinatesData.getLatitude() <= this.origin.getLatitude() + this.height && coordinatesData.getLongitude() >= this.origin.getLongitude() && coordinatesData.getLongitude() <= this.origin.getLongitude() + this.width;
    }

    @NotNull
    public final LatLongRect copy(@NotNull Coordinates origin, double width, double height) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new LatLongRect(origin, width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatLongRect)) {
            return false;
        }
        LatLongRect latLongRect = (LatLongRect) other;
        return Intrinsics.areEqual(this.origin, latLongRect.origin) && Double.compare(this.width, latLongRect.width) == 0 && Double.compare(this.height, latLongRect.height) == 0;
    }

    public final double getHeight() {
        return this.height;
    }

    @NotNull
    public final Coordinates getOrigin() {
        return this.origin;
    }

    public final double getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((this.origin.hashCode() * 31) + Double.hashCode(this.width)) * 31) + Double.hashCode(this.height);
    }

    @NotNull
    public String toString() {
        return "LatLongRect(origin=" + this.origin + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public final float transcribingRadius(@Nullable String provider) {
        return CoordinatesKt.toLocation(center(), provider).distanceTo(CoordinatesKt.toLocation(this.origin, provider));
    }

    @NotNull
    public final LatLongRect union(@NotNull LatLongRect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        double dCoerceAtMost = RangesKt.coerceAtMost(this.origin.getLatitude(), rect.origin.getLatitude());
        double dCoerceAtMost2 = RangesKt.coerceAtMost(this.origin.getLongitude(), rect.origin.getLongitude());
        double dMax = Math.max(this.origin.getLatitude() + this.height, rect.origin.getLatitude() + rect.height);
        return new LatLongRect(new Coordinates(dCoerceAtMost, dCoerceAtMost2), Math.max(this.origin.getLongitude() + this.width, rect.origin.getLongitude() + rect.width) - dCoerceAtMost2, dMax - dCoerceAtMost);
    }
}
