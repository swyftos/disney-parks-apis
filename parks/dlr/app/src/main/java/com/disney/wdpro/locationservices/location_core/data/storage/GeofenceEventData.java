package com.disney.wdpro.locationservices.location_core.data.storage;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventType", "Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType;)V", "getRegionId", "()Ljava/lang/String;", "getEventType", "()Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeofenceEventData {

    @NotNull
    private final GeofenceEventType eventType;

    @NotNull
    private final String regionId;

    public GeofenceEventData(@NotNull String str, @NotNull GeofenceEventType geofenceEventType) {
        Intrinsics.checkNotNullParameter(str, "regionId");
        Intrinsics.checkNotNullParameter(geofenceEventType, "eventType");
        this.regionId = str;
        this.eventType = geofenceEventType;
    }

    public static /* synthetic */ GeofenceEventData copy$default(GeofenceEventData geofenceEventData, String str, GeofenceEventType geofenceEventType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geofenceEventData.regionId;
        }
        if ((i & 2) != 0) {
            geofenceEventType = geofenceEventData.eventType;
        }
        return geofenceEventData.copy(str, geofenceEventType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeofenceEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final GeofenceEventData copy(@NotNull String regionId, @NotNull GeofenceEventType eventType) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new GeofenceEventData(regionId, eventType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceEventData)) {
            return false;
        }
        GeofenceEventData geofenceEventData = (GeofenceEventData) other;
        return Intrinsics.areEqual(this.regionId, geofenceEventData.regionId) && this.eventType == geofenceEventData.eventType;
    }

    @NotNull
    public final GeofenceEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        return (this.regionId.hashCode() * 31) + this.eventType.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeofenceEventData(regionId=" + this.regionId + ", eventType=" + this.eventType + ")";
    }
}
