package com.go.disney.disneycruise.onboard.analytics;

import com.go.disney.disneycruise.app.ShipNetworkErrorAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OnboardShipSelectionAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J \u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/analytics/OnboardShipSelectionAnalytics;", "Lcom/go/disney/disneycruise/app/ShipNetworkErrorAnalytics;", "onboardAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackWrongShipNetworkScreen", "", "title", "", "message", "connectedShipName", "trackChangeShipNetworkTap", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardShipSelectionAnalytics implements ShipNetworkErrorAnalytics {
    private static final String DISNEY_PREFIX = "Disney";
    private DclOnBoardAnalyticsHelper onboardAnalytics;

    @Inject
    public OnboardShipSelectionAnalytics(DclOnBoardAnalyticsHelper onboardAnalytics) {
        Intrinsics.checkNotNullParameter(onboardAnalytics, "onboardAnalytics");
        this.onboardAnalytics = onboardAnalytics;
    }

    @Override // com.go.disney.disneycruise.app.ShipNetworkErrorAnalytics
    public void trackWrongShipNetworkScreen(String title, String message, String connectedShipName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(connectedShipName, "connectedShipName");
        this.onboardAnalytics.newAnalytics().addContextData("alert.title", title).addContextData("alert.message", message).addContextData(AnalyticsConstants.PAGE_VARIANT, StringsKt.trim((CharSequence) StringsKt.replace$default(connectedShipName, "Disney", "", false, 4, (Object) null)).toString()).trackState(AnalyticsConstants.SHIP_WIFI_ERROR_SCREEN_STATE);
    }

    @Override // com.go.disney.disneycruise.app.ShipNetworkErrorAnalytics
    public void trackChangeShipNetworkTap(String title, String message, String connectedShipName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(connectedShipName, "connectedShipName");
        this.onboardAnalytics.newAnalytics().addContextData("alert.title", title).addContextData("alert.message", message).addContextData(AnalyticsConstants.PAGE_VARIANT, StringsKt.trim((CharSequence) StringsKt.replace$default(connectedShipName, "Disney", "", false, 4, (Object) null)).toString()).trackAction(AnalyticsConstants.SHIP_WIFI_ERROR_SCREEN_TAP_ACTION);
    }
}
