package com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentContentPageAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentContentPageAnalytics;", "", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackAction", "", "analytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "trackState", "trackFaqScreenDropDownAction", "selectedItemLabel", "", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentContentPageAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public PaymentContentPageAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public final void trackAction(Analytics analytics) {
        if (analytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(analytics.getData());
            String value = analytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackAction(value);
        }
    }

    public final void trackState(Analytics analytics) {
        if (analytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(analytics.getData());
            String value = analytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackState(value);
        }
    }

    public final void trackFaqScreenDropDownAction(String selectedItemLabel) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FAQ_DROP_DOWN_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PAYMENT_FAQ_ACTION + (selectedItemLabel != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(selectedItemLabel) : null));
    }
}
