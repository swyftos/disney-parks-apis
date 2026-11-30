package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/maps/OrionGeniePlusParkSelectScreenLoadContextMap;", "", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "currentDate", "Ljava/time/LocalDate;", "availableExperiences", "", OrionCommonAnalyticsConstants.KEY_STATUS, "", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/time/LocalDate;ILjava/lang/String;)V", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getCurrentDate", "()Ljava/time/LocalDate;", "getAvailableExperiences", "()I", "getStatus", "()Ljava/lang/String;", "build", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/AnalyticsContext;", "productsAndEvents", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusParkSelectScreenLoadContextMap {
    public static final int $stable = 8;
    private final int availableExperiences;

    @NotNull
    private final LocalDate currentDate;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String status;

    public OrionGeniePlusParkSelectScreenLoadContextMap(@NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull LocalDate localDate, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        Intrinsics.checkNotNullParameter(str, OrionCommonAnalyticsConstants.KEY_STATUS);
        this.searchData = mAAnalyticsSearchData;
        this.currentDate = localDate;
        this.availableExperiences = i;
        this.status = str;
    }

    public static /* synthetic */ OrionGeniePlusParkSelectScreenLoadContextMap copy$default(OrionGeniePlusParkSelectScreenLoadContextMap orionGeniePlusParkSelectScreenLoadContextMap, MAAnalyticsSearchData mAAnalyticsSearchData, LocalDate localDate, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mAAnalyticsSearchData = orionGeniePlusParkSelectScreenLoadContextMap.searchData;
        }
        if ((i2 & 2) != 0) {
            localDate = orionGeniePlusParkSelectScreenLoadContextMap.currentDate;
        }
        if ((i2 & 4) != 0) {
            i = orionGeniePlusParkSelectScreenLoadContextMap.availableExperiences;
        }
        if ((i2 & 8) != 0) {
            str = orionGeniePlusParkSelectScreenLoadContextMap.status;
        }
        return orionGeniePlusParkSelectScreenLoadContextMap.copy(mAAnalyticsSearchData, localDate, i, str);
    }

    @NotNull
    public final AnalyticsContext build(@NotNull ProductsAndEvents productsAndEvents) {
        Intrinsics.checkNotNullParameter(productsAndEvents, "productsAndEvents");
        Pair pair = TuplesKt.to("search.results", String.valueOf(this.availableExperiences));
        Pair pair2 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.status);
        Pair pair3 = TuplesKt.to("store", "Experience");
        Pair pair4 = TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays());
        String str = String.format(this.searchData.getSearchDate(), Arrays.copyOf(new Object[]{DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("search.date", str), TuplesKt.to("&&products", productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAvailableExperiences() {
        return this.availableExperiences;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final OrionGeniePlusParkSelectScreenLoadContextMap copy(@NotNull MAAnalyticsSearchData searchData, @NotNull LocalDate currentDate, int availableExperiences, @NotNull String status) {
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        return new OrionGeniePlusParkSelectScreenLoadContextMap(searchData, currentDate, availableExperiences, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusParkSelectScreenLoadContextMap)) {
            return false;
        }
        OrionGeniePlusParkSelectScreenLoadContextMap orionGeniePlusParkSelectScreenLoadContextMap = (OrionGeniePlusParkSelectScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.searchData, orionGeniePlusParkSelectScreenLoadContextMap.searchData) && Intrinsics.areEqual(this.currentDate, orionGeniePlusParkSelectScreenLoadContextMap.currentDate) && this.availableExperiences == orionGeniePlusParkSelectScreenLoadContextMap.availableExperiences && Intrinsics.areEqual(this.status, orionGeniePlusParkSelectScreenLoadContextMap.status);
    }

    public final int getAvailableExperiences() {
        return this.availableExperiences;
    }

    @NotNull
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((this.searchData.hashCode() * 31) + this.currentDate.hashCode()) * 31) + Integer.hashCode(this.availableExperiences)) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusParkSelectScreenLoadContextMap(searchData=" + this.searchData + ", currentDate=" + this.currentDate + ", availableExperiences=" + this.availableExperiences + ", status=" + this.status + ")";
    }
}
