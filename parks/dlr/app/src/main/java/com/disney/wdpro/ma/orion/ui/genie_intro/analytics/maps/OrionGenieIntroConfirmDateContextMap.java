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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroConfirmDateContextMap;", "", "searchDate", "", "searchWindowDays", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getSearchDate", "()Ljava/lang/String;", "getSearchWindowDays", "()Ljava/lang/Long;", "Ljava/lang/Long;", "build", "", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroConfirmDateContextMap;", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroConfirmDateContextMap {
    public static final int $stable = 0;

    @Nullable
    private final String searchDate;

    @Nullable
    private final Long searchWindowDays;

    public OrionGenieIntroConfirmDateContextMap(@Nullable String str, @Nullable Long l) {
        this.searchDate = str;
        this.searchWindowDays = l;
    }

    public static /* synthetic */ OrionGenieIntroConfirmDateContextMap copy$default(OrionGenieIntroConfirmDateContextMap orionGenieIntroConfirmDateContextMap, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieIntroConfirmDateContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            l = orionGenieIntroConfirmDateContextMap.searchWindowDays;
        }
        return orionGenieIntroConfirmDateContextMap.copy(str, l);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        String str = this.searchDate;
        if (str != null) {
            mapMutableMapOf.put("search.date", str);
        }
        Long l = this.searchWindowDays;
        if (l != null) {
            mapMutableMapOf.put("search.windowdays", String.valueOf(l.longValue()));
        }
        return mapMutableMapOf;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final OrionGenieIntroConfirmDateContextMap copy(@Nullable String searchDate, @Nullable Long searchWindowDays) {
        return new OrionGenieIntroConfirmDateContextMap(searchDate, searchWindowDays);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroConfirmDateContextMap)) {
            return false;
        }
        OrionGenieIntroConfirmDateContextMap orionGenieIntroConfirmDateContextMap = (OrionGenieIntroConfirmDateContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionGenieIntroConfirmDateContextMap.searchDate) && Intrinsics.areEqual(this.searchWindowDays, orionGenieIntroConfirmDateContextMap.searchWindowDays);
    }

    @Nullable
    public final String getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    public final Long getSearchWindowDays() {
        return this.searchWindowDays;
    }

    public int hashCode() {
        String str = this.searchDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.searchWindowDays;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroConfirmDateContextMap(searchDate=" + this.searchDate + ", searchWindowDays=" + this.searchWindowDays + ")";
    }
}
