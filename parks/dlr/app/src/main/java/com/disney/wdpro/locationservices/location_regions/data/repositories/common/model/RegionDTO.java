package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Circle;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u00105\u001a\u0004\u0018\u000106J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\t\u0010?\u001a\u00020\u0012HÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016HÆ\u0003J\t\u0010C\u001a\u00020\u0018HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u001aHÆ\u0003Jµ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\u0003HÖ\u0001J\t\u0010J\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006K"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "abandonTimeoutMinutes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "capacity", "distance", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geoPolygon", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPolygonDTO;", "guestEntrance", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPointDTO;", "parentRegionIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionBeacons", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionBeaconDTO;", "regionId", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "regionName", "sourceId", "thirdPartyIdentifiers", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "monitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "customMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "<init>", "(IIDLcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPolygonDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPointDTO;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;)V", "getAbandonTimeoutMinutes", "()I", "getCapacity", "getDistance", "()D", "getGeoPolygon", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPolygonDTO;", "getGuestEntrance", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPointDTO;", "getParentRegionIds", "()Ljava/util/List;", "getRegionBeacons", "getRegionId", "()Ljava/lang/String;", "getRegionLevel", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "getRegionName", "getSourceId", "getThirdPartyIdentifiers", "()Ljava/util/Map;", "getMonitoringPolicyPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "getCustomMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "getDestinationGuestEntranceCircle", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Circle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RegionDTO {
    private final int abandonTimeoutMinutes;
    private final int capacity;

    @Nullable
    private final ClientMonitoringPolicyDTO customMonitoringPolicy;
    private final double distance;

    @NotNull
    private final GeoPolygonDTO geoPolygon;

    @Nullable
    private final GeoPointDTO guestEntrance;

    @NotNull
    private final ClientMonitoringPolicyPrecisionDTO monitoringPolicyPrecision;

    @NotNull
    private final List<String> parentRegionIds;

    @NotNull
    private final List<RegionBeaconDTO> regionBeacons;

    @NotNull
    private final String regionId;

    @NotNull
    private final RegionLevelDTO regionLevel;

    @NotNull
    private final String regionName;

    @Nullable
    private final String sourceId;

    @Nullable
    private final Map<String, String> thirdPartyIdentifiers;

    public RegionDTO(int i, int i2, double d, @NotNull GeoPolygonDTO geoPolygonDTO, @Nullable GeoPointDTO geoPointDTO, @NotNull List<String> list, @NotNull List<RegionBeaconDTO> list2, @NotNull String str, @NotNull RegionLevelDTO regionLevelDTO, @NotNull String str2, @Nullable String str3, @Nullable Map<String, String> map, @NotNull ClientMonitoringPolicyPrecisionDTO clientMonitoringPolicyPrecisionDTO, @Nullable ClientMonitoringPolicyDTO clientMonitoringPolicyDTO) {
        Intrinsics.checkNotNullParameter(geoPolygonDTO, "geoPolygon");
        Intrinsics.checkNotNullParameter(list, "parentRegionIds");
        Intrinsics.checkNotNullParameter(list2, "regionBeacons");
        Intrinsics.checkNotNullParameter(str, "regionId");
        Intrinsics.checkNotNullParameter(regionLevelDTO, "regionLevel");
        Intrinsics.checkNotNullParameter(str2, "regionName");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyPrecisionDTO, "monitoringPolicyPrecision");
        this.abandonTimeoutMinutes = i;
        this.capacity = i2;
        this.distance = d;
        this.geoPolygon = geoPolygonDTO;
        this.guestEntrance = geoPointDTO;
        this.parentRegionIds = list;
        this.regionBeacons = list2;
        this.regionId = str;
        this.regionLevel = regionLevelDTO;
        this.regionName = str2;
        this.sourceId = str3;
        this.thirdPartyIdentifiers = map;
        this.monitoringPolicyPrecision = clientMonitoringPolicyPrecisionDTO;
        this.customMonitoringPolicy = clientMonitoringPolicyDTO;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAbandonTimeoutMinutes() {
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

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ClientMonitoringPolicyPrecisionDTO getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ClientMonitoringPolicyDTO getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCapacity() {
        return this.capacity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GeoPolygonDTO getGeoPolygon() {
        return this.geoPolygon;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GeoPointDTO getGuestEntrance() {
        return this.guestEntrance;
    }

    @NotNull
    public final List<String> component6() {
        return this.parentRegionIds;
    }

    @NotNull
    public final List<RegionBeaconDTO> component7() {
        return this.regionBeacons;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RegionLevelDTO getRegionLevel() {
        return this.regionLevel;
    }

    @NotNull
    public final RegionDTO copy(int abandonTimeoutMinutes, int capacity, double distance, @NotNull GeoPolygonDTO geoPolygon, @Nullable GeoPointDTO guestEntrance, @NotNull List<String> parentRegionIds, @NotNull List<RegionBeaconDTO> regionBeacons, @NotNull String regionId, @NotNull RegionLevelDTO regionLevel, @NotNull String regionName, @Nullable String sourceId, @Nullable Map<String, String> thirdPartyIdentifiers, @NotNull ClientMonitoringPolicyPrecisionDTO monitoringPolicyPrecision, @Nullable ClientMonitoringPolicyDTO customMonitoringPolicy) {
        Intrinsics.checkNotNullParameter(geoPolygon, "geoPolygon");
        Intrinsics.checkNotNullParameter(parentRegionIds, "parentRegionIds");
        Intrinsics.checkNotNullParameter(regionBeacons, "regionBeacons");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionLevel, "regionLevel");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(monitoringPolicyPrecision, "monitoringPolicyPrecision");
        return new RegionDTO(abandonTimeoutMinutes, capacity, distance, geoPolygon, guestEntrance, parentRegionIds, regionBeacons, regionId, regionLevel, regionName, sourceId, thirdPartyIdentifiers, monitoringPolicyPrecision, customMonitoringPolicy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionDTO)) {
            return false;
        }
        RegionDTO regionDTO = (RegionDTO) other;
        return this.abandonTimeoutMinutes == regionDTO.abandonTimeoutMinutes && this.capacity == regionDTO.capacity && Double.compare(this.distance, regionDTO.distance) == 0 && Intrinsics.areEqual(this.geoPolygon, regionDTO.geoPolygon) && Intrinsics.areEqual(this.guestEntrance, regionDTO.guestEntrance) && Intrinsics.areEqual(this.parentRegionIds, regionDTO.parentRegionIds) && Intrinsics.areEqual(this.regionBeacons, regionDTO.regionBeacons) && Intrinsics.areEqual(this.regionId, regionDTO.regionId) && this.regionLevel == regionDTO.regionLevel && Intrinsics.areEqual(this.regionName, regionDTO.regionName) && Intrinsics.areEqual(this.sourceId, regionDTO.sourceId) && Intrinsics.areEqual(this.thirdPartyIdentifiers, regionDTO.thirdPartyIdentifiers) && this.monitoringPolicyPrecision == regionDTO.monitoringPolicyPrecision && Intrinsics.areEqual(this.customMonitoringPolicy, regionDTO.customMonitoringPolicy);
    }

    public final int getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    @Nullable
    public final ClientMonitoringPolicyDTO getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    @Nullable
    public final Circle getDestinationGuestEntranceCircle() {
        Coordinates coordinates;
        GeoPointDTO geoPointDTO = this.guestEntrance;
        if (geoPointDTO == null || (coordinates = GeoPointDTOKt.toCoordinates(geoPointDTO)) == null) {
            return null;
        }
        return new Circle(coordinates, this.distance);
    }

    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    public final GeoPolygonDTO getGeoPolygon() {
        return this.geoPolygon;
    }

    @Nullable
    public final GeoPointDTO getGuestEntrance() {
        return this.guestEntrance;
    }

    @NotNull
    public final ClientMonitoringPolicyPrecisionDTO getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    @NotNull
    public final List<String> getParentRegionIds() {
        return this.parentRegionIds;
    }

    @NotNull
    public final List<RegionBeaconDTO> getRegionBeacons() {
        return this.regionBeacons;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final RegionLevelDTO getRegionLevel() {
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
        int iHashCode = ((((((Integer.hashCode(this.abandonTimeoutMinutes) * 31) + Integer.hashCode(this.capacity)) * 31) + Double.hashCode(this.distance)) * 31) + this.geoPolygon.hashCode()) * 31;
        GeoPointDTO geoPointDTO = this.guestEntrance;
        int iHashCode2 = (((((((((((iHashCode + (geoPointDTO == null ? 0 : geoPointDTO.hashCode())) * 31) + this.parentRegionIds.hashCode()) * 31) + this.regionBeacons.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.regionLevel.hashCode()) * 31) + this.regionName.hashCode()) * 31;
        String str = this.sourceId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.thirdPartyIdentifiers;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.monitoringPolicyPrecision.hashCode()) * 31;
        ClientMonitoringPolicyDTO clientMonitoringPolicyDTO = this.customMonitoringPolicy;
        return iHashCode4 + (clientMonitoringPolicyDTO != null ? clientMonitoringPolicyDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegionDTO(abandonTimeoutMinutes=" + this.abandonTimeoutMinutes + ", capacity=" + this.capacity + ", distance=" + this.distance + ", geoPolygon=" + this.geoPolygon + ", guestEntrance=" + this.guestEntrance + ", parentRegionIds=" + this.parentRegionIds + ", regionBeacons=" + this.regionBeacons + ", regionId=" + this.regionId + ", regionLevel=" + this.regionLevel + ", regionName=" + this.regionName + ", sourceId=" + this.sourceId + ", thirdPartyIdentifiers=" + this.thirdPartyIdentifiers + ", monitoringPolicyPrecision=" + this.monitoringPolicyPrecision + ", customMonitoringPolicy=" + this.customMonitoringPolicy + ")";
    }
}
