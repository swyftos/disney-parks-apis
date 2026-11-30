package com.disney.wdpro.ma.orion.ui.legal.analytics.maps;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/analytics/maps/OrionLegalDetailsAnalyticsScreenLoadContextMap;", "", "windowDays", "", "searchDate", "flowName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWindowDays", "()Ljava/lang/String;", "getSearchDate", "getFlowName", "build", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLegalDetailsAnalyticsScreenLoadContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String flowName;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String windowDays;

    public OrionLegalDetailsAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "windowDays");
        Intrinsics.checkNotNullParameter(str2, "searchDate");
        Intrinsics.checkNotNullParameter(str3, "flowName");
        this.windowDays = str;
        this.searchDate = str2;
        this.flowName = str3;
    }

    public static /* synthetic */ OrionLegalDetailsAnalyticsScreenLoadContextMap copy$default(OrionLegalDetailsAnalyticsScreenLoadContextMap orionLegalDetailsAnalyticsScreenLoadContextMap, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionLegalDetailsAnalyticsScreenLoadContextMap.windowDays;
        }
        if ((i & 2) != 0) {
            str2 = orionLegalDetailsAnalyticsScreenLoadContextMap.searchDate;
        }
        if ((i & 4) != 0) {
            str3 = orionLegalDetailsAnalyticsScreenLoadContextMap.flowName;
        }
        return orionLegalDetailsAnalyticsScreenLoadContextMap.copy(str, str2, str3);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", this.windowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("flow.name", this.flowName)});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWindowDays() {
        return this.windowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    public final OrionLegalDetailsAnalyticsScreenLoadContextMap copy(@NotNull String windowDays, @NotNull String searchDate, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(windowDays, "windowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return new OrionLegalDetailsAnalyticsScreenLoadContextMap(windowDays, searchDate, flowName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLegalDetailsAnalyticsScreenLoadContextMap)) {
            return false;
        }
        OrionLegalDetailsAnalyticsScreenLoadContextMap orionLegalDetailsAnalyticsScreenLoadContextMap = (OrionLegalDetailsAnalyticsScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.windowDays, orionLegalDetailsAnalyticsScreenLoadContextMap.windowDays) && Intrinsics.areEqual(this.searchDate, orionLegalDetailsAnalyticsScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.flowName, orionLegalDetailsAnalyticsScreenLoadContextMap.flowName);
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
    public final String getWindowDays() {
        return this.windowDays;
    }

    public int hashCode() {
        return (((this.windowDays.hashCode() * 31) + this.searchDate.hashCode()) * 31) + this.flowName.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionLegalDetailsAnalyticsScreenLoadContextMap(windowDays=" + this.windowDays + ", searchDate=" + this.searchDate + ", flowName=" + this.flowName + ")";
    }
}
