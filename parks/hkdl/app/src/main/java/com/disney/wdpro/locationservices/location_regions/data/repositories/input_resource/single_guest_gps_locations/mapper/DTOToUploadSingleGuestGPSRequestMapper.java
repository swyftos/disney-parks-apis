package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.UserTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.model.UploadSingleGuestGPSLocationsRequestParams;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadSingleGuestGPSLocationsRequest;
import com.disney.wdpro.locationservices.location_regions.services.enums.GPSPointType;
import com.disney.wdpro.locationservices.location_regions.services.enums.GuestIDType;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.enums.UserType;
import com.disney.wdpro.locationservices.location_regions.services.models.GPSCoordinate;
import com.disney.wdpro.locationservices.location_regions.services.models.GPSPayload;
import com.disney.wdpro.locationservices.location_regions.services.models.GPSPoint;
import com.disney.wdpro.locationservices.location_regions.services.models.common.Platform;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001&B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0014\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002¨\u0006'"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/DTOToUploadSingleGuestGPSRequestMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsRequest;", "<init>", "()V", "map", "input", "getGPSPayload", "Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSPayload;", "getGPSPoints", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSPoint;", "gpsPoints", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointDTO;", "getGPSCoordinate", "Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSCoordinate;", "coordinates", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getEventTimestamp", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATE, "Ljava/util/Date;", "getGPSPointType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/GPSPointType;", "type", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointTypeDTO;", "getGuestIdType", "guestIDType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "getSource", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "source", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "getUserType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;", "userType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDTOToUploadSingleGuestGPSRequestMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DTOToUploadSingleGuestGPSRequestMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/DTOToUploadSingleGuestGPSRequestMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1563#2:115\n1634#2,3:116\n*S KotlinDebug\n*F\n+ 1 DTOToUploadSingleGuestGPSRequestMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/DTOToUploadSingleGuestGPSRequestMapper\n*L\n59#1:115\n59#1:116,3\n*E\n"})
public final class DTOToUploadSingleGuestGPSRequestMapper implements Mapper<UploadSingleGuestGPSLocationsRequestParams, UploadSingleGuestGPSLocationsRequest> {
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static final String TIME_ZONE = "UTC";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[GPSPointTypeDTO.values().length];
            try {
                iArr[GPSPointTypeDTO.BEACON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GPSPointTypeDTO.GPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GPSPointTypeDTO.SARG_READER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GPSPointTypeDTO.WIFI.ordinal()] = 4;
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
            int[] iArr3 = new int[SourceDTO.values().length];
            try {
                iArr3[SourceDTO.CAST_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SourceDTO.LRR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[SourceDTO.WDW_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SourceDTO.DLR_PARK_APP.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SourceDTO.HKDL_PARK_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SourceDTO.PLAY_APP.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SourceDTO.ROVER.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[SourceDTO.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[UserTypeDTO.values().length];
            try {
                iArr4[UserTypeDTO.HUB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[UserTypeDTO.PERNR.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    @Inject
    public DTOToUploadSingleGuestGPSRequestMapper() {
    }

    private final String getEventTimestamp(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TIME_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TIME_ZONE));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final GPSCoordinate getGPSCoordinate(Coordinates coordinates) {
        return new GPSCoordinate(coordinates.getLatitude(), coordinates.getLongitude());
    }

    private final GPSPayload getGPSPayload(UploadSingleGuestGPSLocationsRequestParams input) {
        return new GPSPayload(getGPSPoints(input.getGuestLocations().getGpsPoints()), input.getGuestIdentifier().getGuestId(), getGuestIdType(input.getGuestIdentifier().getGuestIDTypeDTO()), getSource(input.getSource()), Platform.ANDROID, input.getGuestLocations().getUser(), getUserType(input.getGuestLocations().getUserType()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GPSPointType getGPSPointType(GPSPointTypeDTO type) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return GPSPointType.BEACON;
        }
        if (i == 2) {
            return GPSPointType.GPS;
        }
        if (i == 3) {
            return GPSPointType.SARG_READER;
        }
        if (i == 4) {
            return GPSPointType.WIFI;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final List<GPSPoint> getGPSPoints(List<GPSPointDTO> gpsPoints) {
        List<GPSPointDTO> list = gpsPoints;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GPSPointDTO gPSPointDTO : list) {
            arrayList.add(new GPSPoint(gPSPointDTO.getAccuracyInMeters(), gPSPointDTO.getAltitudeInMeters(), getGPSCoordinate(gPSPointDTO.getCoordinates()), gPSPointDTO.getCourseInDegreesFromNorth(), getEventTimestamp(gPSPointDTO.getEventTimestamp()), gPSPointDTO.getSpeedInMetersPerSecond(), getGPSPointType(gPSPointDTO.getType()), gPSPointDTO.getVerticalAccuracyInMeters()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getGuestIdType(GuestIDTypeDTO guestIDType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[guestIDType.ordinal()];
        if (i == 1) {
            return GuestIDType.SWID.toString();
        }
        if (i == 2) {
            return GuestIDType.ANONYMOUS_APP_ID.toString();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Source getSource(SourceDTO source) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$2[source.ordinal()]) {
            case 1:
                return Source.CAST_APP;
            case 2:
                return Source.LRR;
            case 3:
                return Source.WDW_PARK_APP;
            case 4:
                return Source.DLR_PARK_APP;
            case 5:
                return Source.HKDL_PARK_APP;
            case 6:
                return Source.PLAY_APP;
            case 7:
                return Source.ROVER;
            case 8:
                return Source.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final UserType getUserType(UserTypeDTO userType) {
        int i = userType == null ? -1 : WhenMappings.$EnumSwitchMapping$3[userType.ordinal()];
        if (i == 1) {
            return UserType.HUB_ID;
        }
        if (i != 2) {
            return null;
        }
        return UserType.PERNR;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    public UploadSingleGuestGPSLocationsRequest map(UploadSingleGuestGPSLocationsRequestParams input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new UploadSingleGuestGPSLocationsRequest(getGPSPayload(input));
    }
}
