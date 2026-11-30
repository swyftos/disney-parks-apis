package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.ExteriorRing;
import com.disney.wdpro.locationservices.location_regions.commons.models.InteriorRing;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPolygonDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionBeaconDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.CoordinatesData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.ExteriorRingData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPolygonData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.InteriorRingData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionBeaconData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionLevelData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigMonitoringPolicyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\n\u001a\u00020\u001cH\u0002J\u0010\u0010\f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u001cH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\n\u001a\u00020\u001cH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\u001cH\u0002J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00172\u0006\u0010\n\u001a\u00020\u001cH\u0002¨\u0006%"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;", "<init>", "()V", "mapToData", "obj", "getCustomMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "region", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getMonitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "monitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "getGeoPolygonData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "getGeoPointData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "getRegionLevelData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "getRegionBeaconData", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionBeaconData;", "mapFrom", MethodChannelParams.DATA, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionData;", "getGeoPolygonDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPolygonDTO;", "getGeoPointDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPointDTO;", "getRegionLevelDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "getRegionBeaconDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionBeaconDTO;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAvailableRegionsDataMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvailableRegionsDataMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,199:1\n1563#2:200\n1634#2,3:201\n1563#2:204\n1634#2,2:205\n1563#2:207\n1634#2,3:208\n1636#2:211\n1563#2:212\n1634#2,3:213\n1563#2:216\n1634#2,3:217\n1563#2:220\n1634#2,2:221\n1563#2:223\n1634#2,3:224\n1636#2:227\n1563#2:228\n1634#2,3:229\n*S KotlinDebug\n*F\n+ 1 AvailableRegionsDataMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper\n*L\n29#1:200\n29#1:201,3\n74#1:204\n74#1:205,2\n75#1:207\n75#1:208,3\n74#1:211\n114#1:212\n114#1:213,3\n120#1:216\n120#1:217,3\n166#1:220\n166#1:221,2\n167#1:223\n167#1:224,3\n166#1:227\n197#1:228\n197#1:229,3\n*E\n"})
public final class AvailableRegionsDataMapper implements DataMapper<AvailableRegionsDTO, AvailableRegionsData> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[ClientMonitoringPolicyPrecisionDTO.values().length];
            try {
                iArr[ClientMonitoringPolicyPrecisionDTO.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClientMonitoringPolicyPrecisionDTO.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClientMonitoringPolicyPrecisionDTO.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ClientMonitoringPolicyPrecisionDTO.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ClientMonitoringPolicyPrecisionDTO.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RegionLevelDTO.values().length];
            try {
                iArr2[RegionLevelDTO.TERRITORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RegionLevelDTO.AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RegionLevelDTO.DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RegionLevelDTO.LAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RegionLevelDTO.SUBLAND.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[RegionLevelDTO.LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[RegionLevelDTO.ZONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[RegionLevelDTO.SECTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ClientMonitoringPolicyPrecisionData.values().length];
            try {
                iArr3[ClientMonitoringPolicyPrecisionData.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[ClientMonitoringPolicyPrecisionData.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[ClientMonitoringPolicyPrecisionData.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[ClientMonitoringPolicyPrecisionData.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ClientMonitoringPolicyPrecisionData.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[RegionLevelData.values().length];
            try {
                iArr4[RegionLevelData.TERRITORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[RegionLevelData.AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[RegionLevelData.DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[RegionLevelData.LAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[RegionLevelData.SUBLAND.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[RegionLevelData.LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr4[RegionLevelData.SECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr4[RegionLevelData.ZONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    private final ClientConfigMonitoringPolicyData getCustomMonitoringPolicy(RegionDTO region) {
        ClientMonitoringPolicyDTO customMonitoringPolicy = region.getCustomMonitoringPolicy();
        if (customMonitoringPolicy != null) {
            return new ClientConfigMonitoringPolicyData(getMonitoringPolicyPrecision(customMonitoringPolicy.getPolicyPrecision()), customMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters(), customMonitoringPolicy.getLocationPollingDistanceFilterInMeters(), customMonitoringPolicy.getLocationPollingFrequencyInSeconds());
        }
        return null;
    }

    private final GeoPointDTO getGeoPointDTO(RegionData region) {
        if (region.getGuestEntrance() != null) {
            return new GeoPointDTO(CollectionsKt.toList(region.getGuestEntrance().getCoordinates()), region.getGuestEntrance().getType());
        }
        return null;
    }

    private final GeoPointData getGeoPointData(RegionDTO region) {
        if (region.getGuestEntrance() != null) {
            return new GeoPointData(CollectionsKt.toList(region.getGuestEntrance().getCoordinates()), region.getGuestEntrance().getType());
        }
        return null;
    }

    private final GeoPolygonDTO getGeoPolygonDTO(RegionData region) {
        ExteriorRingData exteriorRing = region.getGeoPolygon().getExteriorRing();
        String type = region.getGeoPolygon().getType();
        List<InteriorRingData> interiorRings = exteriorRing.getInteriorRings();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(interiorRings, 10));
        Iterator<T> it = interiorRings.iterator();
        while (it.hasNext()) {
            List<CoordinatesData> coordinates = ((InteriorRingData) it.next()).getCoordinates();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(coordinates, 10));
            for (CoordinatesData coordinatesData : coordinates) {
                arrayList2.add(new Coordinates(coordinatesData.getLatitude(), coordinatesData.getLongitude()));
            }
            arrayList.add(new InteriorRing(arrayList2));
        }
        return new GeoPolygonDTO(new ExteriorRing(arrayList), type);
    }

    private final GeoPolygonData getGeoPolygonData(RegionDTO region) {
        ExteriorRing exteriorRing = region.getGeoPolygon().getExteriorRing();
        String type = region.getGeoPolygon().getType();
        List<InteriorRing> interiorRings = exteriorRing.getInteriorRings();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(interiorRings, 10));
        Iterator<T> it = interiorRings.iterator();
        while (it.hasNext()) {
            List<Coordinates> coordinates = ((InteriorRing) it.next()).getCoordinates();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(coordinates, 10));
            for (Coordinates coordinates2 : coordinates) {
                arrayList2.add(new CoordinatesData(coordinates2.getLatitude(), coordinates2.getLongitude()));
            }
            arrayList.add(new InteriorRingData(arrayList2));
        }
        return new GeoPolygonData(new ExteriorRingData(arrayList), type);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecisionData getMonitoringPolicyPrecision(ClientMonitoringPolicyPrecisionDTO monitoringPolicy) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[monitoringPolicy.ordinal()];
        if (i == 1) {
            return ClientMonitoringPolicyPrecisionData.CUSTOM;
        }
        if (i == 2) {
            return ClientMonitoringPolicyPrecisionData.HIGH;
        }
        if (i == 3) {
            return ClientMonitoringPolicyPrecisionData.MEDIUM;
        }
        if (i == 4) {
            return ClientMonitoringPolicyPrecisionData.LOW;
        }
        if (i == 5) {
            return ClientMonitoringPolicyPrecisionData.NONE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final List<RegionBeaconDTO> getRegionBeaconDTO(RegionData region) {
        List<RegionBeaconData> regionBeacons = region.getRegionBeacons();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(regionBeacons, 10));
        for (RegionBeaconData regionBeaconData : regionBeacons) {
            arrayList.add(new RegionBeaconDTO());
        }
        return arrayList;
    }

    private final List<RegionBeaconData> getRegionBeaconData(RegionDTO region) {
        List<RegionBeaconDTO> regionBeacons = region.getRegionBeacons();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(regionBeacons, 10));
        for (RegionBeaconDTO regionBeaconDTO : regionBeacons) {
            arrayList.add(new RegionBeaconData());
        }
        return arrayList;
    }

    private final RegionLevelDTO getRegionLevelDTO(RegionData region) {
        switch (WhenMappings.$EnumSwitchMapping$3[region.getRegionLevel().ordinal()]) {
            case 1:
                return RegionLevelDTO.TERRITORY;
            case 2:
                return RegionLevelDTO.AREA;
            case 3:
                return RegionLevelDTO.DESTINATION;
            case 4:
                return RegionLevelDTO.LAND;
            case 5:
                return RegionLevelDTO.SUBLAND;
            case 6:
                return RegionLevelDTO.LOCATION;
            case 7:
                return RegionLevelDTO.SECTION;
            case 8:
                return RegionLevelDTO.ZONE;
            default:
                return RegionLevelDTO.UNKNOWN;
        }
    }

    private final RegionLevelData getRegionLevelData(RegionDTO region) {
        switch (WhenMappings.$EnumSwitchMapping$1[region.getRegionLevel().ordinal()]) {
            case 1:
                return RegionLevelData.TERRITORY;
            case 2:
                return RegionLevelData.AREA;
            case 3:
                return RegionLevelData.DESTINATION;
            case 4:
                return RegionLevelData.LAND;
            case 5:
                return RegionLevelData.SUBLAND;
            case 6:
                return RegionLevelData.LOCATION;
            case 7:
                return RegionLevelData.ZONE;
            case 8:
                return RegionLevelData.SECTION;
            default:
                return RegionLevelData.UNKNOWN;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public AvailableRegionsDTO mapFrom(AvailableRegionsData data) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        List<RegionData> availableRegionsData = data.getAvailableRegionsData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableRegionsData, 10));
        for (Iterator it = availableRegionsData.iterator(); it.hasNext(); it = it) {
            RegionData regionData = (RegionData) it.next();
            arrayList.add(new RegionDTO(regionData.getAbandonTimeoutMinutes(), regionData.getCapacity(), regionData.getDistance(), getGeoPolygonDTO(regionData), getGeoPointDTO(regionData), regionData.getParentRegionIds(), getRegionBeaconDTO(regionData), regionData.getRegionId(), getRegionLevelDTO(regionData), regionData.getRegionName(), regionData.getSourceId(), regionData.getThirdPartyIdentifiers(), getMonitoringPolicyPrecision(regionData.getMonitoringPolicyPrecision()), getCustomMonitoringPolicy(regionData)));
        }
        return new AvailableRegionsDTO(data.getServiceTimeStamp(), arrayList);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public AvailableRegionsData mapToData(AvailableRegionsDTO obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        List<RegionDTO> availableRegions = obj.getAvailableRegions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableRegions, 10));
        for (Iterator it = availableRegions.iterator(); it.hasNext(); it = it) {
            RegionDTO regionDTO = (RegionDTO) it.next();
            arrayList.add(new RegionData(regionDTO.getAbandonTimeoutMinutes(), regionDTO.getCapacity(), regionDTO.getDistance(), getGeoPolygonData(regionDTO), getGeoPointData(regionDTO), regionDTO.getParentRegionIds(), getRegionBeaconData(regionDTO), regionDTO.getRegionId(), getRegionLevelData(regionDTO), regionDTO.getRegionName(), regionDTO.getSourceId(), regionDTO.getThirdPartyIdentifiers(), getMonitoringPolicyPrecision(regionDTO.getMonitoringPolicyPrecision()), getCustomMonitoringPolicy(regionDTO)));
        }
        return new AvailableRegionsData(obj.getRegionsTimestamp(), arrayList);
    }

    private final ClientMonitoringPolicyDTO getCustomMonitoringPolicy(RegionData region) {
        ClientConfigMonitoringPolicyData customMonitoringPolicy = region.getCustomMonitoringPolicy();
        if (customMonitoringPolicy != null) {
            return new ClientMonitoringPolicyDTO(getMonitoringPolicyPrecision(customMonitoringPolicy.getPolicyPrecision()), customMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters(), customMonitoringPolicy.getLocationPollingDistanceFilterInMeters(), customMonitoringPolicy.getLocationPollingFrequencyInSeconds());
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecisionDTO getMonitoringPolicyPrecision(ClientMonitoringPolicyPrecisionData monitoringPolicy) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$2[monitoringPolicy.ordinal()];
        if (i == 1) {
            return ClientMonitoringPolicyPrecisionDTO.CUSTOM;
        }
        if (i == 2) {
            return ClientMonitoringPolicyPrecisionDTO.HIGH;
        }
        if (i == 3) {
            return ClientMonitoringPolicyPrecisionDTO.MEDIUM;
        }
        if (i == 4) {
            return ClientMonitoringPolicyPrecisionDTO.LOW;
        }
        if (i == 5) {
            return ClientMonitoringPolicyPrecisionDTO.NONE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
