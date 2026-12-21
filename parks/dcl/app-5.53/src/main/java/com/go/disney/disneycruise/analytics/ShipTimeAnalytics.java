package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipTimeAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/analytics/ShipTimeAnalytics;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackShipServiceErrorState", "", "data", "", "responseCode", "", "isAuthenticated", "", "trackShipDataErrorState", "trackShipDataErrorTimeDifferenceState", "localtimeNow", "shipTimeNow", "isAuthenticatedScreenKey", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ShipTimeAnalytics {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public ShipTimeAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackShipServiceErrorState(String data, int responseCode, boolean isAuthenticated) {
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap map = new HashMap();
        map.put("serviceResponse", data);
        map.put("serviceCodeResponse", Integer.valueOf(responseCode));
        map.put("screenError", isAuthenticatedScreenKey(isAuthenticated));
        this.appMetricsHelper.recordCustomEvent("shipTimeError", "serviceErrorAndroid", map);
    }

    public final void trackShipDataErrorState(String data, boolean isAuthenticated) {
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap map = new HashMap();
        map.put("dataStackError", data);
        map.put("screenError", isAuthenticatedScreenKey(isAuthenticated));
        this.appMetricsHelper.recordCustomEvent("shipTimeError", "dataErrorAndroid", map);
    }

    public final void trackShipDataErrorTimeDifferenceState(String localtimeNow, String shipTimeNow, boolean isAuthenticated) {
        Intrinsics.checkNotNullParameter(localtimeNow, "localtimeNow");
        Intrinsics.checkNotNullParameter(shipTimeNow, "shipTimeNow");
        HashMap map = new HashMap();
        map.put("dataStackError", "Local time time: " + localtimeNow + " shipTime time is: " + shipTimeNow);
        map.put("screenError", isAuthenticatedScreenKey(isAuthenticated));
        this.appMetricsHelper.recordCustomEvent("shipTimeError", "dataErrorAndroid", map);
    }

    private final String isAuthenticatedScreenKey(boolean isAuthenticated) {
        if (isAuthenticated) {
            return "DASHBOARD";
        }
        return "HOME-SCREEN";
    }
}
