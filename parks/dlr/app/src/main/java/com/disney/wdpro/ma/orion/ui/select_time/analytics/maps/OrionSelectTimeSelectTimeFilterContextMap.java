package com.disney.wdpro.ma.orion.ui.select_time.analytics.maps;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeSelectTimeFilterContextMap;", "", "searchDate", "", "searchTime", "searchWindow", "searchResults", OrionCommonAnalyticsConstants.KEY_STATUS, "flowName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSearchDate", "()Ljava/lang/String;", "getSearchTime", "getSearchWindow", "getSearchResults", "getStatus", "getFlowName", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTimeSelectTimeFilterContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String flowName;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchResults;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String status;

    public OrionSelectTimeSelectTimeFilterContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "searchTime");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(str4, "searchResults");
        Intrinsics.checkNotNullParameter(str5, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(str6, "flowName");
        this.searchDate = str;
        this.searchTime = str2;
        this.searchWindow = str3;
        this.searchResults = str4;
        this.status = str5;
        this.flowName = str6;
    }

    public static /* synthetic */ OrionSelectTimeSelectTimeFilterContextMap copy$default(OrionSelectTimeSelectTimeFilterContextMap orionSelectTimeSelectTimeFilterContextMap, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionSelectTimeSelectTimeFilterContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            str2 = orionSelectTimeSelectTimeFilterContextMap.searchTime;
        }
        if ((i & 4) != 0) {
            str3 = orionSelectTimeSelectTimeFilterContextMap.searchWindow;
        }
        if ((i & 8) != 0) {
            str4 = orionSelectTimeSelectTimeFilterContextMap.searchResults;
        }
        if ((i & 16) != 0) {
            str5 = orionSelectTimeSelectTimeFilterContextMap.status;
        }
        if ((i & 32) != 0) {
            str6 = orionSelectTimeSelectTimeFilterContextMap.flowName;
        }
        String str7 = str5;
        String str8 = str6;
        return orionSelectTimeSelectTimeFilterContextMap.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to("search.results", this.searchResults), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.status), TuplesKt.to("flow.name", this.flowName)});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    public final OrionSelectTimeSelectTimeFilterContextMap copy(@NotNull String searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String searchResults, @NotNull String status, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return new OrionSelectTimeSelectTimeFilterContextMap(searchDate, searchTime, searchWindow, searchResults, status, flowName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeSelectTimeFilterContextMap)) {
            return false;
        }
        OrionSelectTimeSelectTimeFilterContextMap orionSelectTimeSelectTimeFilterContextMap = (OrionSelectTimeSelectTimeFilterContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionSelectTimeSelectTimeFilterContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionSelectTimeSelectTimeFilterContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionSelectTimeSelectTimeFilterContextMap.searchWindow) && Intrinsics.areEqual(this.searchResults, orionSelectTimeSelectTimeFilterContextMap.searchResults) && Intrinsics.areEqual(this.status, orionSelectTimeSelectTimeFilterContextMap.status) && Intrinsics.areEqual(this.flowName, orionSelectTimeSelectTimeFilterContextMap.flowName);
    }

    @NotNull
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchResults() {
        return this.searchResults;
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
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((((this.searchDate.hashCode() * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchResults.hashCode()) * 31) + this.status.hashCode()) * 31) + this.flowName.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeSelectTimeFilterContextMap(searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", searchResults=" + this.searchResults + ", status=" + this.status + ", flowName=" + this.flowName + ")";
    }
}
