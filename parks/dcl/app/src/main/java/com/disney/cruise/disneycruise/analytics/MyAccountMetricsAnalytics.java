package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsBuilder;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountMetricsAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ%\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "trackLinkReservationState", "", "trailName", "", "trackLinkReservationAction", "trackProfileState", "folioAvailable", "", "trackProfileEditNameAction", "trackProfileNameChangeAction", "trackProfileEditPermissionPinsAction", "trackProfileTapMyFolioAction", "Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "trackEditNameState", "trackPreferenceCenterTapAction", "recordLoginFailedEvent", "description", OnBoardMetricsAnalyticsConstants.MY_ACCOUNT_IS_MINOR, "stateroom", "", "(Ljava/lang/String;ZLjava/lang/Long;)V", "recordHandledException", "e", "Ljava/lang/Exception;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyAccountMetricsAnalytics {
    private final OnBoardMetricsAnalyticsHelper helper;

    @Inject
    public MyAccountMetricsAnalytics(OnBoardMetricsAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    public final void trackLinkReservationState(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState(OnBoardMetricsAnalyticsConstants.LINK_RESERVATION_STATE).sendBreadcrumb(trailName);
    }

    public final void trackLinkReservationAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> ACCOUNT_LINK_CATEGORY_CONTEXT = OnBoardMetricsAnalyticsConstants.ACCOUNT_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(ACCOUNT_LINK_CATEGORY_CONTEXT, "ACCOUNT_LINK_CATEGORY_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(ACCOUNT_LINK_CATEGORY_CONTEXT).setBreadcrumbAction("Proceed").sendBreadcrumb(trailName);
    }

    public final void trackProfileState(String trailName, boolean folioAvailable) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("tools/account/profile").sendBreadcrumb(trailName);
    }

    public final void trackProfileEditNameAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> PROFILE_CONTEXT = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(PROFILE_CONTEXT, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(PROFILE_CONTEXT).setBreadcrumbAction("EditName").sendBreadcrumb(trailName);
    }

    public final void trackProfileNameChangeAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> PROFILE_CONTEXT = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(PROFILE_CONTEXT, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(PROFILE_CONTEXT).setBreadcrumbAction("NameChange").sendBreadcrumb(trailName);
    }

    public final void trackProfileEditPermissionPinsAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> PROFILE_CONTEXT = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(PROFILE_CONTEXT, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(PROFILE_CONTEXT).setBreadcrumbAction("EditPermissionPins").sendBreadcrumb(trailName);
    }

    public final AppMetricsBuilder trackProfileTapMyFolioAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> PROFILE_CONTEXT = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(PROFILE_CONTEXT, "PROFILE_CONTEXT");
        return appMetricsBuilderNewAnalytics.addToBreadcrumb(PROFILE_CONTEXT).setBreadcrumbAction("MyFolio");
    }

    public final void trackEditNameState(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("tools/account/profile/editname").sendBreadcrumb(trailName);
    }

    public final void trackPreferenceCenterTapAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> PROFILE_CONTEXT = OnBoardMetricsAnalyticsConstants.PROFILE_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(PROFILE_CONTEXT, "PROFILE_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(PROFILE_CONTEXT).setBreadcrumbAction("CommunicationPreferences").sendBreadcrumb(trailName);
    }

    public final void recordLoginFailedEvent(String description, boolean isMinor, Long stateroom) {
        String string;
        Intrinsics.checkNotNullParameter(description, "description");
        HashMap map = new HashMap();
        map.put("description", description);
        if (stateroom == null || (string = stateroom.toString()) == null) {
            string = OnBoardMetricsAnalyticsConstants.MY_ACCOUNT_STATEROOM_NOT_AVAILABLE;
        }
        map.put("stateroom", string);
        map.put(OnBoardMetricsAnalyticsConstants.MY_ACCOUNT_IS_MINOR, Boolean.valueOf(isMinor));
        this.helper.recordCustomEvent("AccountActivity", OnBoardMetricsAnalyticsConstants.ACCOUNT_ACTIVITY_EVENT_NAME, map);
    }

    public final void recordHandledException(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.helper.recordHandledException(e);
    }
}
