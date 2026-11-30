package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GPSPointTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestIDTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.UserTypeData;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003J\t\u00106\u001a\u00020\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u008f\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0012HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationEntity;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "uuid", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", "guestIDType", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestIDTypeData;", "accuracyInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "altitudeInMeters", "encryptedCoordinates", "courseInDegreesFromNorth", "eventTimestamp", "Ljava/util/Date;", "speedInMetersPerSecond", "gpsPointType", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointTypeData;", "verticalAccuracyInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "user", "userType", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestIDTypeData;FFLjava/lang/String;FLjava/util/Date;FLcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointTypeData;ILjava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;)V", "getUuid", "()Ljava/lang/String;", "getGuestId", "getGuestIDType", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestIDTypeData;", "getAccuracyInMeters", "()F", "getAltitudeInMeters", "getEncryptedCoordinates", "getCourseInDegreesFromNorth", "getEventTimestamp", "()Ljava/util/Date;", "getSpeedInMetersPerSecond", "getGpsPointType", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointTypeData;", "getVerticalAccuracyInMeters", "()I", "getUser", "getUserType", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestLocationEntity {
    private final float accuracyInMeters;
    private final float altitudeInMeters;
    private final float courseInDegreesFromNorth;

    @NotNull
    private final String encryptedCoordinates;

    @NotNull
    private final Date eventTimestamp;

    @NotNull
    private final GPSPointTypeData gpsPointType;

    @NotNull
    private final GuestIDTypeData guestIDType;

    @NotNull
    private final String guestId;
    private final float speedInMetersPerSecond;

    @Nullable
    private final String user;

    @Nullable
    private final UserTypeData userType;

    @NotNull
    private final String uuid;
    private final int verticalAccuracyInMeters;

    public GuestLocationEntity(@NotNull String str, @NotNull String str2, @NotNull GuestIDTypeData guestIDTypeData, float f, float f2, @NotNull String str3, float f3, @NotNull Date date, float f4, @NotNull GPSPointTypeData gPSPointTypeData, int i, @Nullable String str4, @Nullable UserTypeData userTypeData) {
        Intrinsics.checkNotNullParameter(str, "uuid");
        Intrinsics.checkNotNullParameter(str2, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeData, "guestIDType");
        Intrinsics.checkNotNullParameter(str3, "encryptedCoordinates");
        Intrinsics.checkNotNullParameter(date, "eventTimestamp");
        Intrinsics.checkNotNullParameter(gPSPointTypeData, "gpsPointType");
        this.uuid = str;
        this.guestId = str2;
        this.guestIDType = guestIDTypeData;
        this.accuracyInMeters = f;
        this.altitudeInMeters = f2;
        this.encryptedCoordinates = str3;
        this.courseInDegreesFromNorth = f3;
        this.eventTimestamp = date;
        this.speedInMetersPerSecond = f4;
        this.gpsPointType = gPSPointTypeData;
        this.verticalAccuracyInMeters = i;
        this.user = str4;
        this.userType = userTypeData;
    }

    public static /* synthetic */ GuestLocationEntity copy$default(GuestLocationEntity guestLocationEntity, String str, String str2, GuestIDTypeData guestIDTypeData, float f, float f2, String str3, float f3, Date date, float f4, GPSPointTypeData gPSPointTypeData, int i, String str4, UserTypeData userTypeData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = guestLocationEntity.uuid;
        }
        return guestLocationEntity.copy(str, (i2 & 2) != 0 ? guestLocationEntity.guestId : str2, (i2 & 4) != 0 ? guestLocationEntity.guestIDType : guestIDTypeData, (i2 & 8) != 0 ? guestLocationEntity.accuracyInMeters : f, (i2 & 16) != 0 ? guestLocationEntity.altitudeInMeters : f2, (i2 & 32) != 0 ? guestLocationEntity.encryptedCoordinates : str3, (i2 & 64) != 0 ? guestLocationEntity.courseInDegreesFromNorth : f3, (i2 & Barcode.ITF) != 0 ? guestLocationEntity.eventTimestamp : date, (i2 & Barcode.QR_CODE) != 0 ? guestLocationEntity.speedInMetersPerSecond : f4, (i2 & Barcode.UPC_A) != 0 ? guestLocationEntity.gpsPointType : gPSPointTypeData, (i2 & Barcode.UPC_E) != 0 ? guestLocationEntity.verticalAccuracyInMeters : i, (i2 & Barcode.PDF417) != 0 ? guestLocationEntity.user : str4, (i2 & Barcode.AZTEC) != 0 ? guestLocationEntity.userType : userTypeData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GPSPointTypeData getGpsPointType() {
        return this.gpsPointType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVerticalAccuracyInMeters() {
        return this.verticalAccuracyInMeters;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final UserTypeData getUserType() {
        return this.userType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GuestIDTypeData getGuestIDType() {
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
    public final String getEncryptedCoordinates() {
        return this.encryptedCoordinates;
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
    public final GuestLocationEntity copy(@NotNull String uuid, @NotNull String guestId, @NotNull GuestIDTypeData guestIDType, float accuracyInMeters, float altitudeInMeters, @NotNull String encryptedCoordinates, float courseInDegreesFromNorth, @NotNull Date eventTimestamp, float speedInMetersPerSecond, @NotNull GPSPointTypeData gpsPointType, int verticalAccuracyInMeters, @Nullable String user, @Nullable UserTypeData userType) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIDType, "guestIDType");
        Intrinsics.checkNotNullParameter(encryptedCoordinates, "encryptedCoordinates");
        Intrinsics.checkNotNullParameter(eventTimestamp, "eventTimestamp");
        Intrinsics.checkNotNullParameter(gpsPointType, "gpsPointType");
        return new GuestLocationEntity(uuid, guestId, guestIDType, accuracyInMeters, altitudeInMeters, encryptedCoordinates, courseInDegreesFromNorth, eventTimestamp, speedInMetersPerSecond, gpsPointType, verticalAccuracyInMeters, user, userType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestLocationEntity)) {
            return false;
        }
        GuestLocationEntity guestLocationEntity = (GuestLocationEntity) other;
        return Intrinsics.areEqual(this.uuid, guestLocationEntity.uuid) && Intrinsics.areEqual(this.guestId, guestLocationEntity.guestId) && this.guestIDType == guestLocationEntity.guestIDType && Float.compare(this.accuracyInMeters, guestLocationEntity.accuracyInMeters) == 0 && Float.compare(this.altitudeInMeters, guestLocationEntity.altitudeInMeters) == 0 && Intrinsics.areEqual(this.encryptedCoordinates, guestLocationEntity.encryptedCoordinates) && Float.compare(this.courseInDegreesFromNorth, guestLocationEntity.courseInDegreesFromNorth) == 0 && Intrinsics.areEqual(this.eventTimestamp, guestLocationEntity.eventTimestamp) && Float.compare(this.speedInMetersPerSecond, guestLocationEntity.speedInMetersPerSecond) == 0 && this.gpsPointType == guestLocationEntity.gpsPointType && this.verticalAccuracyInMeters == guestLocationEntity.verticalAccuracyInMeters && Intrinsics.areEqual(this.user, guestLocationEntity.user) && this.userType == guestLocationEntity.userType;
    }

    public final float getAccuracyInMeters() {
        return this.accuracyInMeters;
    }

    public final float getAltitudeInMeters() {
        return this.altitudeInMeters;
    }

    public final float getCourseInDegreesFromNorth() {
        return this.courseInDegreesFromNorth;
    }

    @NotNull
    public final String getEncryptedCoordinates() {
        return this.encryptedCoordinates;
    }

    @NotNull
    public final Date getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final GPSPointTypeData getGpsPointType() {
        return this.gpsPointType;
    }

    @NotNull
    public final GuestIDTypeData getGuestIDType() {
        return this.guestIDType;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    public final float getSpeedInMetersPerSecond() {
        return this.speedInMetersPerSecond;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    @Nullable
    public final UserTypeData getUserType() {
        return this.userType;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public final int getVerticalAccuracyInMeters() {
        return this.verticalAccuracyInMeters;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.uuid.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.guestIDType.hashCode()) * 31) + Float.hashCode(this.accuracyInMeters)) * 31) + Float.hashCode(this.altitudeInMeters)) * 31) + this.encryptedCoordinates.hashCode()) * 31) + Float.hashCode(this.courseInDegreesFromNorth)) * 31) + this.eventTimestamp.hashCode()) * 31) + Float.hashCode(this.speedInMetersPerSecond)) * 31) + this.gpsPointType.hashCode()) * 31) + Integer.hashCode(this.verticalAccuracyInMeters)) * 31;
        String str = this.user;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserTypeData userTypeData = this.userType;
        return iHashCode2 + (userTypeData != null ? userTypeData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestLocationEntity(uuid=" + this.uuid + ", guestId=" + this.guestId + ", guestIDType=" + this.guestIDType + ", accuracyInMeters=" + this.accuracyInMeters + ", altitudeInMeters=" + this.altitudeInMeters + ", encryptedCoordinates=" + this.encryptedCoordinates + ", courseInDegreesFromNorth=" + this.courseInDegreesFromNorth + ", eventTimestamp=" + this.eventTimestamp + ", speedInMetersPerSecond=" + this.speedInMetersPerSecond + ", gpsPointType=" + this.gpsPointType + ", verticalAccuracyInMeters=" + this.verticalAccuracyInMeters + ", user=" + this.user + ", userType=" + this.userType + ")";
    }
}
