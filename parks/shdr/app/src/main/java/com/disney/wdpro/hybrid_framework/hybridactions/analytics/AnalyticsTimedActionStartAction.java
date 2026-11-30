package com.disney.wdpro.hybrid_framework.hybridactions.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.analytics.AnalyticsTimedActionStartModel;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnalyticsTimedActionStartAction implements HybridAction {
    private AnalyticsHelper analyticsHelper;

    public AnalyticsTimedActionStartAction(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        AnalyticsTimedActionStartModel analyticsTimedActionStartModel = (AnalyticsTimedActionStartModel) new Gson().fromJson(str, AnalyticsTimedActionStartModel.class);
        Preconditions.checkNotNull(analyticsTimedActionStartModel.getAnalyticsContext(), "analyticsContext cannot be null");
        Preconditions.checkNotNull(analyticsTimedActionStartModel.getAction(), "Action cannot be null");
        this.analyticsHelper.trackTimedActionStart(analyticsTimedActionStartModel.getAction(), analyticsTimedActionStartModel.getAnalyticsContext());
        callBackFunction.onCallBack(new Gson().toJson(HybridResponse.constructDefaultSuccessResponse()));
    }
}
