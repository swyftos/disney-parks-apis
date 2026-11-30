package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeofenceEventTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.PlatformDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.UserTypeDTO;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jg\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00064"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/model/UploadGeofenceEventRequestParams;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventTimestamp", "Ljava/util/Date;", "eventType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "regionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", "guestIdType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "source", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "platform", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/PlatformDTO;", "user", "userType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;", "<init>", "(Ljava/util/Date;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/PlatformDTO;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;)V", "getEventTimestamp", "()Ljava/util/Date;", "getEventType", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "getRegionId", "()Ljava/lang/String;", "getGuestId", "getGuestIdType", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "getPlatform", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/PlatformDTO;", "getUser", "getUserType", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UploadGeofenceEventRequestParams {

    @NotNull
    private final Date eventTimestamp;

    @NotNull
    private final GeofenceEventTypeDTO eventType;

    @NotNull
    private final String guestId;

    @NotNull
    private final GuestIDTypeDTO guestIdType;

    @NotNull
    private final PlatformDTO platform;

    @NotNull
    private final String regionId;

    @NotNull
    private final SourceDTO source;

    @Nullable
    private final String user;

    @Nullable
    private final UserTypeDTO userType;

    public UploadGeofenceEventRequestParams(@NotNull Date date, @NotNull GeofenceEventTypeDTO geofenceEventTypeDTO, @NotNull String str, @NotNull String str2, @NotNull GuestIDTypeDTO guestIDTypeDTO, @NotNull SourceDTO sourceDTO, @NotNull PlatformDTO platformDTO, @Nullable String str3, @Nullable UserTypeDTO userTypeDTO) {
        Intrinsics.checkNotNullParameter(date, "eventTimestamp");
        Intrinsics.checkNotNullParameter(geofenceEventTypeDTO, "eventType");
        Intrinsics.checkNotNullParameter(str, "regionId");
        Intrinsics.checkNotNullParameter(str2, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIdType");
        Intrinsics.checkNotNullParameter(sourceDTO, "source");
        Intrinsics.checkNotNullParameter(platformDTO, "platform");
        this.eventTimestamp = date;
        this.eventType = geofenceEventTypeDTO;
        this.regionId = str;
        this.guestId = str2;
        this.guestIdType = guestIDTypeDTO;
        this.source = sourceDTO;
        this.platform = platformDTO;
        this.user = str3;
        this.userType = userTypeDTO;
    }

    public static /* synthetic */ UploadGeofenceEventRequestParams copy$default(UploadGeofenceEventRequestParams uploadGeofenceEventRequestParams, Date date, GeofenceEventTypeDTO geofenceEventTypeDTO, String str, String str2, GuestIDTypeDTO guestIDTypeDTO, SourceDTO sourceDTO, PlatformDTO platformDTO, String str3, UserTypeDTO userTypeDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            date = uploadGeofenceEventRequestParams.eventTimestamp;
        }
        if ((i & 2) != 0) {
            geofenceEventTypeDTO = uploadGeofenceEventRequestParams.eventType;
        }
        if ((i & 4) != 0) {
            str = uploadGeofenceEventRequestParams.regionId;
        }
        if ((i & 8) != 0) {
            str2 = uploadGeofenceEventRequestParams.guestId;
        }
        if ((i & 16) != 0) {
            guestIDTypeDTO = uploadGeofenceEventRequestParams.guestIdType;
        }
        if ((i & 32) != 0) {
            sourceDTO = uploadGeofenceEventRequestParams.source;
        }
        if ((i & 64) != 0) {
            platformDTO = uploadGeofenceEventRequestParams.platform;
        }
        if ((i & Barcode.ITF) != 0) {
            str3 = uploadGeofenceEventRequestParams.user;
        }
        if ((i & Barcode.QR_CODE) != 0) {
            userTypeDTO = uploadGeofenceEventRequestParams.userType;
        }
        String str4 = str3;
        UserTypeDTO userTypeDTO2 = userTypeDTO;
        SourceDTO sourceDTO2 = sourceDTO;
        PlatformDTO platformDTO2 = platformDTO;
        GuestIDTypeDTO guestIDTypeDTO2 = guestIDTypeDTO;
        String str5 = str;
        return uploadGeofenceEventRequestParams.copy(date, geofenceEventTypeDTO, str5, str2, guestIDTypeDTO2, sourceDTO2, platformDTO2, str4, userTypeDTO2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeofenceEventTypeDTO getEventType() {
        return this.eventType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GuestIDTypeDTO getGuestIdType() {
        return this.guestIdType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SourceDTO getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlatformDTO getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final UserTypeDTO getUserType() {
        return this.userType;
    }

    @NotNull
    public final UploadGeofenceEventRequestParams copy(@NotNull Date eventTimestamp, @NotNull GeofenceEventTypeDTO eventType, @NotNull String regionId, @NotNull String guestId, @NotNull GuestIDTypeDTO guestIdType, @NotNull SourceDTO source, @NotNull PlatformDTO platform, @Nullable String user, @Nullable UserTypeDTO userType) {
        Intrinsics.checkNotNullParameter(eventTimestamp, "eventTimestamp");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIdType, "guestIdType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new UploadGeofenceEventRequestParams(eventTimestamp, eventType, regionId, guestId, guestIdType, source, platform, user, userType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadGeofenceEventRequestParams)) {
            return false;
        }
        UploadGeofenceEventRequestParams uploadGeofenceEventRequestParams = (UploadGeofenceEventRequestParams) other;
        return Intrinsics.areEqual(this.eventTimestamp, uploadGeofenceEventRequestParams.eventTimestamp) && this.eventType == uploadGeofenceEventRequestParams.eventType && Intrinsics.areEqual(this.regionId, uploadGeofenceEventRequestParams.regionId) && Intrinsics.areEqual(this.guestId, uploadGeofenceEventRequestParams.guestId) && this.guestIdType == uploadGeofenceEventRequestParams.guestIdType && this.source == uploadGeofenceEventRequestParams.source && this.platform == uploadGeofenceEventRequestParams.platform && Intrinsics.areEqual(this.user, uploadGeofenceEventRequestParams.user) && this.userType == uploadGeofenceEventRequestParams.userType;
    }

    @NotNull
    public final Date getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final GeofenceEventTypeDTO getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final GuestIDTypeDTO getGuestIdType() {
        return this.guestIdType;
    }

    @NotNull
    public final PlatformDTO getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final SourceDTO getSource() {
        return this.source;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    @Nullable
    public final UserTypeDTO getUserType() {
        return this.userType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.eventTimestamp.hashCode() * 31) + this.eventType.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.guestId.hashCode()) * 31) + this.guestIdType.hashCode()) * 31) + this.source.hashCode()) * 31) + this.platform.hashCode()) * 31;
        String str = this.user;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserTypeDTO userTypeDTO = this.userType;
        return iHashCode2 + (userTypeDTO != null ? userTypeDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UploadGeofenceEventRequestParams(eventTimestamp=" + this.eventTimestamp + ", eventType=" + this.eventType + ", regionId=" + this.regionId + ", guestId=" + this.guestId + ", guestIdType=" + this.guestIdType + ", source=" + this.source + ", platform=" + this.platform + ", user=" + this.user + ", userType=" + this.userType + ")";
    }

    public /* synthetic */ UploadGeofenceEventRequestParams(Date date, GeofenceEventTypeDTO geofenceEventTypeDTO, String str, String str2, GuestIDTypeDTO guestIDTypeDTO, SourceDTO sourceDTO, PlatformDTO platformDTO, String str3, UserTypeDTO userTypeDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(date, geofenceEventTypeDTO, str, str2, guestIDTypeDTO, sourceDTO, platformDTO, (i & Barcode.ITF) != 0 ? null : str3, (i & Barcode.QR_CODE) != 0 ? null : userTypeDTO);
    }
}
