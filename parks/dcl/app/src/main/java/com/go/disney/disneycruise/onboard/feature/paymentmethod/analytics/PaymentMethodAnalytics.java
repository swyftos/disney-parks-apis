package com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentMethodAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentMethodAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackAction", "", "analytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "trackState", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentMethodAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public PaymentMethodAnalytics(DclOnBoardAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    public final void trackAction(Analytics analytics) {
        if (analytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData(analytics.getData());
            String value = analytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackAction(value);
        }
    }

    public final void trackState(Analytics analytics) {
        if (analytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData(analytics.getData());
            String value = analytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackState(value);
        }
    }
}
