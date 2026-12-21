package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfirmationScreenAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\r\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tJ\r\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/ConfirmationScreenAnalytics;", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "trackAppInfoCtaAction", "", "linkCategory", "", "(Ljava/lang/String;)Lkotlin/Unit;", "trackConnectingScreenState", "()Lkotlin/Unit;", "trackConnectedConfirmationState", "shipName", "trackConnectedNotOnboardState", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ConfirmationScreenAnalytics {
    private final AtHomeAnalytics atHomeAnalytics;

    @Inject
    public ConfirmationScreenAnalytics(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final Unit trackAppInfoCtaAction(String linkCategory) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData("link.category=", linkCategory)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction("OnboardWifi_Connect_Info_Click");
        return Unit.INSTANCE;
    }

    public final Unit trackConnectingScreenState() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage").addContextData("entity.type", "ConnectingToWifi");
        if (analyticsBuilderAddContextData == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackState("invoyage/tools/onboardwifi/connecting");
        return Unit.INSTANCE;
    }

    public final void trackConnectedConfirmationState(String shipName) {
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        String string = StringsKt.trim(StringsKt.replace$default(shipName, "Disney", "", false, 4, (Object) null)).toString();
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "In-Voyage").addContextData(AnalyticsConstants.CONNECT_WIFI_SELF_SERVICE_COMPLETED).addContextData(AnalyticsConstants.CONNECT_WIFI_SELF_SERVICE_TYPE);
        if (string.length() > 0) {
            analyticsBuilderAddContextData.addContextData("page.variant", string);
        }
        analyticsBuilderAddContextData.trackState("invoyage/tools/onboardwifi/connectconfirmation");
    }

    public final Unit trackConnectedNotOnboardState() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage").addContextData("entity.type", "ConnectedNotOnboard");
        if (analyticsBuilderAddContextData == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackState("invoyage/tools/onboardwifi/connectedconfirmation/notonboard");
        return Unit.INSTANCE;
    }
}
