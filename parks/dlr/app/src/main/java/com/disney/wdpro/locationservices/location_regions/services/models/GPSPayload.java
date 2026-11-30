package com.disney.wdpro.locationservices.location_regions.services.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.enums.UserType;
import com.disney.wdpro.locationservices.location_regions.services.models.common.Platform;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003JY\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSPayload;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "gps", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/services/models/GPSPoint;", "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestIdType", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "platform", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/Platform;", "user", "userType", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;Lcom/disney/wdpro/locationservices/location_regions/services/models/common/Platform;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;)V", "getGps", "()Ljava/util/List;", "getGuestId", "()Ljava/lang/String;", "getGuestIdType", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "getPlatform", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/common/Platform;", "getUser", "getUserType", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/UserType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GPSPayload {

    @NotNull
    private final List<GPSPoint> gps;

    @NotNull
    private final String guestId;

    @NotNull
    private final String guestIdType;

    @NotNull
    private final Platform platform;

    @NotNull
    private final Source source;

    @Nullable
    private final String user;

    @Nullable
    private final UserType userType;

    public GPSPayload(@NotNull List<GPSPoint> list, @NotNull String str, @NotNull String str2, @NotNull Source source, @NotNull Platform platform, @Nullable String str3, @Nullable UserType userType) {
        Intrinsics.checkNotNullParameter(list, "gps");
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "guestIdType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.gps = list;
        this.guestId = str;
        this.guestIdType = str2;
        this.source = source;
        this.platform = platform;
        this.user = str3;
        this.userType = userType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GPSPayload copy$default(GPSPayload gPSPayload, List list, String str, String str2, Source source, Platform platform, String str3, UserType userType, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gPSPayload.gps;
        }
        if ((i & 2) != 0) {
            str = gPSPayload.guestId;
        }
        if ((i & 4) != 0) {
            str2 = gPSPayload.guestIdType;
        }
        if ((i & 8) != 0) {
            source = gPSPayload.source;
        }
        if ((i & 16) != 0) {
            platform = gPSPayload.platform;
        }
        if ((i & 32) != 0) {
            str3 = gPSPayload.user;
        }
        if ((i & 64) != 0) {
            userType = gPSPayload.userType;
        }
        String str4 = str3;
        UserType userType2 = userType;
        Platform platform2 = platform;
        String str5 = str2;
        return gPSPayload.copy(list, str, str5, source, platform2, str4, userType2);
    }

    @NotNull
    public final List<GPSPoint> component1() {
        return this.gps;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestIdType() {
        return this.guestIdType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Platform getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UserType getUserType() {
        return this.userType;
    }

    @NotNull
    public final GPSPayload copy(@NotNull List<GPSPoint> gps, @NotNull String guestId, @NotNull String guestIdType, @NotNull Source source, @NotNull Platform platform, @Nullable String user, @Nullable UserType userType) {
        Intrinsics.checkNotNullParameter(gps, "gps");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIdType, "guestIdType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new GPSPayload(gps, guestId, guestIdType, source, platform, user, userType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GPSPayload)) {
            return false;
        }
        GPSPayload gPSPayload = (GPSPayload) other;
        return Intrinsics.areEqual(this.gps, gPSPayload.gps) && Intrinsics.areEqual(this.guestId, gPSPayload.guestId) && Intrinsics.areEqual(this.guestIdType, gPSPayload.guestIdType) && this.source == gPSPayload.source && this.platform == gPSPayload.platform && Intrinsics.areEqual(this.user, gPSPayload.user) && this.userType == gPSPayload.userType;
    }

    @NotNull
    public final List<GPSPoint> getGps() {
        return this.gps;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final String getGuestIdType() {
        return this.guestIdType;
    }

    @NotNull
    public final Platform getPlatform() {
        return this.platform;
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
        int iHashCode = ((((((((this.gps.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.guestIdType.hashCode()) * 31) + this.source.hashCode()) * 31) + this.platform.hashCode()) * 31;
        String str = this.user;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserType userType = this.userType;
        return iHashCode2 + (userType != null ? userType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GPSPayload(gps=" + this.gps + ", guestId=" + this.guestId + ", guestIdType=" + this.guestIdType + ", source=" + this.source + ", platform=" + this.platform + ", user=" + this.user + ", userType=" + this.userType + ")";
    }
}
