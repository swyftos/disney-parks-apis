package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.maps;

import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.AnalyticsContext;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.ProductsAndEvents;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/maps/OrionGeniePlusParkSelectProductSelectAndContinueContextMap;", "", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "currentDate", "Ljava/time/LocalDate;", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/time/LocalDate;)V", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getCurrentDate", "()Ljava/time/LocalDate;", "build", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/AnalyticsContext;", "productsAndEvents", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusParkSelectProductSelectAndContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate currentDate;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    public OrionGeniePlusParkSelectProductSelectAndContinueContextMap(@NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        this.searchData = mAAnalyticsSearchData;
        this.currentDate = localDate;
    }

    public static /* synthetic */ OrionGeniePlusParkSelectProductSelectAndContinueContextMap copy$default(OrionGeniePlusParkSelectProductSelectAndContinueContextMap orionGeniePlusParkSelectProductSelectAndContinueContextMap, MAAnalyticsSearchData mAAnalyticsSearchData, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAnalyticsSearchData = orionGeniePlusParkSelectProductSelectAndContinueContextMap.searchData;
        }
        if ((i & 2) != 0) {
            localDate = orionGeniePlusParkSelectProductSelectAndContinueContextMap.currentDate;
        }
        return orionGeniePlusParkSelectProductSelectAndContinueContextMap.copy(mAAnalyticsSearchData, localDate);
    }

    @NotNull
    public final AnalyticsContext build(@NotNull ProductsAndEvents productsAndEvents) {
        Intrinsics.checkNotNullParameter(productsAndEvents, "productsAndEvents");
        Pair pair = TuplesKt.to("link.category", "GeniePlusPurchase");
        Pair pair2 = TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays());
        String str = String.format(this.searchData.getSearchDate(), Arrays.copyOf(new Object[]{DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("search.date", str), TuplesKt.to("&&products", productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (!StringsKt.isBlank(productsAndEvents.getEvents())) {
            mapMutableMapOf.put("&&events", productsAndEvents.getEvents());
        }
        return new AnalyticsContext(mapMutableMapOf);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    public final OrionGeniePlusParkSelectProductSelectAndContinueContextMap copy(@NotNull MAAnalyticsSearchData searchData, @NotNull LocalDate currentDate) {
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        return new OrionGeniePlusParkSelectProductSelectAndContinueContextMap(searchData, currentDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusParkSelectProductSelectAndContinueContextMap)) {
            return false;
        }
        OrionGeniePlusParkSelectProductSelectAndContinueContextMap orionGeniePlusParkSelectProductSelectAndContinueContextMap = (OrionGeniePlusParkSelectProductSelectAndContinueContextMap) other;
        return Intrinsics.areEqual(this.searchData, orionGeniePlusParkSelectProductSelectAndContinueContextMap.searchData) && Intrinsics.areEqual(this.currentDate, orionGeniePlusParkSelectProductSelectAndContinueContextMap.currentDate);
    }

    @NotNull
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    public int hashCode() {
        return (this.searchData.hashCode() * 31) + this.currentDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusParkSelectProductSelectAndContinueContextMap(searchData=" + this.searchData + ", currentDate=" + this.currentDate + ")";
    }
}
