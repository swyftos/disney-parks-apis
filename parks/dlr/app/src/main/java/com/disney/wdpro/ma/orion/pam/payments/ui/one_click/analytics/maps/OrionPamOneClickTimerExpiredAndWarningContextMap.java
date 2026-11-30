package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.maps;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/maps/OrionPamOneClickTimerExpiredAndWarningContextMap;", "", "flow", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "productString", "", "eventsString", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "oneSourceId", "message", "searchWindow", "searchTime", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickTimerExpiredAndWarningContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String eventsString;

    @NotNull
    private final OrionPamPaymentAnalyticsConstants.FlowType flow;

    @NotNull
    private final String message;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String productString;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionPamPaymentAnalyticsConstants.FlowType.values().length];
            try {
                iArr[OrionPamPaymentAnalyticsConstants.FlowType.PAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPamPaymentAnalyticsConstants.FlowType.ULTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionPamOneClickTimerExpiredAndWarningContextMap(@NotNull OrionPamPaymentAnalyticsConstants.FlowType flowType, @NotNull String str, @NotNull String str2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(flowType, "flow");
        Intrinsics.checkNotNullParameter(str, "productString");
        Intrinsics.checkNotNullParameter(str2, "eventsString");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str3, "oneSourceId");
        Intrinsics.checkNotNullParameter(str4, "message");
        Intrinsics.checkNotNullParameter(str5, "searchWindow");
        Intrinsics.checkNotNullParameter(str6, "searchTime");
        this.flow = flowType;
        this.productString = str;
        this.eventsString = str2;
        this.searchData = mAAnalyticsSearchData;
        this.oneSourceId = str3;
        this.message = str4;
        this.searchWindow = str5;
        this.searchTime = str6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> build() throws NoWhenBranchMatchedException {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$0[this.flow.ordinal()];
        if (i == 1) {
            str = OrionPamPaymentAnalyticsConstants.FLOW_NAME_PAM_PURCHASE_VALUE;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = OrionPamPaymentAnalyticsConstants.FLOW_NAME_WARRIOR_PURCHASE_VALUE;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", this.flow.getLinkCategory()), TuplesKt.to(OrionPamPaymentAnalyticsConstants.ALERT_TITLE_KEY, OrionPamPaymentAnalyticsConstants.ALERT_TITLE_VALUE), TuplesKt.to(OrionPamPaymentAnalyticsConstants.ALERT_MESSAGE_KEY, OrionPamPaymentAnalyticsConstants.TIMER_WARNING_MESSAGE_VALUE), TuplesKt.to(OrionPamPaymentAnalyticsConstants.KEY_CONFLICT_MESSAGE, this.message), TuplesKt.to(OrionPamPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, this.oneSourceId), TuplesKt.to(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, this.productString), TuplesKt.to(OrionPamPaymentAnalyticsConstants.SEARCH_WINDOW_DAYS_KEY, this.searchData.getSearchWindowDays()), TuplesKt.to(OrionPamPaymentAnalyticsConstants.SEARCH_DATE_KEY, this.searchData.getSearchDate()), TuplesKt.to(OrionPamPaymentAnalyticsConstants.SEARCH_WINDOW_KEY, this.searchWindow), TuplesKt.to(OrionPamPaymentAnalyticsConstants.SEARCH_TIME_KEY, this.searchTime), TuplesKt.to(OrionPamPaymentAnalyticsConstants.FLOW_NAME_KEY, str)});
        if (this.eventsString.length() > 0) {
            mapMutableMapOf.put(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, this.eventsString);
        }
        return mapMutableMapOf;
    }
}
