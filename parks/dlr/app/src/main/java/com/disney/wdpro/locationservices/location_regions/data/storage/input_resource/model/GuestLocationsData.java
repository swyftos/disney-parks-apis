package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestLocationsData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "gpsPoints", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointData;", "user", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "userType", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;)V", "getGpsPoints", "()Ljava/util/List;", "getUser", "()Ljava/lang/String;", "getUserType", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestLocationsData {

    @NotNull
    private final List<GPSPointData> gpsPoints;

    @Nullable
    private final String user;

    @Nullable
    private final UserTypeData userType;

    public GuestLocationsData(@NotNull List<GPSPointData> list, @Nullable String str, @Nullable UserTypeData userTypeData) {
        Intrinsics.checkNotNullParameter(list, "gpsPoints");
        this.gpsPoints = list;
        this.user = str;
        this.userType = userTypeData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestLocationsData copy$default(GuestLocationsData guestLocationsData, List list, String str, UserTypeData userTypeData, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guestLocationsData.gpsPoints;
        }
        if ((i & 2) != 0) {
            str = guestLocationsData.user;
        }
        if ((i & 4) != 0) {
            userTypeData = guestLocationsData.userType;
        }
        return guestLocationsData.copy(list, str, userTypeData);
    }

    @NotNull
    public final List<GPSPointData> component1() {
        return this.gpsPoints;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UserTypeData getUserType() {
        return this.userType;
    }

    @NotNull
    public final GuestLocationsData copy(@NotNull List<GPSPointData> gpsPoints, @Nullable String user, @Nullable UserTypeData userType) {
        Intrinsics.checkNotNullParameter(gpsPoints, "gpsPoints");
        return new GuestLocationsData(gpsPoints, user, userType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestLocationsData)) {
            return false;
        }
        GuestLocationsData guestLocationsData = (GuestLocationsData) other;
        return Intrinsics.areEqual(this.gpsPoints, guestLocationsData.gpsPoints) && Intrinsics.areEqual(this.user, guestLocationsData.user) && this.userType == guestLocationsData.userType;
    }

    @NotNull
    public final List<GPSPointData> getGpsPoints() {
        return this.gpsPoints;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    @Nullable
    public final UserTypeData getUserType() {
        return this.userType;
    }

    public int hashCode() {
        int iHashCode = this.gpsPoints.hashCode() * 31;
        String str = this.user;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserTypeData userTypeData = this.userType;
        return iHashCode2 + (userTypeData != null ? userTypeData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestLocationsData(gpsPoints=" + this.gpsPoints + ", user=" + this.user + ", userType=" + this.userType + ")";
    }

    public /* synthetic */ GuestLocationsData(List list, String str, UserTypeData userTypeData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : userTypeData);
    }
}
