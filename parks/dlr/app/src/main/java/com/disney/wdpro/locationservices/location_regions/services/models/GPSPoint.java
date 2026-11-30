package com.disney.wdpro.locationservices.location_regions.services.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.GPSPointType;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u000eHÖ\u0001J\t\u0010+\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSPoint;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "accuracyInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "altitudeInMeters", "coordinates", "Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSCoordinate;", "courseInDegreesFromNorth", "eventTimestamp", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "speedInMetersPerSecond", "type", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/GPSPointType;", "verticalAccuracyInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(FFLcom/disney/wdpro/locationservices/location_regions/services/models/GPSCoordinate;FLjava/lang/String;FLcom/disney/wdpro/locationservices/location_regions/services/enums/GPSPointType;I)V", "getAccuracyInMeters", "()F", "getAltitudeInMeters", "getCoordinates", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSCoordinate;", "getCourseInDegreesFromNorth", "getEventTimestamp", "()Ljava/lang/String;", "getSpeedInMetersPerSecond", "getType", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/GPSPointType;", "getVerticalAccuracyInMeters", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GPSPoint {
    private final float accuracyInMeters;
    private final float altitudeInMeters;

    @NotNull
    private final GPSCoordinate coordinates;
    private final float courseInDegreesFromNorth;

    @NotNull
    private final String eventTimestamp;
    private final float speedInMetersPerSecond;

    @NotNull
    private final GPSPointType type;
    private final int verticalAccuracyInMeters;

    public GPSPoint(float f, float f2, @NotNull GPSCoordinate gPSCoordinate, float f3, @NotNull String str, float f4, @NotNull GPSPointType gPSPointType, int i) {
        Intrinsics.checkNotNullParameter(gPSCoordinate, "coordinates");
        Intrinsics.checkNotNullParameter(str, "eventTimestamp");
        Intrinsics.checkNotNullParameter(gPSPointType, "type");
        this.accuracyInMeters = f;
        this.altitudeInMeters = f2;
        this.coordinates = gPSCoordinate;
        this.courseInDegreesFromNorth = f3;
        this.eventTimestamp = str;
        this.speedInMetersPerSecond = f4;
        this.type = gPSPointType;
        this.verticalAccuracyInMeters = i;
    }

    public static /* synthetic */ GPSPoint copy$default(GPSPoint gPSPoint, float f, float f2, GPSCoordinate gPSCoordinate, float f3, String str, float f4, GPSPointType gPSPointType, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = gPSPoint.accuracyInMeters;
        }
        if ((i2 & 2) != 0) {
            f2 = gPSPoint.altitudeInMeters;
        }
        if ((i2 & 4) != 0) {
            gPSCoordinate = gPSPoint.coordinates;
        }
        if ((i2 & 8) != 0) {
            f3 = gPSPoint.courseInDegreesFromNorth;
        }
        if ((i2 & 16) != 0) {
            str = gPSPoint.eventTimestamp;
        }
        if ((i2 & 32) != 0) {
            f4 = gPSPoint.speedInMetersPerSecond;
        }
        if ((i2 & 64) != 0) {
            gPSPointType = gPSPoint.type;
        }
        if ((i2 & Barcode.ITF) != 0) {
            i = gPSPoint.verticalAccuracyInMeters;
        }
        GPSPointType gPSPointType2 = gPSPointType;
        int i3 = i;
        String str2 = str;
        float f5 = f4;
        return gPSPoint.copy(f, f2, gPSCoordinate, f3, str2, f5, gPSPointType2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAccuracyInMeters() {
        return this.accuracyInMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getAltitudeInMeters() {
        return this.altitudeInMeters;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GPSCoordinate getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getCourseInDegreesFromNorth() {
        return this.courseInDegreesFromNorth;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEventTimestamp() {
        return this.eventTimestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getSpeedInMetersPerSecond() {
        return this.speedInMetersPerSecond;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GPSPointType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getVerticalAccuracyInMeters() {
        return this.verticalAccuracyInMeters;
    }

    @NotNull
    public final GPSPoint copy(float accuracyInMeters, float altitudeInMeters, @NotNull GPSCoordinate coordinates, float courseInDegreesFromNorth, @NotNull String eventTimestamp, float speedInMetersPerSecond, @NotNull GPSPointType type, int verticalAccuracyInMeters) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(eventTimestamp, "eventTimestamp");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GPSPoint(accuracyInMeters, altitudeInMeters, coordinates, courseInDegreesFromNorth, eventTimestamp, speedInMetersPerSecond, type, verticalAccuracyInMeters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GPSPoint)) {
            return false;
        }
        GPSPoint gPSPoint = (GPSPoint) other;
        return Float.compare(this.accuracyInMeters, gPSPoint.accuracyInMeters) == 0 && Float.compare(this.altitudeInMeters, gPSPoint.altitudeInMeters) == 0 && Intrinsics.areEqual(this.coordinates, gPSPoint.coordinates) && Float.compare(this.courseInDegreesFromNorth, gPSPoint.courseInDegreesFromNorth) == 0 && Intrinsics.areEqual(this.eventTimestamp, gPSPoint.eventTimestamp) && Float.compare(this.speedInMetersPerSecond, gPSPoint.speedInMetersPerSecond) == 0 && this.type == gPSPoint.type && this.verticalAccuracyInMeters == gPSPoint.verticalAccuracyInMeters;
    }

    public final float getAccuracyInMeters() {
        return this.accuracyInMeters;
    }

    public final float getAltitudeInMeters() {
        return this.altitudeInMeters;
    }

    @NotNull
    public final GPSCoordinate getCoordinates() {
        return this.coordinates;
    }

    public final float getCourseInDegreesFromNorth() {
        return this.courseInDegreesFromNorth;
    }

    @NotNull
    public final String getEventTimestamp() {
        return this.eventTimestamp;
    }

    public final float getSpeedInMetersPerSecond() {
        return this.speedInMetersPerSecond;
    }

    @NotNull
    public final GPSPointType getType() {
        return this.type;
    }

    public final int getVerticalAccuracyInMeters() {
        return this.verticalAccuracyInMeters;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.accuracyInMeters) * 31) + Float.hashCode(this.altitudeInMeters)) * 31) + this.coordinates.hashCode()) * 31) + Float.hashCode(this.courseInDegreesFromNorth)) * 31) + this.eventTimestamp.hashCode()) * 31) + Float.hashCode(this.speedInMetersPerSecond)) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.verticalAccuracyInMeters);
    }

    @NotNull
    public String toString() {
        return "GPSPoint(accuracyInMeters=" + this.accuracyInMeters + ", altitudeInMeters=" + this.altitudeInMeters + ", coordinates=" + this.coordinates + ", courseInDegreesFromNorth=" + this.courseInDegreesFromNorth + ", eventTimestamp=" + this.eventTimestamp + ", speedInMetersPerSecond=" + this.speedInMetersPerSecond + ", type=" + this.type + ", verticalAccuracyInMeters=" + this.verticalAccuracyInMeters + ")";
    }
}
