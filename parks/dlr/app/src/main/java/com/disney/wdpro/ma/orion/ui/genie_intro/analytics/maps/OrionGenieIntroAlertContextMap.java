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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroAlertContextMap;", "", "searchDate", "", "userAlert", "searchWindowDays", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getSearchDate", "()Ljava/lang/String;", "getUserAlert", "getSearchWindowDays", "()Ljava/lang/Long;", "Ljava/lang/Long;", "build", "", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroAlertContextMap;", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroAlertContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String searchDate;

    @Nullable
    private final Long searchWindowDays;

    @NotNull
    private final String userAlert;

    public OrionGenieIntroAlertContextMap(@NotNull String str, @NotNull String str2, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "userAlert");
        this.searchDate = str;
        this.userAlert = str2;
        this.searchWindowDays = l;
    }

    public static /* synthetic */ OrionGenieIntroAlertContextMap copy$default(OrionGenieIntroAlertContextMap orionGenieIntroAlertContextMap, String str, String str2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieIntroAlertContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            str2 = orionGenieIntroAlertContextMap.userAlert;
        }
        if ((i & 4) != 0) {
            l = orionGenieIntroAlertContextMap.searchWindowDays;
        }
        return orionGenieIntroAlertContextMap.copy(str, str2, l);
    }

    @NotNull
    public final Map<String, String> build() {
        String strValueOf;
        Pair pair = TuplesKt.to("link.category", "GeniePlusPurchase");
        Long l = this.searchWindowDays;
        if (l == null || (strValueOf = String.valueOf(l.longValue())) == null) {
            strValueOf = "0";
        }
        return MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to("search.windowdays", strValueOf), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("user.alert", this.userAlert), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserAlert() {
        return this.userAlert;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final OrionGenieIntroAlertContextMap copy(@NotNull String searchDate, @NotNull String userAlert, @Nullable Long searchWindowDays) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(userAlert, "userAlert");
        return new OrionGenieIntroAlertContextMap(searchDate, userAlert, searchWindowDays);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroAlertContextMap)) {
            return false;
        }
        OrionGenieIntroAlertContextMap orionGenieIntroAlertContextMap = (OrionGenieIntroAlertContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionGenieIntroAlertContextMap.searchDate) && Intrinsics.areEqual(this.userAlert, orionGenieIntroAlertContextMap.userAlert) && Intrinsics.areEqual(this.searchWindowDays, orionGenieIntroAlertContextMap.searchWindowDays);
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    public final Long getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final String getUserAlert() {
        return this.userAlert;
    }

    public int hashCode() {
        int iHashCode = ((this.searchDate.hashCode() * 31) + this.userAlert.hashCode()) * 31;
        Long l = this.searchWindowDays;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroAlertContextMap(searchDate=" + this.searchDate + ", userAlert=" + this.userAlert + ", searchWindowDays=" + this.searchWindowDays + ")";
    }
}
