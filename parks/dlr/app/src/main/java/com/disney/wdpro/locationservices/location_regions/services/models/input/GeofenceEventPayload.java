package com.disney.wdpro.locationservices.location_regions.services.models.input;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.GeofenceEventType;
import com.disney.wdpro.locationservices.location_regions.services.enums.GuestIDType;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.enums.UserType;
import com.disney.wdpro.locationservices.location_regions.services.models.common.Platform;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jg\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/input/GeofenceEventPayload;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventTimestamp", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/GeofenceEventType;", "regionId", "guestId", "guestIdType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/GuestIDType;", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "platform", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/Platform;", "user", "userType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/GeofenceEventType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/GuestIDType;Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;Lcom/disney/wdpro/locationservices/location_regions/services/models/common/Platform;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;)V", "getEventTimestamp", "()Ljava/lang/String;", "getEventType", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/GeofenceEventType;", "getRegionId", "getGuestId", "getGuestIdType", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/GuestIDType;", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "getPlatform", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/common/Platform;", "getUser", "getUserType", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeofenceEventPayload {

    @NotNull
    private final String eventTimestamp;

    @NotNull
    private final GeofenceEventType eventType;

    @NotNull
    private final String guestId;

    @NotNull
    private final GuestIDType guestIdType;

    @NotNull
    private final Platform platform;

    @NotNull
    private final String regionId;

    @NotNull
    private final Source source;

    @Nullable
    private final String user;

    @Nullable
    private final UserType userType;

    public GeofenceEventPayload(@NotNull String str, @NotNull GeofenceEventType geofenceEventType, @NotNull String str2, @NotNull String str3, @NotNull GuestIDType guestIDType, @NotNull Source source, @NotNull Platform platform, @Nullable String str4, @Nullable UserType userType) {
        Intrinsics.checkNotNullParameter(str, "eventTimestamp");
        Intrinsics.checkNotNullParameter(geofenceEventType, "eventType");
        Intrinsics.checkNotNullParameter(str2, "regionId");
        Intrinsics.checkNotNullParameter(str3, "guestId");
        Intrinsics.checkNotNullParameter(guestIDType, "guestIdType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.eventTimestamp = str;
        this.eventType = geofenceEventType;
        this.regionId = str2;
        this.guestId = str3;
        this.guestIdType = guestIDType;
        this.source = source;
        this.platform = platform;
        this.user = str4;
        this.userType = userType;
    }

    public static /* synthetic */ GeofenceEventPayload copy$default(GeofenceEventPayload geofenceEventPayload, String str, GeofenceEventType geofenceEventType, String str2, String str3, GuestIDType guestIDType, Source source, Platform platform, String str4, UserType userType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geofenceEventPayload.eventTimestamp;
        }
        if ((i & 2) != 0) {
            geofenceEventType = geofenceEventPayload.eventType;
        }
        if ((i & 4) != 0) {
            str2 = geofenceEventPayload.regionId;
        }
        if ((i & 8) != 0) {
            str3 = geofenceEventPayload.guestId;
        }
        if ((i & 16) != 0) {
            guestIDType = geofenceEventPayload.guestIdType;
        }
        if ((i & 32) != 0) {
            source = geofenceEventPayload.source;
        }
        if ((i & 64) != 0) {
            platform = geofenceEventPayload.platform;
        }
        if ((i & Barcode.ITF) != 0) {
            str4 = geofenceEventPayload.user;
        }
        if ((i & Barcode.QR_CODE) != 0) {
            userType = geofenceEventPayload.userType;
        }
        String str5 = str4;
        UserType userType2 = userType;
        Source source2 = source;
        Platform platform2 = platform;
        GuestIDType guestIDType2 = guestIDType;
        String str6 = str2;
        return geofenceEventPayload.copy(str, geofenceEventType, str6, str3, guestIDType2, source2, platform2, str5, userType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeofenceEventType getEventType() {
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
    public final GuestIDType getGuestIdType() {
        return this.guestIdType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Platform getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final UserType getUserType() {
        return this.userType;
    }

    @NotNull
    public final GeofenceEventPayload copy(@NotNull String eventTimestamp, @NotNull GeofenceEventType eventType, @NotNull String regionId, @NotNull String guestId, @NotNull GuestIDType guestIdType, @NotNull Source source, @NotNull Platform platform, @Nullable String user, @Nullable UserType userType) {
        Intrinsics.checkNotNullParameter(eventTimestamp, "eventTimestamp");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIdType, "guestIdType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new GeofenceEventPayload(eventTimestamp, eventType, regionId, guestId, guestIdType, source, platform, user, userType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceEventPayload)) {
            return false;
        }
        GeofenceEventPayload geofenceEventPayload = (GeofenceEventPayload) other;
        return Intrinsics.areEqual(this.eventTimestamp, geofenceEventPayload.eventTimestamp) && this.eventType == geofenceEventPayload.eventType && Intrinsics.areEqual(this.regionId, geofenceEventPayload.regionId) && Intrinsics.areEqual(this.guestId, geofenceEventPayload.guestId) && this.guestIdType == geofenceEventPayload.guestIdType && this.source == geofenceEventPayload.source && this.platform == geofenceEventPayload.platform && Intrinsics.areEqual(this.user, geofenceEventPayload.user) && this.userType == geofenceEventPayload.userType;
    }

    @NotNull
    public final String getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final GeofenceEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final GuestIDType getGuestIdType() {
        return this.guestIdType;
    }

    @NotNull
    public final Platform getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final Source getSource() {
        return this.source;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    @Nullable
    public final UserType getUserType() {
        return this.userType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.eventTimestamp.hashCode() * 31) + this.eventType.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.guestId.hashCode()) * 31) + this.guestIdType.hashCode()) * 31) + this.source.hashCode()) * 31) + this.platform.hashCode()) * 31;
        String str = this.user;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserType userType = this.userType;
        return iHashCode2 + (userType != null ? userType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeofenceEventPayload(eventTimestamp=" + this.eventTimestamp + ", eventType=" + this.eventType + ", regionId=" + this.regionId + ", guestId=" + this.guestId + ", guestIdType=" + this.guestIdType + ", source=" + this.source + ", platform=" + this.platform + ", user=" + this.user + ", userType=" + this.userType + ")";
    }
}
