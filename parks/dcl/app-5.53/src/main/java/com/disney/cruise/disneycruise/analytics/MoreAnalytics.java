package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/MoreAnalytics;", "", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "helper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "", "trackMoreTapChatCtaAction", "()V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "trackMoreState", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "analytics", "trackMoreActions", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MoreAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public MoreAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "helper");
        this.helper = dclOnBoardAnalyticsHelper;
    }

    public final void trackMoreTapChatCtaAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.MORE_CONTEXT).trackAction("Chat");
    }

    public final void trackMoreState(Template415 stateAnalytics) {
        Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData("entity.type", "My Stuff").addContextData(stateAnalytics.getData());
        String value = stateAnalytics.getValue();
        if (value == null) {
            value = "";
        }
        analyticsBuilderAddContextData.trackState(value);
    }

    public final void trackMoreActions(Template415 analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData(analytics.getData());
        String value = analytics.getValue();
        if (value == null) {
            value = "";
        }
        analyticsBuilderAddContextData.trackAction(value);
    }
}
