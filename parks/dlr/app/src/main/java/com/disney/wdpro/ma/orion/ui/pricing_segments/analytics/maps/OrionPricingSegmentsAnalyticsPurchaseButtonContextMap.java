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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/maps/OrionPricingSegmentsAnalyticsPurchaseButtonContextMap;", "", "segmentNumber", "", "segments", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "productString", "", "<init>", "(ILjava/util/List;Ljava/lang/String;)V", "getSegmentNumber", "()I", "getSegments", "()Ljava/util/List;", "getProductString", "()Ljava/lang/String;", "build", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPricingSegmentsAnalyticsPurchaseButtonContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String productString;
    private final int segmentNumber;

    @NotNull
    private final List<MAPricingSegmentsSectionData> segments;

    public OrionPricingSegmentsAnalyticsPurchaseButtonContextMap(int i, @NotNull List<MAPricingSegmentsSectionData> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "segments");
        Intrinsics.checkNotNullParameter(str, "productString");
        this.segmentNumber = i;
        this.segments = list;
        this.productString = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPricingSegmentsAnalyticsPurchaseButtonContextMap copy$default(OrionPricingSegmentsAnalyticsPurchaseButtonContextMap orionPricingSegmentsAnalyticsPurchaseButtonContextMap, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = orionPricingSegmentsAnalyticsPurchaseButtonContextMap.segmentNumber;
        }
        if ((i2 & 2) != 0) {
            list = orionPricingSegmentsAnalyticsPurchaseButtonContextMap.segments;
        }
        if ((i2 & 4) != 0) {
            str = orionPricingSegmentsAnalyticsPurchaseButtonContextMap.productString;
        }
        return orionPricingSegmentsAnalyticsPurchaseButtonContextMap.copy(i, list, str);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to(OrionPricingSegmentsAnalyticsConstants.KEY_LINK_DETAILS, StringsKt.replace$default(OrionPricingSegmentsAnalyticsConstants.VALUE_LINK_DETAILS, OrionPricingSegmentsAnalyticsConstants.VALUE_LINK_DETAILS_NUMBER, String.valueOf(this.segmentNumber), false, 4, (Object) null)), TuplesKt.to(OrionPricingSegmentsAnalyticsConstants.KEY_PURCH_GROUP_COUNT, new OrionPricingSegmentsAnalyticsPurchaseGroup.Builder(this.segments).build().toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE), TuplesKt.to("&&products", this.productString), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSegmentNumber() {
        return this.segmentNumber;
    }

    @NotNull
    public final List<MAPricingSegmentsSectionData> component2() {
        return this.segments;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final OrionPricingSegmentsAnalyticsPurchaseButtonContextMap copy(int segmentNumber, @NotNull List<MAPricingSegmentsSectionData> segments, @NotNull String productString) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(productString, "productString");
        return new OrionPricingSegmentsAnalyticsPurchaseButtonContextMap(segmentNumber, segments, productString);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPricingSegmentsAnalyticsPurchaseButtonContextMap)) {
            return false;
        }
        OrionPricingSegmentsAnalyticsPurchaseButtonContextMap orionPricingSegmentsAnalyticsPurchaseButtonContextMap = (OrionPricingSegmentsAnalyticsPurchaseButtonContextMap) other;
        return this.segmentNumber == orionPricingSegmentsAnalyticsPurchaseButtonContextMap.segmentNumber && Intrinsics.areEqual(this.segments, orionPricingSegmentsAnalyticsPurchaseButtonContextMap.segments) && Intrinsics.areEqual(this.productString, orionPricingSegmentsAnalyticsPurchaseButtonContextMap.productString);
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
    }

    public final int getSegmentNumber() {
        return this.segmentNumber;
    }

    @NotNull
    public final List<MAPricingSegmentsSectionData> getSegments() {
        return this.segments;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.segmentNumber) * 31) + this.segments.hashCode()) * 31) + this.productString.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPricingSegmentsAnalyticsPurchaseButtonContextMap(segmentNumber=" + this.segmentNumber + ", segments=" + this.segments + ", productString=" + this.productString + ")";
    }
}
