package com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/RegionLevelMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "<init>", "()V", "map", "input", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RegionLevelMapper implements Mapper<RegionLevelDTO, RegionLevel> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionLevelDTO.values().length];
            try {
                iArr[RegionLevelDTO.TERRITORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionLevelDTO.AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionLevelDTO.DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RegionLevelDTO.LAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RegionLevelDTO.SUBLAND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RegionLevelDTO.LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RegionLevelDTO.SECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RegionLevelDTO.ZONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    public RegionLevel map(RegionLevelDTO input) {
        switch (input == null ? -1 : WhenMappings.$EnumSwitchMapping$0[input.ordinal()]) {
            case 1:
                return RegionLevel.TERRITORY;
            case 2:
                return RegionLevel.AREA;
            case 3:
                return RegionLevel.DESTINATION;
            case 4:
                return RegionLevel.LAND;
            case 5:
                return RegionLevel.SUBLAND;
            case 6:
                return RegionLevel.LOCATION;
            case 7:
                return RegionLevel.SECTION;
            case 8:
                return RegionLevel.ZONE;
            default:
                return null;
        }
    }
}
