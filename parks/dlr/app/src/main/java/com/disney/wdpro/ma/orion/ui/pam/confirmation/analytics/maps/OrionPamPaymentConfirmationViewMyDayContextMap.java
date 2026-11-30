package com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentConfirmationViewMyDayContextMap;", "", "productString", "", "flowType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "oneSourceId", "searchWindow", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;)V", "getProductString", "()Ljava/lang/String;", "getFlowType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "getOneSourceId", "getSearchWindow", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "build", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamPaymentConfirmationViewMyDayContextMap {
    public static final int $stable = 8;

    @NotNull
    private final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String productString;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String searchWindow;

    public OrionPamPaymentConfirmationViewMyDayContextMap(@NotNull String str, @NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, @NotNull String str2, @NotNull String str3, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData) {
        Intrinsics.checkNotNullParameter(str, "productString");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        this.productString = str;
        this.flowType = flowType;
        this.oneSourceId = str2;
        this.searchWindow = str3;
        this.searchData = mAAnalyticsSearchData;
    }

    public static /* synthetic */ OrionPamPaymentConfirmationViewMyDayContextMap copy$default(OrionPamPaymentConfirmationViewMyDayContextMap orionPamPaymentConfirmationViewMyDayContextMap, String str, GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, String str2, String str3, MAAnalyticsSearchData mAAnalyticsSearchData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPamPaymentConfirmationViewMyDayContextMap.productString;
        }
        if ((i & 2) != 0) {
            flowType = orionPamPaymentConfirmationViewMyDayContextMap.flowType;
        }
        if ((i & 4) != 0) {
            str2 = orionPamPaymentConfirmationViewMyDayContextMap.oneSourceId;
        }
        if ((i & 8) != 0) {
            str3 = orionPamPaymentConfirmationViewMyDayContextMap.searchWindow;
        }
        if ((i & 16) != 0) {
            mAAnalyticsSearchData = orionPamPaymentConfirmationViewMyDayContextMap.searchData;
        }
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str4 = str2;
        return orionPamPaymentConfirmationViewMyDayContextMap.copy(str, flowType, str4, str3, mAAnalyticsSearchData2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", this.flowType.getLinkCategory()), TuplesKt.to("&&products", this.productString), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("booking.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("flow.name", this.flowType.getFlowName())});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType getFlowType() {
        return this.flowType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final OrionPamPaymentConfirmationViewMyDayContextMap copy(@NotNull String productString, @NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, @NotNull String oneSourceId, @NotNull String searchWindow, @NotNull MAAnalyticsSearchData searchData) {
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        return new OrionPamPaymentConfirmationViewMyDayContextMap(productString, flowType, oneSourceId, searchWindow, searchData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentConfirmationViewMyDayContextMap)) {
            return false;
        }
        OrionPamPaymentConfirmationViewMyDayContextMap orionPamPaymentConfirmationViewMyDayContextMap = (OrionPamPaymentConfirmationViewMyDayContextMap) other;
        return Intrinsics.areEqual(this.productString, orionPamPaymentConfirmationViewMyDayContextMap.productString) && this.flowType == orionPamPaymentConfirmationViewMyDayContextMap.flowType && Intrinsics.areEqual(this.oneSourceId, orionPamPaymentConfirmationViewMyDayContextMap.oneSourceId) && Intrinsics.areEqual(this.searchWindow, orionPamPaymentConfirmationViewMyDayContextMap.searchWindow) && Intrinsics.areEqual(this.searchData, orionPamPaymentConfirmationViewMyDayContextMap.searchData);
    }

    @NotNull
    public final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType getFlowType() {
        return this.flowType;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    public int hashCode() {
        return (((((((this.productString.hashCode() * 31) + this.flowType.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchData.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentConfirmationViewMyDayContextMap(productString=" + this.productString + ", flowType=" + this.flowType + ", oneSourceId=" + this.oneSourceId + ", searchWindow=" + this.searchWindow + ", searchData=" + this.searchData + ")";
    }
}
