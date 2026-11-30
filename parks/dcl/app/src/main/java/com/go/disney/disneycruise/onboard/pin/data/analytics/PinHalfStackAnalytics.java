package com.go.disney.disneycruise.onboard.pin.data.analytics;

import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinHalfStackAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinHalfStackAnalytics;", "", "dclOnBoardAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "track", "", "mobileAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "(Lcom/go/disney/disneycruise/common/model/Analytics;)Lkotlin/Unit;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PinHalfStackAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalytics;

    @Inject
    public PinHalfStackAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalytics) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalytics, "dclOnBoardAnalytics");
        this.dclOnBoardAnalytics = dclOnBoardAnalytics;
    }

    public final Unit track(Analytics mobileAnalytics) {
        String value;
        if (mobileAnalytics == null || (value = mobileAnalytics.getValue()) == null) {
            return null;
        }
        this.dclOnBoardAnalytics.newAnalytics().addContextData(mobileAnalytics.getData()).trackAction(value);
        return Unit.INSTANCE;
    }
}
