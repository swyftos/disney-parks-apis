package com.disney.wdpro.locationservices.location_core.geofence.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isoCountryCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "state", "city", "latitude", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "longitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)V", "getIsoCountryCode", "()Ljava/lang/String;", "getState", "getCity", "getLatitude", "()D", "getLongitude", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CurrentPlace {

    @NotNull
    private final String city;

    @NotNull
    private final String isoCountryCode;
    private final double latitude;
    private final double longitude;

    @NotNull
    private final String state;

    public CurrentPlace(@NotNull String str, @NotNull String str2, @NotNull String str3, double d, double d2) {
        Intrinsics.checkNotNullParameter(str, "isoCountryCode");
        Intrinsics.checkNotNullParameter(str2, "state");
        Intrinsics.checkNotNullParameter(str3, "city");
        this.isoCountryCode = str;
        this.state = str2;
        this.city = str3;
        this.latitude = d;
        this.longitude = d2;
    }

    public static /* synthetic */ CurrentPlace copy$default(CurrentPlace currentPlace, String str, String str2, String str3, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = currentPlace.isoCountryCode;
        }
        if ((i & 2) != 0) {
            str2 = currentPlace.state;
        }
        if ((i & 4) != 0) {
            str3 = currentPlace.city;
        }
        if ((i & 8) != 0) {
            d = currentPlace.latitude;
        }
        if ((i & 16) != 0) {
            d2 = currentPlace.longitude;
        }
        double d3 = d2;
        String str4 = str3;
        return currentPlace.copy(str, str2, str4, d, d3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final CurrentPlace copy(@NotNull String isoCountryCode, @NotNull String state, @NotNull String city, double latitude, double longitude) {
        Intrinsics.checkNotNullParameter(isoCountryCode, "isoCountryCode");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(city, "city");
        return new CurrentPlace(isoCountryCode, state, city, latitude, longitude);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentPlace)) {
            return false;
        }
        CurrentPlace currentPlace = (CurrentPlace) other;
        return Intrinsics.areEqual(this.isoCountryCode, currentPlace.isoCountryCode) && Intrinsics.areEqual(this.state, currentPlace.state) && Intrinsics.areEqual(this.city, currentPlace.city) && Double.compare(this.latitude, currentPlace.latitude) == 0 && Double.compare(this.longitude, currentPlace.longitude) == 0;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        return (((((((this.isoCountryCode.hashCode() * 31) + this.state.hashCode()) * 31) + this.city.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude);
    }

    @NotNull
    public String toString() {
        return "CurrentPlace(isoCountryCode=" + this.isoCountryCode + ", state=" + this.state + ", city=" + this.city + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
