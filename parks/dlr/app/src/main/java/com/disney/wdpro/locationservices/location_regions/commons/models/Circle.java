package com.disney.wdpro.locationservices.location_regions.commons.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/models/Circle;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "centerPoint", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "radius", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;D)V", "getCenterPoint", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getRadius", "()D", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Circle {

    @NotNull
    private final Coordinates centerPoint;
    private final double radius;

    public Circle(@NotNull Coordinates coordinates, double d) {
        Intrinsics.checkNotNullParameter(coordinates, "centerPoint");
        this.centerPoint = coordinates;
        this.radius = d;
    }

    public static /* synthetic */ Circle copy$default(Circle circle, Coordinates coordinates, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            coordinates = circle.centerPoint;
        }
        if ((i & 2) != 0) {
            d = circle.radius;
        }
        return circle.copy(coordinates, d);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Coordinates getCenterPoint() {
        return this.centerPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getRadius() {
        return this.radius;
    }

    @NotNull
    public final Circle copy(@NotNull Coordinates centerPoint, double radius) {
        Intrinsics.checkNotNullParameter(centerPoint, "centerPoint");
        return new Circle(centerPoint, radius);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Circle)) {
            return false;
        }
        Circle circle = (Circle) other;
        return Intrinsics.areEqual(this.centerPoint, circle.centerPoint) && Double.compare(this.radius, circle.radius) == 0;
    }

    @NotNull
    public final Coordinates getCenterPoint() {
        return this.centerPoint;
    }

    public final double getRadius() {
        return this.radius;
    }

    public int hashCode() {
        return (this.centerPoint.hashCode() * 31) + Double.hashCode(this.radius);
    }

    @NotNull
    public String toString() {
        return "Circle(centerPoint=" + this.centerPoint + ", radius=" + this.radius + ")";
    }
}
