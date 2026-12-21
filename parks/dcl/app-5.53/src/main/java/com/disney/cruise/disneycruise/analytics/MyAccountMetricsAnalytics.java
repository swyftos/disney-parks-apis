package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AppMetricsBuilder;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountMetricsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ%\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "trackLinkReservationState", "", "trailName", "", "trackLinkReservationAction", "trackProfileState", "folioAvailable", "", "trackProfileEditNameAction", "trackProfileNameChangeAction", "trackProfileEditPermissionPinsAction", "trackProfileTapMyFolioAction", "Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "trackEditNameState", "trackPreferenceCenterTapAction", "recordLoginFailedEvent", "description", "isMinor", "stateroom", "", "(Ljava/lang/String;ZLjava/lang/Long;)V", "recordHandledException", "e", "Ljava/lang/Exception;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MyAccountMetricsAnalytics {
    private final OnBoardMetricsAnalyticsHelper helper;

    @Inject
    public MyAccountMetricsAnalytics(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "helper");
        this.helper = onBoardMetricsAnalyticsHelper;
    }

    public final void trackLinkReservationState(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("tools/account/linkreservation").sendBreadcrumb(trailName);
    }

    public final void trackLinkReservationAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.ACCOUNT_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "ACCOUNT_LINK_CATEGORY_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction("Proceed").sendBreadcrumb(trailName);
    }

    public final void trackProfileState(String trailName, boolean folioAvailable) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("tools/account/profile").sendBreadcrumb(trailName);
    }

    public final void trackProfileEditNameAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction("EditName").sendBreadcrumb(trailName);
    }

    public final void trackProfileNameChangeAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction("NameChange").sendBreadcrumb(trailName);
    }

    public final void trackProfileEditPermissionPinsAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction("EditPermissionPins").sendBreadcrumb(trailName);
    }

    public final AppMetricsBuilder trackProfileTapMyFolioAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "PROFILE_CONTEXT");
        return appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction("MyFolio");
    }

    public final void trackEditNameState(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("tools/account/profile/editname").sendBreadcrumb(trailName);
    }

    public final void trackPreferenceCenterTapAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction("CommunicationPreferences").sendBreadcrumb(trailName);
    }

    public final void recordLoginFailedEvent(String description, boolean isMinor, Long stateroom) {
        String string;
        Intrinsics.checkNotNullParameter(description, "description");
        HashMap map = new HashMap();
        map.put("description", description);
        if (stateroom == null || (string = stateroom.toString()) == null) {
            string = "notAvailable";
        }
        map.put("stateroom", string);
        map.put("isMinor", Boolean.valueOf(isMinor));
        this.helper.recordCustomEvent("AccountActivity", "authentication.onboard.error", map);
    }

    public final void recordHandledException(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.helper.recordHandledException(e);
    }
}
