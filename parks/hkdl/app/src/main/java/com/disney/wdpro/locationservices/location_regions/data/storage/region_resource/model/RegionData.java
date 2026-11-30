package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigMonitoringPolicyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\u0012HÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016HÆ\u0003J\t\u0010A\u001a\u00020\u0018HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u001aHÆ\u0003Jµ\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\t\u0010H\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006I"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionData;", C4Constants.LogDomain.DEFAULT, "abandonTimeoutMinutes", C4Constants.LogDomain.DEFAULT, "capacity", "distance", C4Constants.LogDomain.DEFAULT, "geoPolygon", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "guestEntrance", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "parentRegionIds", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "regionBeacons", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionBeaconData;", "regionId", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "regionName", "sourceId", "thirdPartyIdentifiers", C4Constants.LogDomain.DEFAULT, "monitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "customMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "<init>", "(IIDLcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;)V", "getAbandonTimeoutMinutes", "()I", "getCapacity", "getDistance", "()D", "getGeoPolygon", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "getGuestEntrance", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "getParentRegionIds", "()Ljava/util/List;", "getRegionBeacons", "getRegionId", "()Ljava/lang/String;", "getRegionLevel", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "getRegionName", "getSourceId", "getThirdPartyIdentifiers", "()Ljava/util/Map;", "getMonitoringPolicyPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "getCustomMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegionData {
    private final int abandonTimeoutMinutes;
    private final int capacity;
    private final ClientConfigMonitoringPolicyData customMonitoringPolicy;
    private final double distance;
    private final GeoPolygonData geoPolygon;
    private final GeoPointData guestEntrance;
    private final ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision;
    private final List<String> parentRegionIds;
    private final List<RegionBeaconData> regionBeacons;
    private final String regionId;
    private final RegionLevelData regionLevel;
    private final String regionName;
    private final String sourceId;
    private final Map<String, String> thirdPartyIdentifiers;

    public RegionData(int i, int i2, double d, GeoPolygonData geoPolygonData, GeoPointData geoPointData, List<String> list, List<RegionBeaconData> list2, String str, RegionLevelData regionLevelData, String str2, String str3, Map<String, String> map, ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData, ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData) {
        Intrinsics.checkNotNullParameter(geoPolygonData, "geoPolygon");
        Intrinsics.checkNotNullParameter(list, "parentRegionIds");
        Intrinsics.checkNotNullParameter(list2, "regionBeacons");
        Intrinsics.checkNotNullParameter(str, "regionId");
        Intrinsics.checkNotNullParameter(regionLevelData, "regionLevel");
        Intrinsics.checkNotNullParameter(str2, "regionName");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyPrecisionData, "monitoringPolicyPrecision");
        this.abandonTimeoutMinutes = i;
        this.capacity = i2;
        this.distance = d;
        this.geoPolygon = geoPolygonData;
        this.guestEntrance = geoPointData;
        this.parentRegionIds = list;
        this.regionBeacons = list2;
        this.regionId = str;
        this.regionLevel = regionLevelData;
        this.regionName = str2;
        this.sourceId = str3;
        this.thirdPartyIdentifiers = map;
        this.monitoringPolicyPrecision = clientMonitoringPolicyPrecisionData;
        this.customMonitoringPolicy = clientConfigMonitoringPolicyData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    public final Map<String, String> component12() {
        return this.thirdPartyIdentifiers;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ClientMonitoringPolicyPrecisionData getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ClientConfigMonitoringPolicyData getCustomMonitoringPolicy() {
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GeoPolygonData getGeoPolygon() {
        return this.geoPolygon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GeoPointData getGuestEntrance() {
        return this.guestEntrance;
    }

    public final List<String> component6() {
        return this.parentRegionIds;
    }

    public final List<RegionBeaconData> component7() {
        return this.regionBeacons;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RegionLevelData getRegionLevel() {
        return this.regionLevel;
    }

    public final RegionData copy(int abandonTimeoutMinutes, int capacity, double distance, GeoPolygonData geoPolygon, GeoPointData guestEntrance, List<String> parentRegionIds, List<RegionBeaconData> regionBeacons, String regionId, RegionLevelData regionLevel, String regionName, String sourceId, Map<String, String> thirdPartyIdentifiers, ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision, ClientConfigMonitoringPolicyData customMonitoringPolicy) {
        Intrinsics.checkNotNullParameter(geoPolygon, "geoPolygon");
        Intrinsics.checkNotNullParameter(parentRegionIds, "parentRegionIds");
        Intrinsics.checkNotNullParameter(regionBeacons, "regionBeacons");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionLevel, "regionLevel");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(monitoringPolicyPrecision, "monitoringPolicyPrecision");
        return new RegionData(abandonTimeoutMinutes, capacity, distance, geoPolygon, guestEntrance, parentRegionIds, regionBeacons, regionId, regionLevel, regionName, sourceId, thirdPartyIdentifiers, monitoringPolicyPrecision, customMonitoringPolicy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionData)) {
            return false;
        }
        RegionData regionData = (RegionData) other;
        return this.abandonTimeoutMinutes == regionData.abandonTimeoutMinutes && this.capacity == regionData.capacity && Double.compare(this.distance, regionData.distance) == 0 && Intrinsics.areEqual(this.geoPolygon, regionData.geoPolygon) && Intrinsics.areEqual(this.guestEntrance, regionData.guestEntrance) && Intrinsics.areEqual(this.parentRegionIds, regionData.parentRegionIds) && Intrinsics.areEqual(this.regionBeacons, regionData.regionBeacons) && Intrinsics.areEqual(this.regionId, regionData.regionId) && this.regionLevel == regionData.regionLevel && Intrinsics.areEqual(this.regionName, regionData.regionName) && Intrinsics.areEqual(this.sourceId, regionData.sourceId) && Intrinsics.areEqual(this.thirdPartyIdentifiers, regionData.thirdPartyIdentifiers) && this.monitoringPolicyPrecision == regionData.monitoringPolicyPrecision && Intrinsics.areEqual(this.customMonitoringPolicy, regionData.customMonitoringPolicy);
    }

    public final int getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final ClientConfigMonitoringPolicyData getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final GeoPolygonData getGeoPolygon() {
        return this.geoPolygon;
    }

    public final GeoPointData getGuestEntrance() {
        return this.guestEntrance;
    }

    public final ClientMonitoringPolicyPrecisionData getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    public final List<String> getParentRegionIds() {
        return this.parentRegionIds;
    }

    public final List<RegionBeaconData> getRegionBeacons() {
        return this.regionBeacons;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final RegionLevelData getRegionLevel() {
        return this.regionLevel;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final Map<String, String> getThirdPartyIdentifiers() {
        return this.thirdPartyIdentifiers;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.abandonTimeoutMinutes) * 31) + Integer.hashCode(this.capacity)) * 31) + Double.hashCode(this.distance)) * 31) + this.geoPolygon.hashCode()) * 31;
        GeoPointData geoPointData = this.guestEntrance;
        int iHashCode2 = (((((((((((iHashCode + (geoPointData == null ? 0 : geoPointData.hashCode())) * 31) + this.parentRegionIds.hashCode()) * 31) + this.regionBeacons.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.regionLevel.hashCode()) * 31) + this.regionName.hashCode()) * 31;
        String str = this.sourceId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.thirdPartyIdentifiers;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.monitoringPolicyPrecision.hashCode()) * 31;
        ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData = this.customMonitoringPolicy;
        return iHashCode4 + (clientConfigMonitoringPolicyData != null ? clientConfigMonitoringPolicyData.hashCode() : 0);
    }

    public String toString() {
        return "RegionData(abandonTimeoutMinutes=" + this.abandonTimeoutMinutes + ", capacity=" + this.capacity + ", distance=" + this.distance + ", geoPolygon=" + this.geoPolygon + ", guestEntrance=" + this.guestEntrance + ", parentRegionIds=" + this.parentRegionIds + ", regionBeacons=" + this.regionBeacons + ", regionId=" + this.regionId + ", regionLevel=" + this.regionLevel + ", regionName=" + this.regionName + ", sourceId=" + this.sourceId + ", thirdPartyIdentifiers=" + this.thirdPartyIdentifiers + ", monitoringPolicyPrecision=" + this.monitoringPolicyPrecision + ", customMonitoringPolicy=" + this.customMonitoringPolicy + ")";
    }
}
