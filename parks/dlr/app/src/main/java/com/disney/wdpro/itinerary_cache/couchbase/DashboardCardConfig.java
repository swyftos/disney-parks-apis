package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006,"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig;", "Ljava/io/Serializable;", "imageTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "imageTitleType", "primaryCTAAnalytics", "secondaryCTAAnalytics", "moduleCTAAnalytics", "minAppVersion", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageTitle", "()Ljava/lang/String;", "setImageTitle", "(Ljava/lang/String;)V", "getImageTitleType", "setImageTitleType", "getPrimaryCTAAnalytics", "setPrimaryCTAAnalytics", "getSecondaryCTAAnalytics", "setSecondaryCTAAnalytics", "getModuleCTAAnalytics", "setModuleCTAAnalytics", "getMinAppVersion", "setMinAppVersion", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", LSEventsConstantsKt.TYPE, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DashboardCardConfig implements Serializable {

    @Nullable
    private String imageTitle;

    @Nullable
    private String imageTitleType;

    @Nullable
    private String minAppVersion;

    @Nullable
    private String moduleCTAAnalytics;

    @Nullable
    private String primaryCTAAnalytics;

    @Nullable
    private String secondaryCTAAnalytics;

    @Nullable
    private String type;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig$Type;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "RESORT", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {

        @NotNull
        public static final Type INSTANCE = new Type();

        @NotNull
        public static final String RESORT = "RESORT";

        private Type() {
        }
    }

    public DashboardCardConfig() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ DashboardCardConfig copy$default(DashboardCardConfig dashboardCardConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dashboardCardConfig.imageTitle;
        }
        if ((i & 2) != 0) {
            str2 = dashboardCardConfig.imageTitleType;
        }
        if ((i & 4) != 0) {
            str3 = dashboardCardConfig.primaryCTAAnalytics;
        }
        if ((i & 8) != 0) {
            str4 = dashboardCardConfig.secondaryCTAAnalytics;
        }
        if ((i & 16) != 0) {
            str5 = dashboardCardConfig.moduleCTAAnalytics;
        }
        if ((i & 32) != 0) {
            str6 = dashboardCardConfig.minAppVersion;
        }
        if ((i & 64) != 0) {
            str7 = dashboardCardConfig.type;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return dashboardCardConfig.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageTitle() {
        return this.imageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageTitleType() {
        return this.imageTitleType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryCTAAnalytics() {
        return this.primaryCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryCTAAnalytics() {
        return this.secondaryCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModuleCTAAnalytics() {
        return this.moduleCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final DashboardCardConfig copy(@Nullable String imageTitle, @Nullable String imageTitleType, @Nullable String primaryCTAAnalytics, @Nullable String secondaryCTAAnalytics, @Nullable String moduleCTAAnalytics, @Nullable String minAppVersion, @Nullable String type) {
        return new DashboardCardConfig(imageTitle, imageTitleType, primaryCTAAnalytics, secondaryCTAAnalytics, moduleCTAAnalytics, minAppVersion, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashboardCardConfig)) {
            return false;
        }
        DashboardCardConfig dashboardCardConfig = (DashboardCardConfig) other;
        return Intrinsics.areEqual(this.imageTitle, dashboardCardConfig.imageTitle) && Intrinsics.areEqual(this.imageTitleType, dashboardCardConfig.imageTitleType) && Intrinsics.areEqual(this.primaryCTAAnalytics, dashboardCardConfig.primaryCTAAnalytics) && Intrinsics.areEqual(this.secondaryCTAAnalytics, dashboardCardConfig.secondaryCTAAnalytics) && Intrinsics.areEqual(this.moduleCTAAnalytics, dashboardCardConfig.moduleCTAAnalytics) && Intrinsics.areEqual(this.minAppVersion, dashboardCardConfig.minAppVersion) && Intrinsics.areEqual(this.type, dashboardCardConfig.type);
    }

    @Nullable
    public final String getImageTitle() {
        return this.imageTitle;
    }

    @Nullable
    public final String getImageTitleType() {
        return this.imageTitleType;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final String getModuleCTAAnalytics() {
        return this.moduleCTAAnalytics;
    }

    @Nullable
    public final String getPrimaryCTAAnalytics() {
        return this.primaryCTAAnalytics;
    }

    @Nullable
    public final String getSecondaryCTAAnalytics() {
        return this.secondaryCTAAnalytics;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.imageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageTitleType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryCTAAnalytics;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondaryCTAAnalytics;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.moduleCTAAnalytics;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.minAppVersion;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.type;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setImageTitle(@Nullable String str) {
        this.imageTitle = str;
    }

    public final void setImageTitleType(@Nullable String str) {
        this.imageTitleType = str;
    }

    public final void setMinAppVersion(@Nullable String str) {
        this.minAppVersion = str;
    }

    public final void setModuleCTAAnalytics(@Nullable String str) {
        this.moduleCTAAnalytics = str;
    }

    public final void setPrimaryCTAAnalytics(@Nullable String str) {
        this.primaryCTAAnalytics = str;
    }

    public final void setSecondaryCTAAnalytics(@Nullable String str) {
        this.secondaryCTAAnalytics = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "DashboardCardConfig(imageTitle=" + this.imageTitle + ", imageTitleType=" + this.imageTitleType + ", primaryCTAAnalytics=" + this.primaryCTAAnalytics + ", secondaryCTAAnalytics=" + this.secondaryCTAAnalytics + ", moduleCTAAnalytics=" + this.moduleCTAAnalytics + ", minAppVersion=" + this.minAppVersion + ", type=" + this.type + ")";
    }

    public DashboardCardConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.imageTitle = str;
        this.imageTitleType = str2;
        this.primaryCTAAnalytics = str3;
        this.secondaryCTAAnalytics = str4;
        this.moduleCTAAnalytics = str5;
        this.minAppVersion = str6;
        this.type = str7;
    }

    public /* synthetic */ DashboardCardConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
