package com.disney.wdpro.ma.orion.ui.review.singles_purchase.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/singles_purchase/analytics/maps/OrionReviewPlansDuringThisTimeContextMap;", "", "searchDate", "", "searchWindow", "searchTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSearchDate", "()Ljava/lang/String;", "getSearchWindow", "getSearchTime", "build", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewPlansDuringThisTimeContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    public OrionReviewPlansDuringThisTimeContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "searchWindow");
        Intrinsics.checkNotNullParameter(str3, "searchTime");
        this.searchDate = str;
        this.searchWindow = str2;
        this.searchTime = str3;
    }

    public static /* synthetic */ OrionReviewPlansDuringThisTimeContextMap copy$default(OrionReviewPlansDuringThisTimeContextMap orionReviewPlansDuringThisTimeContextMap, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionReviewPlansDuringThisTimeContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            str2 = orionReviewPlansDuringThisTimeContextMap.searchWindow;
        }
        if ((i & 4) != 0) {
            str3 = orionReviewPlansDuringThisTimeContextMap.searchTime;
        }
        return orionReviewPlansDuringThisTimeContextMap.copy(str, str2, str3);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final OrionReviewPlansDuringThisTimeContextMap copy(@NotNull String searchDate, @NotNull String searchWindow, @NotNull String searchTime) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        return new OrionReviewPlansDuringThisTimeContextMap(searchDate, searchWindow, searchTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewPlansDuringThisTimeContextMap)) {
            return false;
        }
        OrionReviewPlansDuringThisTimeContextMap orionReviewPlansDuringThisTimeContextMap = (OrionReviewPlansDuringThisTimeContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionReviewPlansDuringThisTimeContextMap.searchDate) && Intrinsics.areEqual(this.searchWindow, orionReviewPlansDuringThisTimeContextMap.searchWindow) && Intrinsics.areEqual(this.searchTime, orionReviewPlansDuringThisTimeContextMap.searchTime);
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

    public int hashCode() {
        return (((this.searchDate.hashCode() * 31) + this.searchWindow.hashCode()) * 31) + this.searchTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionReviewPlansDuringThisTimeContextMap(searchDate=" + this.searchDate + ", searchWindow=" + this.searchWindow + ", searchTime=" + this.searchTime + ")";
    }
}
