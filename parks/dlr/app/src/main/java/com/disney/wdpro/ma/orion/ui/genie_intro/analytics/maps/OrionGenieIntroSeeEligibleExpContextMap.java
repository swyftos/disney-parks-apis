package com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroSeeEligibleExpContextMap;", "", "searchDate", "", "<init>", "(Ljava/lang/String;)V", "getSearchDate", "()Ljava/lang/String;", "build", "", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroSeeEligibleExpContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String searchDate;

    public OrionGenieIntroSeeEligibleExpContextMap(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        this.searchDate = str;
    }

    public static /* synthetic */ OrionGenieIntroSeeEligibleExpContextMap copy$default(OrionGenieIntroSeeEligibleExpContextMap orionGenieIntroSeeEligibleExpContextMap, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieIntroSeeEligibleExpContextMap.searchDate;
        }
        return orionGenieIntroSeeEligibleExpContextMap.copy(str);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final OrionGenieIntroSeeEligibleExpContextMap copy(@NotNull String searchDate) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        return new OrionGenieIntroSeeEligibleExpContextMap(searchDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionGenieIntroSeeEligibleExpContextMap) && Intrinsics.areEqual(this.searchDate, ((OrionGenieIntroSeeEligibleExpContextMap) other).searchDate);
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        return this.searchDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroSeeEligibleExpContextMap(searchDate=" + this.searchDate + ")";
    }
}
