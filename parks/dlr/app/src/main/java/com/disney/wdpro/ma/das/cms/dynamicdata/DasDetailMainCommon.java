package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainCommon;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "offerTimeLabel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "offerTimeShowTimeLabel", "showTimeLabel", "nextShowtimeLabel", "showtimesLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOfferTimeLabel", "()Ljava/lang/String;", "getOfferTimeShowTimeLabel", "getShowTimeLabel", "getNextShowtimeLabel", "getShowtimesLabel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasDetailMainCommon {

    @Nullable
    private final String nextShowtimeLabel;

    @Nullable
    private final String offerTimeLabel;

    @Nullable
    private final String offerTimeShowTimeLabel;

    @Nullable
    private final String showTimeLabel;

    @Nullable
    private final String showtimesLabel;

    public DasDetailMainCommon(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.offerTimeLabel = str;
        this.offerTimeShowTimeLabel = str2;
        this.showTimeLabel = str3;
        this.nextShowtimeLabel = str4;
        this.showtimesLabel = str5;
    }

    public static /* synthetic */ DasDetailMainCommon copy$default(DasDetailMainCommon dasDetailMainCommon, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasDetailMainCommon.offerTimeLabel;
        }
        if ((i & 2) != 0) {
            str2 = dasDetailMainCommon.offerTimeShowTimeLabel;
        }
        if ((i & 4) != 0) {
            str3 = dasDetailMainCommon.showTimeLabel;
        }
        if ((i & 8) != 0) {
            str4 = dasDetailMainCommon.nextShowtimeLabel;
        }
        if ((i & 16) != 0) {
            str5 = dasDetailMainCommon.showtimesLabel;
        }
        String str6 = str5;
        String str7 = str3;
        return dasDetailMainCommon.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShowTimeLabel() {
        return this.showTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    @NotNull
    public final DasDetailMainCommon copy(@Nullable String offerTimeLabel, @Nullable String offerTimeShowTimeLabel, @Nullable String showTimeLabel, @Nullable String nextShowtimeLabel, @Nullable String showtimesLabel) {
        return new DasDetailMainCommon(offerTimeLabel, offerTimeShowTimeLabel, showTimeLabel, nextShowtimeLabel, showtimesLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasDetailMainCommon)) {
            return false;
        }
        DasDetailMainCommon dasDetailMainCommon = (DasDetailMainCommon) other;
        return Intrinsics.areEqual(this.offerTimeLabel, dasDetailMainCommon.offerTimeLabel) && Intrinsics.areEqual(this.offerTimeShowTimeLabel, dasDetailMainCommon.offerTimeShowTimeLabel) && Intrinsics.areEqual(this.showTimeLabel, dasDetailMainCommon.showTimeLabel) && Intrinsics.areEqual(this.nextShowtimeLabel, dasDetailMainCommon.nextShowtimeLabel) && Intrinsics.areEqual(this.showtimesLabel, dasDetailMainCommon.showtimesLabel);
    }

    @Nullable
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @Nullable
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    public final String getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    @Nullable
    public final String getShowTimeLabel() {
        return this.showTimeLabel;
    }

    @Nullable
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    public int hashCode() {
        String str = this.offerTimeLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerTimeShowTimeLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showTimeLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nextShowtimeLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.showtimesLabel;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DasDetailMainCommon(offerTimeLabel=" + this.offerTimeLabel + ", offerTimeShowTimeLabel=" + this.offerTimeShowTimeLabel + ", showTimeLabel=" + this.showTimeLabel + ", nextShowtimeLabel=" + this.nextShowtimeLabel + ", showtimesLabel=" + this.showtimesLabel + ")";
    }
}
