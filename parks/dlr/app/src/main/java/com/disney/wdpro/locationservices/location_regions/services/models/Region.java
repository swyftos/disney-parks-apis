package com.disney.wdpro.locationservices.location_regions.services.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicy;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicyPrecision;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010=\u001a\u00020\u0003H\u0016J\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\t\u0010A\u001a\u00020\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0016\u0010C\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010)J\u0016\u0010D\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010,J\t\u0010E\u001a\u00020\rHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010G\u001a\u00020\rHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u001aHÆ\u0003JÈ\u0001\u0010L\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010MJ\t\u0010N\u001a\u00020\rHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001b\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u001b\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006O"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "abandonTimeoutMinutes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "capacity", "distance", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geoPolygon", "Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPolygon;", "guestEntrance", "Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPoint;", "parentRegionIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionBeacons", "Lcom/disney/wdpro/locationservices/location_regions/services/models/RegionBeacon;", "regionId", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "regionName", "sourceId", "thirdPartyIdentifiers", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "monitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "customMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPolygon;Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPoint;[Ljava/lang/String;[Lcom/disney/wdpro/locationservices/location_regions/services/models/RegionBeacon;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;)V", "getAbandonTimeoutMinutes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCapacity", "getDistance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGeoPolygon", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPolygon;", "getGuestEntrance", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPoint;", "getParentRegionIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getRegionBeacons", "()[Lcom/disney/wdpro/locationservices/location_regions/services/models/RegionBeacon;", "[Lcom/disney/wdpro/locationservices/location_regions/services/models/RegionBeacon;", "getRegionId", "()Ljava/lang/String;", "getRegionLevel", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "getRegionName", "getSourceId", "getThirdPartyIdentifiers", "()Ljava/util/Map;", "getMonitoringPolicyPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "getCustomMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPolygon;Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPoint;[Ljava/lang/String;[Lcom/disney/wdpro/locationservices/location_regions/services/models/RegionBeacon;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;)Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Region {

    @Nullable
    private final Integer abandonTimeoutMinutes;

    @Nullable
    private final Integer capacity;

    @Nullable
    private final ClientMonitoringPolicy customMonitoringPolicy;

    @Nullable
    private final Double distance;

    @NotNull
    private final GeoPolygon geoPolygon;

    @Nullable
    private final GeoPoint guestEntrance;

    @Nullable
    private final ClientMonitoringPolicyPrecision monitoringPolicyPrecision;

    @Nullable
    private final String[] parentRegionIds;

    @Nullable
    private final RegionBeacon[] regionBeacons;

    @NotNull
    private final String regionId;

    @Nullable
    private final RegionLevel regionLevel;

    @NotNull
    private final String regionName;

    @Nullable
    private final String sourceId;

    @Nullable
    private final Map<String, String> thirdPartyIdentifiers;

    public Region(@Nullable Integer num, @Nullable Integer num2, @Nullable Double d, @NotNull GeoPolygon geoPolygon, @Nullable GeoPoint geoPoint, @Nullable String[] strArr, @Nullable RegionBeacon[] regionBeaconArr, @NotNull String str, @Nullable RegionLevel regionLevel, @NotNull String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision, @Nullable ClientMonitoringPolicy clientMonitoringPolicy) {
        Intrinsics.checkNotNullParameter(geoPolygon, "geoPolygon");
        Intrinsics.checkNotNullParameter(str, "regionId");
        Intrinsics.checkNotNullParameter(str2, "regionName");
        this.abandonTimeoutMinutes = num;
        this.capacity = num2;
        this.distance = d;
        this.geoPolygon = geoPolygon;
        this.guestEntrance = geoPoint;
        this.parentRegionIds = strArr;
        this.regionBeacons = regionBeaconArr;
        this.regionId = str;
        this.regionLevel = regionLevel;
        this.regionName = str2;
        this.sourceId = str3;
        this.thirdPartyIdentifiers = map;
        this.monitoringPolicyPrecision = clientMonitoringPolicyPrecision;
        this.customMonitoringPolicy = clientMonitoringPolicy;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final Map<String, String> component12() {
        return this.thirdPartyIdentifiers;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ClientMonitoringPolicyPrecision getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ClientMonitoringPolicy getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCapacity() {
        return this.capacity;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getDistance() {
        return this.distance;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GeoPolygon getGeoPolygon() {
        return this.geoPolygon;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GeoPoint getGuestEntrance() {
        return this.guestEntrance;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String[] getParentRegionIds() {
        return this.parentRegionIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RegionBeacon[] getRegionBeacons() {
        return this.regionBeacons;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RegionLevel getRegionLevel() {
        return this.regionLevel;
    }

    @NotNull
    public final Region copy(@Nullable Integer abandonTimeoutMinutes, @Nullable Integer capacity, @Nullable Double distance, @NotNull GeoPolygon geoPolygon, @Nullable GeoPoint guestEntrance, @Nullable String[] parentRegionIds, @Nullable RegionBeacon[] regionBeacons, @NotNull String regionId, @Nullable RegionLevel regionLevel, @NotNull String regionName, @Nullable String sourceId, @Nullable Map<String, String> thirdPartyIdentifiers, @Nullable ClientMonitoringPolicyPrecision monitoringPolicyPrecision, @Nullable ClientMonitoringPolicy customMonitoringPolicy) {
        Intrinsics.checkNotNullParameter(geoPolygon, "geoPolygon");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        return new Region(abandonTimeoutMinutes, capacity, distance, geoPolygon, guestEntrance, parentRegionIds, regionBeacons, regionId, regionLevel, regionName, sourceId, thirdPartyIdentifiers, monitoringPolicyPrecision, customMonitoringPolicy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Region.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.locationservices.location_regions.services.models.Region");
        Region region = (Region) other;
        if (!Intrinsics.areEqual(this.abandonTimeoutMinutes, region.abandonTimeoutMinutes) || !Intrinsics.areEqual(this.capacity, region.capacity) || !Intrinsics.areEqual(this.distance, region.distance) || !Intrinsics.areEqual(this.geoPolygon, region.geoPolygon) || !Intrinsics.areEqual(this.guestEntrance, region.guestEntrance)) {
            return false;
        }
        String[] strArr = this.parentRegionIds;
        if (strArr != null) {
            String[] strArr2 = region.parentRegionIds;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (region.parentRegionIds != null) {
            return false;
        }
        RegionBeacon[] regionBeaconArr = this.regionBeacons;
        if (regionBeaconArr != null) {
            RegionBeacon[] regionBeaconArr2 = region.regionBeacons;
            if (regionBeaconArr2 == null || !Arrays.equals(regionBeaconArr, regionBeaconArr2)) {
                return false;
            }
        } else if (region.regionBeacons != null) {
            return false;
        }
        return Intrinsics.areEqual(this.regionId, region.regionId) && this.regionLevel == region.regionLevel && Intrinsics.areEqual(this.regionName, region.regionName) && Intrinsics.areEqual(this.sourceId, region.sourceId) && Intrinsics.areEqual(this.thirdPartyIdentifiers, region.thirdPartyIdentifiers) && this.monitoringPolicyPrecision == region.monitoringPolicyPrecision && Intrinsics.areEqual(this.customMonitoringPolicy, region.customMonitoringPolicy);
    }

    @Nullable
    public final Integer getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    @Nullable
    public final Integer getCapacity() {
        return this.capacity;
    }

    @Nullable
    public final ClientMonitoringPolicy getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    @Nullable
    public final Double getDistance() {
        return this.distance;
    }

    @NotNull
    public final GeoPolygon getGeoPolygon() {
        return this.geoPolygon;
    }

    @Nullable
    public final GeoPoint getGuestEntrance() {
        return this.guestEntrance;
    }

    @Nullable
    public final ClientMonitoringPolicyPrecision getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    @Nullable
    public final String[] getParentRegionIds() {
        return this.parentRegionIds;
    }

    @Nullable
    public final RegionBeacon[] getRegionBeacons() {
        return this.regionBeacons;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @Nullable
    public final RegionLevel getRegionLevel() {
        return this.regionLevel;
    }

    @NotNull
    public final String getRegionName() {
        return this.regionName;
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final Map<String, String> getThirdPartyIdentifiers() {
        return this.thirdPartyIdentifiers;
    }

    public int hashCode() {
        Integer num = this.abandonTimeoutMinutes;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.capacity;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Double d = this.distance;
        int iHashCode = (((iIntValue2 + (d != null ? Double.hashCode(d.doubleValue()) : 0)) * 31) + this.geoPolygon.hashCode()) * 31;
        GeoPoint geoPoint = this.guestEntrance;
        int iHashCode2 = (iHashCode + (geoPoint != null ? geoPoint.hashCode() : 0)) * 31;
        String[] strArr = this.parentRegionIds;
        int iHashCode3 = (iHashCode2 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        RegionBeacon[] regionBeaconArr = this.regionBeacons;
        int iHashCode4 = (((iHashCode3 + (regionBeaconArr != null ? Arrays.hashCode(regionBeaconArr) : 0)) * 31) + this.regionId.hashCode()) * 31;
        RegionLevel regionLevel = this.regionLevel;
        int iHashCode5 = (((iHashCode4 + (regionLevel != null ? regionLevel.hashCode() : 0)) * 31) + this.regionName.hashCode()) * 31;
        String str = this.sourceId;
        int iHashCode6 = (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31;
        Map<String, String> map = this.thirdPartyIdentifiers;
        int iHashCode7 = (iHashCode6 + (map != null ? map.hashCode() : 0)) * 31;
        ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision = this.monitoringPolicyPrecision;
        int iHashCode8 = (iHashCode7 + (clientMonitoringPolicyPrecision != null ? clientMonitoringPolicyPrecision.hashCode() : 0)) * 31;
        ClientMonitoringPolicy clientMonitoringPolicy = this.customMonitoringPolicy;
        return iHashCode8 + (clientMonitoringPolicy != null ? clientMonitoringPolicy.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Region(abandonTimeoutMinutes=" + this.abandonTimeoutMinutes + ", capacity=" + this.capacity + ", distance=" + this.distance + ", geoPolygon=" + this.geoPolygon + ", guestEntrance=" + this.guestEntrance + ", parentRegionIds=" + Arrays.toString(this.parentRegionIds) + ", regionBeacons=" + Arrays.toString(this.regionBeacons) + ", regionId=" + this.regionId + ", regionLevel=" + this.regionLevel + ", regionName=" + this.regionName + ", sourceId=" + this.sourceId + ", thirdPartyIdentifiers=" + this.thirdPartyIdentifiers + ", monitoringPolicyPrecision=" + this.monitoringPolicyPrecision + ", customMonitoringPolicy=" + this.customMonitoringPolicy + ")";
    }
}
