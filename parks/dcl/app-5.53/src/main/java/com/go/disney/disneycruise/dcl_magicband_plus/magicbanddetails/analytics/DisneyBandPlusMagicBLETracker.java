package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyBandPlusMagicBLETracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J&\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/DisneyBandPlusMagicBLETracker;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "logPermissionAcceptedFromDisneyBandPlus", "", "logPermissionRejectedFromDisneyBandPlus", "logStandardEvent", "module", "", "extraAttrs", "", "logCustomEvent", "message", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DisneyBandPlusMagicBLETracker {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public DisneyBandPlusMagicBLETracker(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void logPermissionAcceptedFromDisneyBandPlus() {
        logStandardEvent("Permission_Accepted", MapsKt.mapOf(TuplesKt.to("didUserAcceptBLEFlow", "true")));
        logCustomEvent("User accepted BT permissions from DisneyBand+ screen");
    }

    public final void logPermissionRejectedFromDisneyBandPlus() {
        logStandardEvent("Permission_Rejected", MapsKt.mapOf(TuplesKt.to("didUserAcceptBLEFlow", "false")));
        logCustomEvent("User rejected BT permissions from DisneyBand+ screen");
    }

    private final void logStandardEvent(String module, Map<String, String> extraAttrs) {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("eventTypeName", module), TuplesKt.to("module", module), TuplesKt.to("eventTimestamp", String.valueOf(System.currentTimeMillis())), TuplesKt.to("source", "DisneyBandPlus")});
        mapMutableMapOf.putAll(extraAttrs);
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", "Mobile_MagicBLE." + module, mapMutableMapOf);
    }

    private final void logCustomEvent(String message) {
        this.appMetricsHelper.recordCustomEvent("MagicBLE_DCL", "MagicBLE.HandleMagicBLEFlow.MagicBLE_DCL", MapsKt.mapOf(new Pair[]{TuplesKt.to("message", message), TuplesKt.to("module", "HandleMagicBLEFlow"), TuplesKt.to("eventTypeName", "MagicBLE_DCL"), TuplesKt.to("eventTimestamp", String.valueOf(System.currentTimeMillis())), TuplesKt.to("source", "DisneyBandPlus")}));
    }
}
