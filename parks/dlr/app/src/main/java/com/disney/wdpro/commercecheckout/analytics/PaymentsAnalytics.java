package com.disney.wdpro.commercecheckout.analytics;

import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/analytics/PaymentsAnalytics;", "", "onPaymentsAnalyticsEvent", "", "paymentsAnalyticsEvent", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentsAnalytics {
    void onPaymentsAnalyticsEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent);
}
