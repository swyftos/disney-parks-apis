package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.OrionPricingSegmentsAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.OrionPricingSegmentsAnalyticsPurchaseGroup;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JU\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\nHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/maps/OrionPricingSegmentsAnalyticsScreenLoadContextMap;", "", "windowDays", "", "searchDate", OrionCommonAnalyticsConstants.KEY_STATUS, "segments", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "partySize", "", "productString", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getWindowDays", "()Ljava/lang/String;", "getSearchDate", "getStatus", "getSegments", "()Ljava/util/List;", "getPartySize", "()I", "getProductString", "getEvents", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPricingSegmentsAnalyticsScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String events;
    private final int partySize;

    @NotNull
    private final String productString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final List<MAPricingSegmentsSectionData> segments;

    @NotNull
    private final String status;

    @NotNull
    private final String windowDays;

    public OrionPricingSegmentsAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<MAPricingSegmentsSectionData> list, int i, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "windowDays");
        Intrinsics.checkNotNullParameter(str2, "searchDate");
        Intrinsics.checkNotNullParameter(str3, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(list, "segments");
        Intrinsics.checkNotNullParameter(str4, "productString");
        Intrinsics.checkNotNullParameter(str5, "events");
        this.windowDays = str;
        this.searchDate = str2;
        this.status = str3;
        this.segments = list;
        this.partySize = i;
        this.productString = str4;
        this.events = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPricingSegmentsAnalyticsScreenLoadContextMap copy$default(OrionPricingSegmentsAnalyticsScreenLoadContextMap orionPricingSegmentsAnalyticsScreenLoadContextMap, String str, String str2, String str3, List list, int i, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionPricingSegmentsAnalyticsScreenLoadContextMap.windowDays;
        }
        if ((i2 & 2) != 0) {
            str2 = orionPricingSegmentsAnalyticsScreenLoadContextMap.searchDate;
        }
        if ((i2 & 4) != 0) {
            str3 = orionPricingSegmentsAnalyticsScreenLoadContextMap.status;
        }
        if ((i2 & 8) != 0) {
            list = orionPricingSegmentsAnalyticsScreenLoadContextMap.segments;
        }
        if ((i2 & 16) != 0) {
            i = orionPricingSegmentsAnalyticsScreenLoadContextMap.partySize;
        }
        if ((i2 & 32) != 0) {
            str4 = orionPricingSegmentsAnalyticsScreenLoadContextMap.productString;
        }
        if ((i2 & 64) != 0) {
            str5 = orionPricingSegmentsAnalyticsScreenLoadContextMap.events;
        }
        String str6 = str4;
        String str7 = str5;
        int i3 = i;
        String str8 = str3;
        return orionPricingSegmentsAnalyticsScreenLoadContextMap.copy(str, str2, str8, list, i3, str6, str7);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.status), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionPricingSegmentsAnalyticsConstants.KEY_PURCH_GROUP_COUNT, new OrionPricingSegmentsAnalyticsPurchaseGroup.Builder(this.segments).build().toString()), TuplesKt.to("search.windowdays", this.windowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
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
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final List<MAPricingSegmentsSectionData> component4() {
        return this.segments;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final OrionPricingSegmentsAnalyticsScreenLoadContextMap copy(@NotNull String windowDays, @NotNull String searchDate, @NotNull String status, @NotNull List<MAPricingSegmentsSectionData> segments, int partySize, @NotNull String productString, @NotNull String events) {
        Intrinsics.checkNotNullParameter(windowDays, "windowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionPricingSegmentsAnalyticsScreenLoadContextMap(windowDays, searchDate, status, segments, partySize, productString, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPricingSegmentsAnalyticsScreenLoadContextMap)) {
            return false;
        }
        OrionPricingSegmentsAnalyticsScreenLoadContextMap orionPricingSegmentsAnalyticsScreenLoadContextMap = (OrionPricingSegmentsAnalyticsScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.windowDays, orionPricingSegmentsAnalyticsScreenLoadContextMap.windowDays) && Intrinsics.areEqual(this.searchDate, orionPricingSegmentsAnalyticsScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.status, orionPricingSegmentsAnalyticsScreenLoadContextMap.status) && Intrinsics.areEqual(this.segments, orionPricingSegmentsAnalyticsScreenLoadContextMap.segments) && this.partySize == orionPricingSegmentsAnalyticsScreenLoadContextMap.partySize && Intrinsics.areEqual(this.productString, orionPricingSegmentsAnalyticsScreenLoadContextMap.productString) && Intrinsics.areEqual(this.events, orionPricingSegmentsAnalyticsScreenLoadContextMap.events);
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final List<MAPricingSegmentsSectionData> getSegments() {
        return this.segments;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getWindowDays() {
        return this.windowDays;
    }

    public int hashCode() {
        return (((((((((((this.windowDays.hashCode() * 31) + this.searchDate.hashCode()) * 31) + this.status.hashCode()) * 31) + this.segments.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.productString.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPricingSegmentsAnalyticsScreenLoadContextMap(windowDays=" + this.windowDays + ", searchDate=" + this.searchDate + ", status=" + this.status + ", segments=" + this.segments + ", partySize=" + this.partySize + ", productString=" + this.productString + ", events=" + this.events + ")";
    }
}
