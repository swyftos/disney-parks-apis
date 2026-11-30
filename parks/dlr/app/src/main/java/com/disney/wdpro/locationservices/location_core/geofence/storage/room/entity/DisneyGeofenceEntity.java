package com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/entity/DisneyGeofenceEntity;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "latitude", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "longitude", "radius", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "transitionTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;DDFLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getLatitude", "()D", "getLongitude", "getRadius", "()F", "getTransitionTypes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DisneyGeofenceEntity {

    @NotNull
    private final String id;
    private final double latitude;
    private final double longitude;
    private final float radius;

    @NotNull
    private final List<Integer> transitionTypes;

    public DisneyGeofenceEntity(@NotNull String str, double d, double d2, float f, @NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "transitionTypes");
        this.id = str;
        this.latitude = d;
        this.longitude = d2;
        this.radius = f;
        this.transitionTypes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisneyGeofenceEntity copy$default(DisneyGeofenceEntity disneyGeofenceEntity, String str, double d, double d2, float f, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = disneyGeofenceEntity.id;
        }
        if ((i & 2) != 0) {
            d = disneyGeofenceEntity.latitude;
        }
        if ((i & 4) != 0) {
            d2 = disneyGeofenceEntity.longitude;
        }
        if ((i & 8) != 0) {
            f = disneyGeofenceEntity.radius;
        }
        if ((i & 16) != 0) {
            list = disneyGeofenceEntity.transitionTypes;
        }
        double d3 = d2;
        return disneyGeofenceEntity.copy(str, d, d3, f, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    @NotNull
    public final List<Integer> component5() {
        return this.transitionTypes;
    }

    @NotNull
    public final DisneyGeofenceEntity copy(@NotNull String id, double latitude, double longitude, float radius, @NotNull List<Integer> transitionTypes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transitionTypes, "transitionTypes");
        return new DisneyGeofenceEntity(id, latitude, longitude, radius, transitionTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyGeofenceEntity)) {
            return false;
        }
        DisneyGeofenceEntity disneyGeofenceEntity = (DisneyGeofenceEntity) other;
        return Intrinsics.areEqual(this.id, disneyGeofenceEntity.id) && Double.compare(this.latitude, disneyGeofenceEntity.latitude) == 0 && Double.compare(this.longitude, disneyGeofenceEntity.longitude) == 0 && Float.compare(this.radius, disneyGeofenceEntity.radius) == 0 && Intrinsics.areEqual(this.transitionTypes, disneyGeofenceEntity.transitionTypes);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final float getRadius() {
        return this.radius;
    }

    @NotNull
    public final List<Integer> getTransitionTypes() {
        return this.transitionTypes;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + Float.hashCode(this.radius)) * 31) + this.transitionTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisneyGeofenceEntity(id=" + this.id + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", radius=" + this.radius + ", transitionTypes=" + this.transitionTypes + ")";
    }
}
