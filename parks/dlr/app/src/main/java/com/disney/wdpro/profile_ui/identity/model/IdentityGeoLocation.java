package com.disney.wdpro.profile_ui.identity.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;", "", "continentAlpha2", "", "countryAlpha2", "latitude", "", "longitude", "regionAlpha2", "usedFallback", "", "ip", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getContinentAlpha2", "()Ljava/lang/String;", "getCountryAlpha2", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getRegionAlpha2", "getUsedFallback", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityGeoLocation {

    @Nullable
    private final String continentAlpha2;

    @Nullable
    private final String countryAlpha2;

    @Nullable
    private final String ip;

    @Nullable
    private final Double latitude;

    @Nullable
    private final Double longitude;

    @Nullable
    private final String regionAlpha2;

    @Nullable
    private final Boolean usedFallback;

    public IdentityGeoLocation(@Nullable String str, @Nullable String str2, @Nullable Double d, @Nullable Double d2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4) {
        this.continentAlpha2 = str;
        this.countryAlpha2 = str2;
        this.latitude = d;
        this.longitude = d2;
        this.regionAlpha2 = str3;
        this.usedFallback = bool;
        this.ip = str4;
    }

    public static /* synthetic */ IdentityGeoLocation copy$default(IdentityGeoLocation identityGeoLocation, String str, String str2, Double d, Double d2, String str3, Boolean bool, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityGeoLocation.continentAlpha2;
        }
        if ((i & 2) != 0) {
            str2 = identityGeoLocation.countryAlpha2;
        }
        if ((i & 4) != 0) {
            d = identityGeoLocation.latitude;
        }
        if ((i & 8) != 0) {
            d2 = identityGeoLocation.longitude;
        }
        if ((i & 16) != 0) {
            str3 = identityGeoLocation.regionAlpha2;
        }
        if ((i & 32) != 0) {
            bool = identityGeoLocation.usedFallback;
        }
        if ((i & 64) != 0) {
            str4 = identityGeoLocation.ip;
        }
        Boolean bool2 = bool;
        String str5 = str4;
        String str6 = str3;
        Double d3 = d;
        return identityGeoLocation.copy(str, str2, d3, d2, str6, bool2, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContinentAlpha2() {
        return this.continentAlpha2;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryAlpha2() {
        return this.countryAlpha2;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegionAlpha2() {
        return this.regionAlpha2;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getUsedFallback() {
        return this.usedFallback;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    @NotNull
    public final IdentityGeoLocation copy(@Nullable String continentAlpha2, @Nullable String countryAlpha2, @Nullable Double latitude, @Nullable Double longitude, @Nullable String regionAlpha2, @Nullable Boolean usedFallback, @Nullable String ip) {
        return new IdentityGeoLocation(continentAlpha2, countryAlpha2, latitude, longitude, regionAlpha2, usedFallback, ip);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityGeoLocation)) {
            return false;
        }
        IdentityGeoLocation identityGeoLocation = (IdentityGeoLocation) other;
        return Intrinsics.areEqual(this.continentAlpha2, identityGeoLocation.continentAlpha2) && Intrinsics.areEqual(this.countryAlpha2, identityGeoLocation.countryAlpha2) && Intrinsics.areEqual(this.latitude, identityGeoLocation.latitude) && Intrinsics.areEqual(this.longitude, identityGeoLocation.longitude) && Intrinsics.areEqual(this.regionAlpha2, identityGeoLocation.regionAlpha2) && Intrinsics.areEqual(this.usedFallback, identityGeoLocation.usedFallback) && Intrinsics.areEqual(this.ip, identityGeoLocation.ip);
    }

    @Nullable
    public final String getContinentAlpha2() {
        return this.continentAlpha2;
    }

    @Nullable
    public final String getCountryAlpha2() {
        return this.countryAlpha2;
    }

    @Nullable
    public final String getIp() {
        return this.ip;
    }

    @Nullable
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final Double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getRegionAlpha2() {
        return this.regionAlpha2;
    }

    @Nullable
    public final Boolean getUsedFallback() {
        return this.usedFallback;
    }

    public int hashCode() {
        String str = this.continentAlpha2;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.countryAlpha2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.latitude;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.longitude;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str3 = this.regionAlpha2;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.usedFallback;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.ip;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityGeoLocation(continentAlpha2=" + this.continentAlpha2 + ", countryAlpha2=" + this.countryAlpha2 + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", regionAlpha2=" + this.regionAlpha2 + ", usedFallback=" + this.usedFallback + ", ip=" + this.ip + ")";
    }
}
