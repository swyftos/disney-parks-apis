package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPolygonData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionBeaconData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionLevelData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigMonitoringPolicyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0015HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u001cHÆ\u0003JÁ\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001J\u0013\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\bHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R$\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006N"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionEntity;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionName", "serviceTimeStamp", "Ljava/util/Date;", "abandonTimeoutMinutes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "capacity", "distance", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geoPolygon", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "guestEntrance", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "parentRegionIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionBeacons", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionBeaconData;", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "sourceId", "thirdPartyIdentifiers", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "monitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "customMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;IIDLcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getServiceTimeStamp", "()Ljava/util/Date;", "getAbandonTimeoutMinutes", "()I", "getCapacity", "getDistance", "()D", "getGeoPolygon", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "getGuestEntrance", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "getParentRegionIds", "()Ljava/util/List;", "getRegionBeacons", "getRegionLevel", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "getSourceId", "getThirdPartyIdentifiers", "()Ljava/util/Map;", "getMonitoringPolicyPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "getCustomMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RegionEntity {
    private final int abandonTimeoutMinutes;
    private final int capacity;

    @Nullable
    private final ClientConfigMonitoringPolicyData customMonitoringPolicy;
    private final double distance;

    @NotNull
    private final GeoPolygonData geoPolygon;

    @Nullable
    private final GeoPointData guestEntrance;

    @Nullable
    private final ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision;

    @NotNull
    private final List<String> parentRegionIds;

    @NotNull
    private final List<RegionBeaconData> regionBeacons;

    @NotNull
    private final String regionId;

    @NotNull
    private final RegionLevelData regionLevel;

    @NotNull
    private final String regionName;

    @NotNull
    private final Date serviceTimeStamp;

    @Nullable
    private final String sourceId;

    @Nullable
    private final Map<String, String> thirdPartyIdentifiers;

    public RegionEntity(@NotNull String str, @NotNull String str2, @NotNull Date date, int i, int i2, double d, @NotNull GeoPolygonData geoPolygonData, @Nullable GeoPointData geoPointData, @NotNull List<String> list, @NotNull List<RegionBeaconData> list2, @NotNull RegionLevelData regionLevelData, @Nullable String str3, @Nullable Map<String, String> map, @Nullable ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData, @Nullable ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData) {
        Intrinsics.checkNotNullParameter(str, "regionId");
        Intrinsics.checkNotNullParameter(str2, "regionName");
        Intrinsics.checkNotNullParameter(date, "serviceTimeStamp");
        Intrinsics.checkNotNullParameter(geoPolygonData, "geoPolygon");
        Intrinsics.checkNotNullParameter(list, "parentRegionIds");
        Intrinsics.checkNotNullParameter(list2, "regionBeacons");
        Intrinsics.checkNotNullParameter(regionLevelData, "regionLevel");
        this.regionId = str;
        this.regionName = str2;
        this.serviceTimeStamp = date;
        this.abandonTimeoutMinutes = i;
        this.capacity = i2;
        this.distance = d;
        this.geoPolygon = geoPolygonData;
        this.guestEntrance = geoPointData;
        this.parentRegionIds = list;
        this.regionBeacons = list2;
        this.regionLevel = regionLevelData;
        this.sourceId = str3;
        this.thirdPartyIdentifiers = map;
        this.monitoringPolicyPrecision = clientMonitoringPolicyPrecisionData;
        this.customMonitoringPolicy = clientConfigMonitoringPolicyData;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final List<RegionBeaconData> component10() {
        return this.regionBeacons;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final RegionLevelData getRegionLevel() {
        return this.regionLevel;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final Map<String, String> component13() {
        return this.thirdPartyIdentifiers;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ClientMonitoringPolicyPrecisionData getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ClientConfigMonitoringPolicyData getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getServiceTimeStamp() {
        return this.serviceTimeStamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCapacity() {
        return this.capacity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GeoPolygonData getGeoPolygon() {
        return this.geoPolygon;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GeoPointData getGuestEntrance() {
        return this.guestEntrance;
    }

    @NotNull
    public final List<String> component9() {
        return this.parentRegionIds;
    }

    @NotNull
    public final RegionEntity copy(@NotNull String regionId, @NotNull String regionName, @NotNull Date serviceTimeStamp, int abandonTimeoutMinutes, int capacity, double distance, @NotNull GeoPolygonData geoPolygon, @Nullable GeoPointData guestEntrance, @NotNull List<String> parentRegionIds, @NotNull List<RegionBeaconData> regionBeacons, @NotNull RegionLevelData regionLevel, @Nullable String sourceId, @Nullable Map<String, String> thirdPartyIdentifiers, @Nullable ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision, @Nullable ClientConfigMonitoringPolicyData customMonitoringPolicy) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(serviceTimeStamp, "serviceTimeStamp");
        Intrinsics.checkNotNullParameter(geoPolygon, "geoPolygon");
        Intrinsics.checkNotNullParameter(parentRegionIds, "parentRegionIds");
        Intrinsics.checkNotNullParameter(regionBeacons, "regionBeacons");
        Intrinsics.checkNotNullParameter(regionLevel, "regionLevel");
        return new RegionEntity(regionId, regionName, serviceTimeStamp, abandonTimeoutMinutes, capacity, distance, geoPolygon, guestEntrance, parentRegionIds, regionBeacons, regionLevel, sourceId, thirdPartyIdentifiers, monitoringPolicyPrecision, customMonitoringPolicy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionEntity)) {
            return false;
        }
        RegionEntity regionEntity = (RegionEntity) other;
        return Intrinsics.areEqual(this.regionId, regionEntity.regionId) && Intrinsics.areEqual(this.regionName, regionEntity.regionName) && Intrinsics.areEqual(this.serviceTimeStamp, regionEntity.serviceTimeStamp) && this.abandonTimeoutMinutes == regionEntity.abandonTimeoutMinutes && this.capacity == regionEntity.capacity && Double.compare(this.distance, regionEntity.distance) == 0 && Intrinsics.areEqual(this.geoPolygon, regionEntity.geoPolygon) && Intrinsics.areEqual(this.guestEntrance, regionEntity.guestEntrance) && Intrinsics.areEqual(this.parentRegionIds, regionEntity.parentRegionIds) && Intrinsics.areEqual(this.regionBeacons, regionEntity.regionBeacons) && this.regionLevel == regionEntity.regionLevel && Intrinsics.areEqual(this.sourceId, regionEntity.sourceId) && Intrinsics.areEqual(this.thirdPartyIdentifiers, regionEntity.thirdPartyIdentifiers) && this.monitoringPolicyPrecision == regionEntity.monitoringPolicyPrecision && Intrinsics.areEqual(this.customMonitoringPolicy, regionEntity.customMonitoringPolicy);
    }

    public final int getAbandonTimeoutMinutes() {
        return this.abandonTimeoutMinutes;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    @Nullable
    public final ClientConfigMonitoringPolicyData getCustomMonitoringPolicy() {
        return this.customMonitoringPolicy;
    }

    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    public final GeoPolygonData getGeoPolygon() {
        return this.geoPolygon;
    }

    @Nullable
    public final GeoPointData getGuestEntrance() {
        return this.guestEntrance;
    }

    @Nullable
    public final ClientMonitoringPolicyPrecisionData getMonitoringPolicyPrecision() {
        return this.monitoringPolicyPrecision;
    }

    @NotNull
    public final List<String> getParentRegionIds() {
        return this.parentRegionIds;
    }

    @NotNull
    public final List<RegionBeaconData> getRegionBeacons() {
        return this.regionBeacons;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final RegionLevelData getRegionLevel() {
        return this.regionLevel;
    }

    @NotNull
    public final String getRegionName() {
        return this.regionName;
    }

    @NotNull
    public final Date getServiceTimeStamp() {
        return this.serviceTimeStamp;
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
        int iHashCode = ((((((((((((this.regionId.hashCode() * 31) + this.regionName.hashCode()) * 31) + this.serviceTimeStamp.hashCode()) * 31) + Integer.hashCode(this.abandonTimeoutMinutes)) * 31) + Integer.hashCode(this.capacity)) * 31) + Double.hashCode(this.distance)) * 31) + this.geoPolygon.hashCode()) * 31;
        GeoPointData geoPointData = this.guestEntrance;
        int iHashCode2 = (((((((iHashCode + (geoPointData == null ? 0 : geoPointData.hashCode())) * 31) + this.parentRegionIds.hashCode()) * 31) + this.regionBeacons.hashCode()) * 31) + this.regionLevel.hashCode()) * 31;
        String str = this.sourceId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.thirdPartyIdentifiers;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData = this.monitoringPolicyPrecision;
        int iHashCode5 = (iHashCode4 + (clientMonitoringPolicyPrecisionData == null ? 0 : clientMonitoringPolicyPrecisionData.hashCode())) * 31;
        ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData = this.customMonitoringPolicy;
        return iHashCode5 + (clientConfigMonitoringPolicyData != null ? clientConfigMonitoringPolicyData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegionEntity(regionId=" + this.regionId + ", regionName=" + this.regionName + ", serviceTimeStamp=" + this.serviceTimeStamp + ", abandonTimeoutMinutes=" + this.abandonTimeoutMinutes + ", capacity=" + this.capacity + ", distance=" + this.distance + ", geoPolygon=" + this.geoPolygon + ", guestEntrance=" + this.guestEntrance + ", parentRegionIds=" + this.parentRegionIds + ", regionBeacons=" + this.regionBeacons + ", regionLevel=" + this.regionLevel + ", sourceId=" + this.sourceId + ", thirdPartyIdentifiers=" + this.thirdPartyIdentifiers + ", monitoringPolicyPrecision=" + this.monitoringPolicyPrecision + ", customMonitoringPolicy=" + this.customMonitoringPolicy + ")";
    }
}
