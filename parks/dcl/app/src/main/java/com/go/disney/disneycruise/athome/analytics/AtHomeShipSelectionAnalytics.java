package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AtHomeShipSelectionAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "trackShipSelectionScreen", "", "trackShipSelected", "shipName", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtHomeShipSelectionAnalytics {
    public static final int $stable = 8;
    private AtHomeAnalytics atHomeAnalytics;

    @Inject
    public AtHomeShipSelectionAnalytics(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final void trackShipSelectionScreen() {
        this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage").addContextData(AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).addContextData("Selfservice.type", "ConnectToWifi").trackState(AnalyticsConstants.SHIP_WIFI_SELECTION_STATE);
    }

    public final void trackShipSelected(String shipName) {
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        String string = StringsKt.trim((CharSequence) StringsKt.replace$default(shipName, ConfigValueConstants.AFFILIATE_ID_DEFAULT, "", false, 4, (Object) null)).toString();
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        String str = String.format(AnalyticsConstants.SHIP_WIFI_CHANGE_NETWORK_TAP_ACTION, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        analyticsBuilderAddContextData.trackAction(str);
    }
}
