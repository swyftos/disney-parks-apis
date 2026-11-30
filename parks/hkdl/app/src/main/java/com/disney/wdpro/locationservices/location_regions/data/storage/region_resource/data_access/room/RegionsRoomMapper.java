package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPolygonData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionBeaconData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionLevelData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsRoomMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionEntity;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;", "<init>", "()V", "mapToData", "obj", "getDefaultMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "regionEntity", "mapFrom", MethodChannelParams.DATA, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRegionsRoomMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionsRoomMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsRoomMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1563#2:74\n1634#2,3:75\n1563#2:78\n1634#2,3:79\n*S KotlinDebug\n*F\n+ 1 RegionsRoomMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsRoomMapper\n*L\n21#1:74\n21#1:75,3\n52#1:78\n52#1:79,3\n*E\n"})
public final class RegionsRoomMapper implements DataMapper<List<? extends RegionEntity>, AvailableRegionsData> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionLevelData.values().length];
            try {
                iArr[RegionLevelData.TERRITORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionLevelData.DESTINATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionLevelData.AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RegionLevelData.LAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RegionLevelData.SUBLAND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RegionLevelData.LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RegionLevelData.SECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RegionLevelData.ZONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RegionLevelData.UNKNOWN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecisionData getDefaultMonitoringPolicy(RegionEntity regionEntity) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[regionEntity.getRegionLevel().ordinal()]) {
            case 1:
                return ClientMonitoringPolicyPrecisionData.LOW;
            case 2:
                return ClientMonitoringPolicyPrecisionData.MEDIUM;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return ClientMonitoringPolicyPrecisionData.HIGH;
            case 9:
                return ClientMonitoringPolicyPrecisionData.MEDIUM;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public /* bridge */ /* synthetic */ AvailableRegionsData mapToData(List<? extends RegionEntity> list) {
        return mapToData2((List<RegionEntity>) list);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public List<RegionEntity> mapFrom(AvailableRegionsData data) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        List<RegionData> availableRegionsData = data.getAvailableRegionsData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableRegionsData, 10));
        for (RegionData regionData : availableRegionsData) {
            arrayList.add(new RegionEntity(regionData.getRegionId(), regionData.getRegionName(), data.getServiceTimeStamp(), regionData.getAbandonTimeoutMinutes(), regionData.getCapacity(), regionData.getDistance(), regionData.getGeoPolygon(), regionData.getGuestEntrance(), regionData.getParentRegionIds(), regionData.getRegionBeacons(), regionData.getRegionLevel(), regionData.getSourceId(), regionData.getThirdPartyIdentifiers(), regionData.getMonitoringPolicyPrecision(), regionData.getCustomMonitoringPolicy()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: mapToData, reason: avoid collision after fix types in other method */
    public AvailableRegionsData mapToData2(List<RegionEntity> obj) throws NoWhenBranchMatchedException {
        Date date;
        Intrinsics.checkNotNullParameter(obj, "obj");
        RegionEntity regionEntity = (RegionEntity) CollectionsKt.firstOrNull(obj);
        if (regionEntity == null || (date = regionEntity.getServiceTimeStamp()) == null) {
            date = new Date();
        }
        List<RegionEntity> list = obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegionEntity regionEntity2 = (RegionEntity) it.next();
            int abandonTimeoutMinutes = regionEntity2.getAbandonTimeoutMinutes();
            int capacity = regionEntity2.getCapacity();
            double distance = regionEntity2.getDistance();
            GeoPolygonData geoPolygon = regionEntity2.getGeoPolygon();
            GeoPointData guestEntrance = regionEntity2.getGuestEntrance();
            List<String> parentRegionIds = regionEntity2.getParentRegionIds();
            List<RegionBeaconData> regionBeacons = regionEntity2.getRegionBeacons();
            String regionId = regionEntity2.getRegionId();
            RegionLevelData regionLevel = regionEntity2.getRegionLevel();
            String regionName = regionEntity2.getRegionName();
            String sourceId = regionEntity2.getSourceId();
            Map<String, String> thirdPartyIdentifiers = regionEntity2.getThirdPartyIdentifiers();
            ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision = regionEntity2.getMonitoringPolicyPrecision();
            Iterator it2 = it;
            if (monitoringPolicyPrecision == null) {
                monitoringPolicyPrecision = getDefaultMonitoringPolicy(regionEntity2);
            }
            arrayList.add(new RegionData(abandonTimeoutMinutes, capacity, distance, geoPolygon, guestEntrance, parentRegionIds, regionBeacons, regionId, regionLevel, regionName, sourceId, thirdPartyIdentifiers, monitoringPolicyPrecision, regionEntity2.getCustomMonitoringPolicy()));
            it = it2;
        }
        return new AvailableRegionsData(date, arrayList);
    }
}
