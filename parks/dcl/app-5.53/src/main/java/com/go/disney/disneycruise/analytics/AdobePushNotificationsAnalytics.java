package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdobePushNotificationsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/analytics/AdobePushNotificationsAnalytics;", "", "adobeAnalyticsHelper", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;)V", "trackMobileEventKeyReceivedAction", "", "mobileEventKey", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AdobePushNotificationsAnalytics {
    private final AdobeAnalyticsHelper adobeAnalyticsHelper;

    @Inject
    public AdobePushNotificationsAnalytics(AdobeAnalyticsHelper adobeAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(adobeAnalyticsHelper, "adobeAnalyticsHelper");
        this.adobeAnalyticsHelper = adobeAnalyticsHelper;
    }

    public final void trackMobileEventKeyReceivedAction(String mobileEventKey) {
        Intrinsics.checkNotNullParameter(mobileEventKey, "mobileEventKey");
        this.adobeAnalyticsHelper.newAnalytics().trackAction(mobileEventKey);
    }
}
