package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.sdui.analytics.GenericServiceDrivenAnalytics;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Template415Analytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ-\u0010\u0012\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/Template415Analytics;", "Lcom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalytics;", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "template415", "", "trackAnalytics", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "action", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "", "value", "", Guest.DATA, "trackState", "(Ljava/lang/String;Ljava/util/Map;)V", "trackAction", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTemplate415Analytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template415Analytics.kt\ncom/disney/cruise/disneycruise/analytics/Template415Analytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class Template415Analytics implements GenericServiceDrivenAnalytics {
    private final DclOnBoardAnalyticsHelper analyticsHelper;

    @Inject
    public Template415Analytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "analyticsHelper");
        this.analyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackAnalytics(Template415 template415) {
        Intrinsics.checkNotNullParameter(template415, "template415");
        String type = template415.getType();
        if (Intrinsics.areEqual(type, "trackState")) {
            trackState(template415.getValue(), template415.getData());
        } else if (Intrinsics.areEqual(type, "trackAction")) {
            trackAction(template415.getValue(), template415.getData());
        }
    }

    public final void trackAnalytics(ActionEvent action) {
        String analyticsAction;
        Intrinsics.checkNotNullParameter(action, "action");
        String analyticsType = action.getAnalyticsType();
        if (Intrinsics.areEqual(analyticsType, "trackState")) {
            String analyticsAction2 = action.getAnalyticsAction();
            if (analyticsAction2 != null) {
                trackState(analyticsAction2, action.getAnalyticsParams());
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(analyticsType, "trackAction") || (analyticsAction = action.getAnalyticsAction()) == null) {
            return;
        }
        trackAction(analyticsAction, action.getAnalyticsParams());
    }

    public final void trackState(String value, Map<String, String> data) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.analyticsHelper.newAnalytics();
        if (data != null) {
            analyticsBuilderNewAnalytics.addContextData(data);
        }
        if (value != null) {
            analyticsBuilderNewAnalytics.trackState(value);
        }
    }

    public final void trackAction(String value, Map<String, String> data) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.analyticsHelper.newAnalytics();
        if (data != null) {
            analyticsBuilderNewAnalytics.addContextData(data);
        }
        if (value != null) {
            analyticsBuilderNewAnalytics.trackAction(value);
        }
    }
}
