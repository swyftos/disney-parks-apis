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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeChangePartyContextMap;", "", "searchDate", "", "searchTime", "searchWindow", "flowName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSearchDate", "()Ljava/lang/String;", "getSearchTime", "getSearchWindow", "getFlowName", "build", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTimeChangePartyContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String flowName;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    public OrionSelectTimeChangePartyContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "searchTime");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(str4, "flowName");
        this.searchDate = str;
        this.searchTime = str2;
        this.searchWindow = str3;
        this.flowName = str4;
    }

    public static /* synthetic */ OrionSelectTimeChangePartyContextMap copy$default(OrionSelectTimeChangePartyContextMap orionSelectTimeChangePartyContextMap, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionSelectTimeChangePartyContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            str2 = orionSelectTimeChangePartyContextMap.searchTime;
        }
        if ((i & 4) != 0) {
            str3 = orionSelectTimeChangePartyContextMap.searchWindow;
        }
        if ((i & 8) != 0) {
            str4 = orionSelectTimeChangePartyContextMap.flowName;
        }
        return orionSelectTimeChangePartyContextMap.copy(str, str2, str3, str4);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("flow.name", this.flowName)});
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
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    public final OrionSelectTimeChangePartyContextMap copy(@NotNull String searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return new OrionSelectTimeChangePartyContextMap(searchDate, searchTime, searchWindow, flowName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeChangePartyContextMap)) {
            return false;
        }
        OrionSelectTimeChangePartyContextMap orionSelectTimeChangePartyContextMap = (OrionSelectTimeChangePartyContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionSelectTimeChangePartyContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionSelectTimeChangePartyContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionSelectTimeChangePartyContextMap.searchWindow) && Intrinsics.areEqual(this.flowName, orionSelectTimeChangePartyContextMap.flowName);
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
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    public int hashCode() {
        return (((((this.searchDate.hashCode() * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.flowName.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeChangePartyContextMap(searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", flowName=" + this.flowName + ")";
    }
}
