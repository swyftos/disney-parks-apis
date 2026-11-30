package com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.ExteriorRing;
import com.disney.wdpro.locationservices.location_regions.commons.models.InteriorRing;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPolygonDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionBeaconDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import com.disney.wdpro.locationservices.location_regions.services.models.AvailableRegions;
import com.disney.wdpro.locationservices.location_regions.services.models.Region;
import com.disney.wdpro.locationservices.location_regions.services.models.RegionBeacon;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicy;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicyPrecision;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001b\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006&"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/AvailableRegionsDTOMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/services/models/AvailableRegions;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "<init>", "()V", "map", "input", "getDefaultMonitoringPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "getMonitoringPolicyPrecision", "monitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "getGeoPolygonDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPolygonDTO;", "region", "Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", "getExteriorRing", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/ExteriorRing;", "isCoordinate", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "points", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "([Ljava/lang/Double;)Z", "getGeoPointDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPointDTO;", "getParentRegionIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getRegionLevelDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "getRegionBeaconDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionBeaconDTO;", "getCustomMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvailableRegionsDTOMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvailableRegionsDTOMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/AvailableRegionsDTOMapper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n11561#2:131\n11896#2,2:132\n11898#2:135\n11561#2:136\n11896#2,2:137\n3919#2:139\n4434#2,2:140\n11898#2:146\n11561#2:147\n11896#2,3:148\n1#3:134\n1563#4:142\n1634#4,3:143\n*S KotlinDebug\n*F\n+ 1 AvailableRegionsDTOMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/AvailableRegionsDTOMapper\n*L\n31#1:131\n31#1:132,2\n31#1:135\n81#1:136\n81#1:137,2\n83#1:139\n83#1:140,2\n81#1:146\n117#1:147\n117#1:148,3\n84#1:142\n84#1:143,3\n*E\n"})
public final class AvailableRegionsDTOMapper implements Mapper<AvailableRegions, AvailableRegionsDTO> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[RegionLevel.values().length];
            try {
                iArr[RegionLevel.TERRITORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionLevel.DESTINATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionLevel.AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RegionLevel.LAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RegionLevel.SUBLAND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RegionLevel.LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RegionLevel.SECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RegionLevel.ZONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ClientMonitoringPolicyPrecision.values().length];
            try {
                iArr2[ClientMonitoringPolicyPrecision.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public AvailableRegionsDTOMapper() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyDTO getCustomMonitoringPolicy(Region region) throws NoWhenBranchMatchedException {
        ClientMonitoringPolicy customMonitoringPolicy = region.getCustomMonitoringPolicy();
        if (customMonitoringPolicy == null) {
            return null;
        }
        ClientMonitoringPolicyPrecisionDTO monitoringPolicyPrecision = getMonitoringPolicyPrecision(customMonitoringPolicy.getPolicyPrecision());
        Integer locationMovementMonitoringRadiusInMeters = customMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
        return new ClientMonitoringPolicyDTO(monitoringPolicyPrecision, locationMovementMonitoringRadiusInMeters != null ? locationMovementMonitoringRadiusInMeters.intValue() : -1, customMonitoringPolicy.getLocationPollingDistanceFilterInMeters(), customMonitoringPolicy.getLocationPollingFrequencyInSeconds());
    }

    private final ClientMonitoringPolicyPrecisionDTO getDefaultMonitoringPrecision(RegionLevel regionLevel) {
        switch (regionLevel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[regionLevel.ordinal()]) {
            case 1:
                return ClientMonitoringPolicyPrecisionDTO.LOW;
            case 2:
                return ClientMonitoringPolicyPrecisionDTO.MEDIUM;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return ClientMonitoringPolicyPrecisionDTO.HIGH;
            default:
                return ClientMonitoringPolicyPrecisionDTO.LOW;
        }
    }

    private final ExteriorRing getExteriorRing(Region region) {
        Double[][][] coordinates = region.getGeoPolygon().getCoordinates();
        ArrayList arrayList = new ArrayList(coordinates.length);
        for (Double[][] dArr : coordinates) {
            ArrayList<Double[]> arrayList2 = new ArrayList();
            for (Double[] dArr2 : dArr) {
                if (isCoordinate(dArr2)) {
                    arrayList2.add(dArr2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (Double[] dArr3 : arrayList2) {
                arrayList3.add(new Coordinates(((Number) ArraysKt.last(dArr3)).doubleValue(), ((Number) ArraysKt.first(dArr3)).doubleValue()));
            }
            arrayList.add(new InteriorRing(arrayList3));
        }
        return new ExteriorRing(arrayList);
    }

    private final GeoPointDTO getGeoPointDTO(Region region) {
        if (region.getGuestEntrance() != null) {
            return new GeoPointDTO(ArraysKt.toList(region.getGuestEntrance().getCoordinates()), region.getGuestEntrance().getType());
        }
        return null;
    }

    private final GeoPolygonDTO getGeoPolygonDTO(Region region) {
        return new GeoPolygonDTO(getExteriorRing(region), region.getGeoPolygon().getType());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecisionDTO getMonitoringPolicyPrecision(ClientMonitoringPolicyPrecision monitoringPolicy) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[monitoringPolicy.ordinal()];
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

    private final List<String> getParentRegionIds(Region region) {
        List<String> list;
        String[] parentRegionIds = region.getParentRegionIds();
        return (parentRegionIds == null || (list = ArraysKt.toList(parentRegionIds)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final List<RegionBeaconDTO> getRegionBeaconDTO(Region region) {
        RegionBeacon[] regionBeacons = region.getRegionBeacons();
        if (regionBeacons == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(regionBeacons.length);
        for (RegionBeacon regionBeacon : regionBeacons) {
            arrayList.add(new RegionBeaconDTO());
        }
        return arrayList;
    }

    private final RegionLevelDTO getRegionLevelDTO(Region region) {
        RegionLevel regionLevel = region.getRegionLevel();
        switch (regionLevel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[regionLevel.ordinal()]) {
            case 1:
                return RegionLevelDTO.TERRITORY;
            case 2:
                return RegionLevelDTO.DESTINATION;
            case 3:
                return RegionLevelDTO.AREA;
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

    private final boolean isCoordinate(Double[] points) {
        return points.length == 2;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    @NotNull
    public AvailableRegionsDTO map(@NotNull AvailableRegions input) {
        ClientMonitoringPolicyPrecisionDTO defaultMonitoringPrecision;
        Intrinsics.checkNotNullParameter(input, "input");
        Region[] availableRegions = input.getAvailableRegions();
        ArrayList arrayList = new ArrayList(availableRegions.length);
        for (Region region : availableRegions) {
            Integer abandonTimeoutMinutes = region.getAbandonTimeoutMinutes();
            int iIntValue = abandonTimeoutMinutes != null ? abandonTimeoutMinutes.intValue() : 0;
            Integer capacity = region.getCapacity();
            int iIntValue2 = capacity != null ? capacity.intValue() : 0;
            Double distance = region.getDistance();
            double dDoubleValue = distance != null ? distance.doubleValue() : 0.0d;
            GeoPolygonDTO geoPolygonDTO = getGeoPolygonDTO(region);
            GeoPointDTO geoPointDTO = getGeoPointDTO(region);
            List<String> parentRegionIds = getParentRegionIds(region);
            List<RegionBeaconDTO> regionBeaconDTO = getRegionBeaconDTO(region);
            String regionId = region.getRegionId();
            RegionLevelDTO regionLevelDTO = getRegionLevelDTO(region);
            String regionName = region.getRegionName();
            String sourceId = region.getSourceId();
            Map<String, String> thirdPartyIdentifiers = region.getThirdPartyIdentifiers();
            ClientMonitoringPolicyPrecision monitoringPolicyPrecision = region.getMonitoringPolicyPrecision();
            if (monitoringPolicyPrecision == null || (defaultMonitoringPrecision = getMonitoringPolicyPrecision(monitoringPolicyPrecision)) == null) {
                defaultMonitoringPrecision = getDefaultMonitoringPrecision(region.getRegionLevel());
            }
            arrayList.add(new RegionDTO(iIntValue, iIntValue2, dDoubleValue, geoPolygonDTO, geoPointDTO, parentRegionIds, regionBeaconDTO, regionId, regionLevelDTO, regionName, sourceId, thirdPartyIdentifiers, defaultMonitoringPrecision, getCustomMonitoringPolicy(region)));
        }
        return new AvailableRegionsDTO(input.getRegionsTimestamp(), arrayList);
    }
}
