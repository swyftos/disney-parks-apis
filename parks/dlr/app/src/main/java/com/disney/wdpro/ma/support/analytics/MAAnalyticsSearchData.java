package com.disney.wdpro.ma.support.analytics;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", MAAnalyticsSList.EMPTY, "searchWindowDays", MAAnalyticsSList.EMPTY, "searchDate", "searchWindow", "searchTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSearchWindowDays", "()Ljava/lang/String;", "getSearchDate", "getSearchWindow", "getSearchTime", "component1", "component2", "component3", "component4", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "ma-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAAnalyticsSearchData {

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String searchWindowDays;

    public MAAnalyticsSearchData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str2, "searchDate");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(str4, "searchTime");
        this.searchWindowDays = str;
        this.searchDate = str2;
        this.searchWindow = str3;
        this.searchTime = str4;
    }

    public static /* synthetic */ MAAnalyticsSearchData copy$default(MAAnalyticsSearchData mAAnalyticsSearchData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAAnalyticsSearchData.searchWindowDays;
        }
        if ((i & 2) != 0) {
            str2 = mAAnalyticsSearchData.searchDate;
        }
        if ((i & 4) != 0) {
            str3 = mAAnalyticsSearchData.searchWindow;
        }
        if ((i & 8) != 0) {
            str4 = mAAnalyticsSearchData.searchTime;
        }
        return mAAnalyticsSearchData.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final MAAnalyticsSearchData copy(@NotNull String searchWindowDays, @NotNull String searchDate, @NotNull String searchWindow, @NotNull String searchTime) {
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        return new MAAnalyticsSearchData(searchWindowDays, searchDate, searchWindow, searchTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAAnalyticsSearchData)) {
            return false;
        }
        MAAnalyticsSearchData mAAnalyticsSearchData = (MAAnalyticsSearchData) other;
        return Intrinsics.areEqual(this.searchWindowDays, mAAnalyticsSearchData.searchWindowDays) && Intrinsics.areEqual(this.searchDate, mAAnalyticsSearchData.searchDate) && Intrinsics.areEqual(this.searchWindow, mAAnalyticsSearchData.searchWindow) && Intrinsics.areEqual(this.searchTime, mAAnalyticsSearchData.searchTime);
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    public int hashCode() {
        return (((((this.searchWindowDays.hashCode() * 31) + this.searchDate.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAAnalyticsSearchData(searchWindowDays=" + this.searchWindowDays + ", searchDate=" + this.searchDate + ", searchWindow=" + this.searchWindow + ", searchTime=" + this.searchTime + ")";
    }
}
