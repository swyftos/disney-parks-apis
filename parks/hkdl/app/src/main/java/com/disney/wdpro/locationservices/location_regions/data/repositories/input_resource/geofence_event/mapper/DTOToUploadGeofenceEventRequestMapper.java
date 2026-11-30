package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeofenceEventTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.UserTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.model.UploadGeofenceEventRequestParams;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadGeofenceEventRequest;
import com.disney.wdpro.locationservices.location_regions.services.enums.GeofenceEventType;
import com.disney.wdpro.locationservices.location_regions.services.enums.GuestIDType;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.enums.UserType;
import com.disney.wdpro.locationservices.location_regions.services.models.common.Platform;
import com.disney.wdpro.locationservices.location_regions.services.models.input.GeofenceEventPayload;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002¨\u0006 "}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/mapper/DTOToUploadGeofenceEventRequestMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/model/UploadGeofenceEventRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventRequest;", "<init>", "()V", "map", "input", "getGeofenceEventPayload", "Lcom/disney/wdpro/locationservices/location_regions/services/models/input/GeofenceEventPayload;", "requestParams", "getGeofenceEventType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/GeofenceEventType;", "geofenceEventTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "getEventTimestamp", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATE, "Ljava/util/Date;", "getGuestIdType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/GuestIDType;", "guestIDType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "getSource", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "source", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "getUserType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;", "userType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DTOToUploadGeofenceEventRequestMapper implements Mapper<UploadGeofenceEventRequestParams, UploadGeofenceEventRequest> {
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static final String TIME_ZONE = "UTC";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[GeofenceEventTypeDTO.values().length];
            try {
                iArr[GeofenceEventTypeDTO.ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GeofenceEventTypeDTO.EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[GuestIDTypeDTO.values().length];
            try {
                iArr2[GuestIDTypeDTO.SWID.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[GuestIDTypeDTO.ANONYMOUS_APP_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SourceDTO.values().length];
            try {
                iArr3[SourceDTO.CAST_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[SourceDTO.LRR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[SourceDTO.WDW_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SourceDTO.DLR_PARK_APP.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[SourceDTO.HKDL_PARK_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SourceDTO.PLAY_APP.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SourceDTO.ROVER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SourceDTO.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[UserTypeDTO.values().length];
            try {
                iArr4[UserTypeDTO.HUB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[UserTypeDTO.PERNR.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    @Inject
    public DTOToUploadGeofenceEventRequestMapper() {
    }

    private final String getEventTimestamp(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TIME_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TIME_ZONE));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final GeofenceEventPayload getGeofenceEventPayload(UploadGeofenceEventRequestParams requestParams) {
        return new GeofenceEventPayload(getEventTimestamp(requestParams.getEventTimestamp()), getGeofenceEventType(requestParams.getEventType()), requestParams.getRegionId(), requestParams.getGuestId(), getGuestIdType(requestParams.getGuestIdType()), getSource(requestParams.getSource()), Platform.ANDROID, requestParams.getUser(), getUserType(requestParams.getUserType()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GeofenceEventType getGeofenceEventType(GeofenceEventTypeDTO geofenceEventTypeDTO) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[geofenceEventTypeDTO.ordinal()];
        if (i == 1) {
            return GeofenceEventType.ENTER;
        }
        if (i == 2) {
            return GeofenceEventType.EXIT;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GuestIDType getGuestIdType(GuestIDTypeDTO guestIDType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[guestIDType.ordinal()];
        if (i == 1) {
            return GuestIDType.SWID;
        }
        if (i == 2) {
            return GuestIDType.ANONYMOUS_APP_ID;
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
    public UploadGeofenceEventRequest map(UploadGeofenceEventRequestParams input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new UploadGeofenceEventRequest(getGeofenceEventPayload(input));
    }
}
