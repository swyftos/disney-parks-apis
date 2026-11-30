package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\t\u00102\u001a\u00020\u0013HÆ\u0003Jw\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0013HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "uuid", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", "guestIDType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "accuracyInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "altitudeInMeters", "coordinates", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "courseInDegreesFromNorth", "eventTimestamp", "Ljava/util/Date;", "speedInMetersPerSecond", "type", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointTypeDTO;", "verticalAccuracyInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;FFLcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;FLjava/util/Date;FLcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointTypeDTO;I)V", "getUuid", "()Ljava/lang/String;", "getGuestId", "getGuestIDType", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "getAccuracyInMeters", "()F", "getAltitudeInMeters", "getCoordinates", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getCourseInDegreesFromNorth", "getEventTimestamp", "()Ljava/util/Date;", "getSpeedInMetersPerSecond", "getType", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointTypeDTO;", "getVerticalAccuracyInMeters", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GPSPointDTO {
    private final float accuracyInMeters;
    private final float altitudeInMeters;

    @NotNull
    private final Coordinates coordinates;
    private final float courseInDegreesFromNorth;

    @NotNull
    private final Date eventTimestamp;

    @NotNull
    private final GuestIDTypeDTO guestIDType;

    @NotNull
    private final String guestId;
    private final float speedInMetersPerSecond;

    @NotNull
    private final GPSPointTypeDTO type;

    @NotNull
    private final String uuid;
    private final int verticalAccuracyInMeters;

    public GPSPointDTO(@NotNull String str, @NotNull String str2, @NotNull GuestIDTypeDTO guestIDTypeDTO, float f, float f2, @NotNull Coordinates coordinates, float f3, @NotNull Date date, float f4, @NotNull GPSPointTypeDTO gPSPointTypeDTO, int i) {
        Intrinsics.checkNotNullParameter(str, "uuid");
        Intrinsics.checkNotNullParameter(str2, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIDType");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(date, "eventTimestamp");
        Intrinsics.checkNotNullParameter(gPSPointTypeDTO, "type");
        this.uuid = str;
        this.guestId = str2;
        this.guestIDType = guestIDTypeDTO;
        this.accuracyInMeters = f;
        this.altitudeInMeters = f2;
        this.coordinates = coordinates;
        this.courseInDegreesFromNorth = f3;
        this.eventTimestamp = date;
        this.speedInMetersPerSecond = f4;
        this.type = gPSPointTypeDTO;
        this.verticalAccuracyInMeters = i;
    }

    public static /* synthetic */ GPSPointDTO copy$default(GPSPointDTO gPSPointDTO, String str, String str2, GuestIDTypeDTO guestIDTypeDTO, float f, float f2, Coordinates coordinates, float f3, Date date, float f4, GPSPointTypeDTO gPSPointTypeDTO, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gPSPointDTO.uuid;
        }
        if ((i2 & 2) != 0) {
            str2 = gPSPointDTO.guestId;
        }
        if ((i2 & 4) != 0) {
            guestIDTypeDTO = gPSPointDTO.guestIDType;
        }
        if ((i2 & 8) != 0) {
            f = gPSPointDTO.accuracyInMeters;
        }
        if ((i2 & 16) != 0) {
            f2 = gPSPointDTO.altitudeInMeters;
        }
        if ((i2 & 32) != 0) {
            coordinates = gPSPointDTO.coordinates;
        }
        if ((i2 & 64) != 0) {
            f3 = gPSPointDTO.courseInDegreesFromNorth;
        }
        if ((i2 & Barcode.ITF) != 0) {
            date = gPSPointDTO.eventTimestamp;
        }
        if ((i2 & Barcode.QR_CODE) != 0) {
            f4 = gPSPointDTO.speedInMetersPerSecond;
        }
        if ((i2 & Barcode.UPC_A) != 0) {
            gPSPointTypeDTO = gPSPointDTO.type;
        }
        if ((i2 & Barcode.UPC_E) != 0) {
            i = gPSPointDTO.verticalAccuracyInMeters;
        }
        GPSPointTypeDTO gPSPointTypeDTO2 = gPSPointTypeDTO;
        int i3 = i;
        Date date2 = date;
        float f5 = f4;
        Coordinates coordinates2 = coordinates;
        float f6 = f3;
        float f7 = f2;
        GuestIDTypeDTO guestIDTypeDTO2 = guestIDTypeDTO;
        return gPSPointDTO.copy(str, str2, guestIDTypeDTO2, f, f7, coordinates2, f6, date2, f5, gPSPointTypeDTO2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GPSPointTypeDTO getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVerticalAccuracyInMeters() {
        return this.verticalAccuracyInMeters;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GuestIDTypeDTO getGuestIDType() {
        return this.guestIDType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getAccuracyInMeters() {
        return this.accuracyInMeters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getAltitudeInMeters() {
        return this.altitudeInMeters;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getCourseInDegreesFromNorth() {
        return this.courseInDegreesFromNorth;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Date getEventTimestamp() {
        return this.eventTimestamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getSpeedInMetersPerSecond() {
        return this.speedInMetersPerSecond;
    }

    @NotNull
    public final GPSPointDTO copy(@NotNull String uuid, @NotNull String guestId, @NotNull GuestIDTypeDTO guestIDType, float accuracyInMeters, float altitudeInMeters, @NotNull Coordinates coordinates, float courseInDegreesFromNorth, @NotNull Date eventTimestamp, float speedInMetersPerSecond, @NotNull GPSPointTypeDTO type, int verticalAccuracyInMeters) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIDType, "guestIDType");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(eventTimestamp, "eventTimestamp");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GPSPointDTO(uuid, guestId, guestIDType, accuracyInMeters, altitudeInMeters, coordinates, courseInDegreesFromNorth, eventTimestamp, speedInMetersPerSecond, type, verticalAccuracyInMeters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GPSPointDTO)) {
            return false;
        }
        GPSPointDTO gPSPointDTO = (GPSPointDTO) other;
        return Intrinsics.areEqual(this.uuid, gPSPointDTO.uuid) && Intrinsics.areEqual(this.guestId, gPSPointDTO.guestId) && this.guestIDType == gPSPointDTO.guestIDType && Float.compare(this.accuracyInMeters, gPSPointDTO.accuracyInMeters) == 0 && Float.compare(this.altitudeInMeters, gPSPointDTO.altitudeInMeters) == 0 && Intrinsics.areEqual(this.coordinates, gPSPointDTO.coordinates) && Float.compare(this.courseInDegreesFromNorth, gPSPointDTO.courseInDegreesFromNorth) == 0 && Intrinsics.areEqual(this.eventTimestamp, gPSPointDTO.eventTimestamp) && Float.compare(this.speedInMetersPerSecond, gPSPointDTO.speedInMetersPerSecond) == 0 && this.type == gPSPointDTO.type && this.verticalAccuracyInMeters == gPSPointDTO.verticalAccuracyInMeters;
    }

    public final float getAccuracyInMeters() {
        return this.accuracyInMeters;
    }

    public final float getAltitudeInMeters() {
        return this.altitudeInMeters;
    }

    @NotNull
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    public final float getCourseInDegreesFromNorth() {
        return this.courseInDegreesFromNorth;
    }

    @NotNull
    public final Date getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final GuestIDTypeDTO getGuestIDType() {
        return this.guestIDType;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    public final float getSpeedInMetersPerSecond() {
        return this.speedInMetersPerSecond;
    }

    @NotNull
    public final GPSPointTypeDTO getType() {
        return this.type;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public final int getVerticalAccuracyInMeters() {
        return this.verticalAccuracyInMeters;
    }

    public int hashCode() {
        return (((((((((((((((((((this.uuid.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.guestIDType.hashCode()) * 31) + Float.hashCode(this.accuracyInMeters)) * 31) + Float.hashCode(this.altitudeInMeters)) * 31) + this.coordinates.hashCode()) * 31) + Float.hashCode(this.courseInDegreesFromNorth)) * 31) + this.eventTimestamp.hashCode()) * 31) + Float.hashCode(this.speedInMetersPerSecond)) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.verticalAccuracyInMeters);
    }

    @NotNull
    public String toString() {
        return "GPSPointDTO(uuid=" + this.uuid + ", guestId=" + this.guestId + ", guestIDType=" + this.guestIDType + ", accuracyInMeters=" + this.accuracyInMeters + ", altitudeInMeters=" + this.altitudeInMeters + ", coordinates=" + this.coordinates + ", courseInDegreesFromNorth=" + this.courseInDegreesFromNorth + ", eventTimestamp=" + this.eventTimestamp + ", speedInMetersPerSecond=" + this.speedInMetersPerSecond + ", type=" + this.type + ", verticalAccuracyInMeters=" + this.verticalAccuracyInMeters + ")";
    }
}
