package com.disney.wdpro.hybrid_framework.hybridactions.zootopia;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.zootopia.GetTrackLocationInfoResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/zootopia/GetTrackLocationInfoAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetTrackLocationInfoAction implements HybridAction {
    private final AnalyticsHelper analyticsHelper;

    public GetTrackLocationInfoAction(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        Map mapRefreshDefaultContext = this.analyticsHelper.refreshDefaultContext();
        if (function != null) {
            Gson gson = new Gson();
            GetTrackLocationInfoResponse getTrackLocationInfoResponse = new GetTrackLocationInfoResponse(null, null, null, null, 15, null);
            String str = (String) mapRefreshDefaultContext.get("is_in_property");
            if (str == null) {
                str = "";
            }
            getTrackLocationInfoResponse.set_in_property(str);
            String str2 = (String) mapRefreshDefaultContext.get("is_in_park");
            if (str2 == null) {
                str2 = "";
            }
            getTrackLocationInfoResponse.set_in_park(str2);
            String str3 = (String) mapRefreshDefaultContext.get("is_in_disneytown");
            if (str3 == null) {
                str3 = "";
            }
            getTrackLocationInfoResponse.set_in_disneytown(str3);
            String str4 = (String) mapRefreshDefaultContext.get("is_in_hotel");
            getTrackLocationInfoResponse.set_in_hotel(str4 != null ? str4 : "");
            Unit unit = Unit.INSTANCE;
            function.onCallBack(gson.toJson(getTrackLocationInfoResponse));
        }
    }
}
