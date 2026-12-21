package com.go.disney.disneycruise.onboard.childpermission.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001J&\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rJ&\u0010\u000e\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "", "analyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackAnalytics", "", WebConstants.ANY_URL, "trackState", "value", "", "data", "", "trackAction", "contextData", "", "key", "keyValue", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionAnalytics.kt\ncom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class ChildPermissionAnalytics {
    private final DclOnBoardAnalyticsHelper analyticsHelper;

    @Inject
    public ChildPermissionAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "analyticsHelper");
        this.analyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public final void trackAnalytics(Object any) {
        String analyticsAction;
        Intrinsics.checkNotNullParameter(any, WebConstants.ANY_URL);
        if (any instanceof Analytics) {
            Analytics analytics = (Analytics) any;
            String type = analytics.getType();
            if (Intrinsics.areEqual(type, "trackState")) {
                trackState(analytics.getValue(), analytics.getData());
                return;
            } else {
                if (Intrinsics.areEqual(type, "trackAction")) {
                    trackAction(analytics.getValue(), analytics.getData());
                    return;
                }
                return;
            }
        }
        if (any instanceof ActionEvent) {
            ActionEvent actionEvent = (ActionEvent) any;
            String analyticsType = actionEvent.getAnalyticsType();
            if (Intrinsics.areEqual(analyticsType, "trackState")) {
                String analyticsAction2 = actionEvent.getAnalyticsAction();
                if (analyticsAction2 != null) {
                    trackState(analyticsAction2, actionEvent.getAnalyticsParams());
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(analyticsType, "trackAction") || (analyticsAction = actionEvent.getAnalyticsAction()) == null) {
                return;
            }
            trackAction(analyticsAction, actionEvent.getAnalyticsParams());
        }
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

    public final Map<String, String> contextData(String key, String keyValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(keyValue, "keyValue");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(key, keyValue);
        return linkedHashMap;
    }
}
