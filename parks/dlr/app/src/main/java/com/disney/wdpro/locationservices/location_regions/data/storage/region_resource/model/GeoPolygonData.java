package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "exteriorRing", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/ExteriorRingData;", "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/ExteriorRingData;Ljava/lang/String;)V", "getExteriorRing", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/ExteriorRingData;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeoPolygonData {

    @NotNull
    private final ExteriorRingData exteriorRing;

    @NotNull
    private final String type;

    public GeoPolygonData(@NotNull ExteriorRingData exteriorRingData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(exteriorRingData, "exteriorRing");
        Intrinsics.checkNotNullParameter(str, "type");
        this.exteriorRing = exteriorRingData;
        this.type = str;
    }

    public static /* synthetic */ GeoPolygonData copy$default(GeoPolygonData geoPolygonData, ExteriorRingData exteriorRingData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            exteriorRingData = geoPolygonData.exteriorRing;
        }
        if ((i & 2) != 0) {
            str = geoPolygonData.type;
        }
        return geoPolygonData.copy(exteriorRingData, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExteriorRingData getExteriorRing() {
        return this.exteriorRing;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final GeoPolygonData copy(@NotNull ExteriorRingData exteriorRing, @NotNull String type) {
        Intrinsics.checkNotNullParameter(exteriorRing, "exteriorRing");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GeoPolygonData(exteriorRing, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoPolygonData)) {
            return false;
        }
        GeoPolygonData geoPolygonData = (GeoPolygonData) other;
        return Intrinsics.areEqual(this.exteriorRing, geoPolygonData.exteriorRing) && Intrinsics.areEqual(this.type, geoPolygonData.type);
    }

    @NotNull
    public final ExteriorRingData getExteriorRing() {
        return this.exteriorRing;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.exteriorRing.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeoPolygonData(exteriorRing=" + this.exteriorRing + ", type=" + this.type + ")";
    }
}
