package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardCTA;", "Ljava/io/Serializable;", "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "displayMessageCheckmark", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryCTAAction", "primaryCTATitle", "secondaryCTATitle", "value", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getDisplayMessageCheckmark", "()Z", "getPrimaryCTAAction", "getPrimaryCTATitle", "getSecondaryCTATitle", "getValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DashboardCardCTA implements Serializable {
    private final boolean displayMessageCheckmark;

    @Nullable
    private final String message;

    @Nullable
    private final String primaryCTAAction;

    @Nullable
    private final String primaryCTATitle;

    @Nullable
    private final String secondaryCTATitle;

    @Nullable
    private final String value;

    public DashboardCardCTA(@Nullable String str, boolean z, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.message = str;
        this.displayMessageCheckmark = z;
        this.primaryCTAAction = str2;
        this.primaryCTATitle = str3;
        this.secondaryCTATitle = str4;
        this.value = str5;
    }

    public static /* synthetic */ DashboardCardCTA copy$default(DashboardCardCTA dashboardCardCTA, String str, boolean z, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dashboardCardCTA.message;
        }
        if ((i & 2) != 0) {
            z = dashboardCardCTA.displayMessageCheckmark;
        }
        if ((i & 4) != 0) {
            str2 = dashboardCardCTA.primaryCTAAction;
        }
        if ((i & 8) != 0) {
            str3 = dashboardCardCTA.primaryCTATitle;
        }
        if ((i & 16) != 0) {
            str4 = dashboardCardCTA.secondaryCTATitle;
        }
        if ((i & 32) != 0) {
            str5 = dashboardCardCTA.value;
        }
        String str6 = str4;
        String str7 = str5;
        return dashboardCardCTA.copy(str, z, str2, str3, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDisplayMessageCheckmark() {
        return this.displayMessageCheckmark;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryCTAAction() {
        return this.primaryCTAAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final DashboardCardCTA copy(@Nullable String message, boolean displayMessageCheckmark, @Nullable String primaryCTAAction, @Nullable String primaryCTATitle, @Nullable String secondaryCTATitle, @Nullable String value) {
        return new DashboardCardCTA(message, displayMessageCheckmark, primaryCTAAction, primaryCTATitle, secondaryCTATitle, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashboardCardCTA)) {
            return false;
        }
        DashboardCardCTA dashboardCardCTA = (DashboardCardCTA) other;
        return Intrinsics.areEqual(this.message, dashboardCardCTA.message) && this.displayMessageCheckmark == dashboardCardCTA.displayMessageCheckmark && Intrinsics.areEqual(this.primaryCTAAction, dashboardCardCTA.primaryCTAAction) && Intrinsics.areEqual(this.primaryCTATitle, dashboardCardCTA.primaryCTATitle) && Intrinsics.areEqual(this.secondaryCTATitle, dashboardCardCTA.secondaryCTATitle) && Intrinsics.areEqual(this.value, dashboardCardCTA.value);
    }

    public final boolean getDisplayMessageCheckmark() {
        return this.displayMessageCheckmark;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getPrimaryCTAAction() {
        return this.primaryCTAAction;
    }

    @Nullable
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.displayMessageCheckmark)) * 31;
        String str2 = this.primaryCTAAction;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryCTATitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondaryCTATitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.value;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DashboardCardCTA(message=" + this.message + ", displayMessageCheckmark=" + this.displayMessageCheckmark + ", primaryCTAAction=" + this.primaryCTAAction + ", primaryCTATitle=" + this.primaryCTATitle + ", secondaryCTATitle=" + this.secondaryCTATitle + ", value=" + this.value + ")";
    }

    public /* synthetic */ DashboardCardCTA(String str, boolean z, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2, str3, str4, str5);
    }
}
