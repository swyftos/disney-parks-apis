package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.CoordinatesData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GPSPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GPSPointTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestIDTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsDataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestLocationsData;", "<init>", "()V", "mapToData", "obj", "getCoordinatesData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/CoordinatesData;", "gpsPointDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointDTO;", "getGPSPointTypeData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointTypeData;", "getGuestIDTypeData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestIDTypeData;", "guestIDTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "mapFrom", MethodChannelParams.DATA, "getCoordinatesDTO", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "gpsPointData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointData;", "getGPSPointTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointTypeDTO;", "getGuestIDTypeDTO", "guestIDTypeData", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGPSPointsDataMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GPSPointsDataMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsDataMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1563#2:98\n1634#2,3:99\n1563#2:102\n1634#2,3:103\n*S KotlinDebug\n*F\n+ 1 GPSPointsDataMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsDataMapper\n*L\n17#1:98\n17#1:99,3\n59#1:102\n59#1:103,3\n*E\n"})
public final class GPSPointsDataMapper implements DataMapper<GuestLocationsDTO, GuestLocationsData> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[GPSPointTypeDTO.values().length];
            try {
                iArr[GPSPointTypeDTO.GPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GPSPointTypeDTO.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GPSPointTypeDTO.BEACON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GPSPointTypeDTO.SARG_READER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[GuestIDTypeDTO.values().length];
            try {
                iArr2[GuestIDTypeDTO.SWID.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GuestIDTypeDTO.ANONYMOUS_APP_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[GPSPointTypeData.values().length];
            try {
                iArr3[GPSPointTypeData.GPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[GPSPointTypeData.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[GPSPointTypeData.BEACON.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[GPSPointTypeData.SARG_READER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[GuestIDTypeData.values().length];
            try {
                iArr4[GuestIDTypeData.SWID.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[GuestIDTypeData.ANONYMOUS_APP_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    private final Coordinates getCoordinatesDTO(GPSPointData gpsPointData) {
        CoordinatesData coordinates = gpsPointData.getCoordinates();
        return new Coordinates(coordinates.getLatitude(), coordinates.getLongitude());
    }

    private final CoordinatesData getCoordinatesData(GPSPointDTO gpsPointDTO) {
        Coordinates coordinates = gpsPointDTO.getCoordinates();
        return new CoordinatesData(coordinates.getLatitude(), coordinates.getLongitude());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GPSPointTypeDTO getGPSPointTypeDTO(GPSPointData gpsPointData) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$2[gpsPointData.getType().ordinal()];
        if (i == 1) {
            return GPSPointTypeDTO.GPS;
        }
        if (i == 2) {
            return GPSPointTypeDTO.WIFI;
        }
        if (i == 3) {
            return GPSPointTypeDTO.BEACON;
        }
        if (i == 4) {
            return GPSPointTypeDTO.SARG_READER;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GPSPointTypeData getGPSPointTypeData(GPSPointDTO gpsPointDTO) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[gpsPointDTO.getType().ordinal()];
        if (i == 1) {
            return GPSPointTypeData.GPS;
        }
        if (i == 2) {
            return GPSPointTypeData.WIFI;
        }
        if (i == 3) {
            return GPSPointTypeData.BEACON;
        }
        if (i == 4) {
            return GPSPointTypeData.SARG_READER;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GuestIDTypeDTO getGuestIDTypeDTO(GuestIDTypeData guestIDTypeData) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$3[guestIDTypeData.ordinal()];
        if (i == 1) {
            return GuestIDTypeDTO.SWID;
        }
        if (i == 2) {
            return GuestIDTypeDTO.ANONYMOUS_APP_ID;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GuestIDTypeData getGuestIDTypeData(GuestIDTypeDTO guestIDTypeDTO) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[guestIDTypeDTO.ordinal()];
        if (i == 1) {
            return GuestIDTypeData.SWID;
        }
        if (i == 2) {
            return GuestIDTypeData.ANONYMOUS_APP_ID;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public GuestLocationsDTO mapFrom(GuestLocationsData data) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        List<GPSPointData> gpsPoints = data.getGpsPoints();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(gpsPoints, 10));
        for (GPSPointData gPSPointData : gpsPoints) {
            arrayList.add(new GPSPointDTO(gPSPointData.getUuid(), gPSPointData.getGuestId(), getGuestIDTypeDTO(gPSPointData.getGuestIDType()), gPSPointData.getAccuracyInMeters(), gPSPointData.getAltitudeInMeters(), getCoordinatesDTO(gPSPointData), gPSPointData.getCourseInDegreesFromNorth(), gPSPointData.getEventTimestamp(), gPSPointData.getSpeedInMetersPerSecond(), getGPSPointTypeDTO(gPSPointData), gPSPointData.getVerticalAccuracyInMeters()));
        }
        return new GuestLocationsDTO(arrayList, null, null, 6, null);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public GuestLocationsData mapToData(GuestLocationsDTO obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        List<GPSPointDTO> gpsPoints = obj.getGpsPoints();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(gpsPoints, 10));
        for (GPSPointDTO gPSPointDTO : gpsPoints) {
            arrayList.add(new GPSPointData(gPSPointDTO.getUuid(), gPSPointDTO.getGuestId(), getGuestIDTypeData(gPSPointDTO.getGuestIDType()), gPSPointDTO.getAccuracyInMeters(), gPSPointDTO.getAltitudeInMeters(), getCoordinatesData(gPSPointDTO), gPSPointDTO.getCourseInDegreesFromNorth(), gPSPointDTO.getEventTimestamp(), gPSPointDTO.getSpeedInMetersPerSecond(), getGPSPointTypeData(gPSPointDTO), gPSPointDTO.getVerticalAccuracyInMeters()));
        }
        return new GuestLocationsData(arrayList, null, null, 6, null);
    }
}
