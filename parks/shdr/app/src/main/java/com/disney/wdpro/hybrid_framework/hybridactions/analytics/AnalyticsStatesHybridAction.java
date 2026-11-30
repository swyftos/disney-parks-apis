package com.disney.wdpro.hybrid_framework.hybridactions.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.analytics.AnalyticsStateModel;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnalyticsStatesHybridAction implements HybridAction {
    private AnalyticsHelper analyticsHelper;

    public AnalyticsStatesHybridAction(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        AnalyticsStateModel analyticsStateModel = (AnalyticsStateModel) new Gson().fromJson(str, AnalyticsStateModel.class);
        if (CollectionsUtils.isNullOrEmpty(analyticsStateModel.getContent())) {
            this.analyticsHelper.trackStateWithSTEM(analyticsStateModel.getState(), hybridListener.getHybridActivity().getClass().getSimpleName(), this.analyticsHelper.getDefaultContext());
        } else {
            Map<String, String> content = analyticsStateModel.getContent();
            Map.Entry[] entryArr = new Map.Entry[content.size()];
            int i = 0;
            for (Map.Entry<String, String> entry : content.entrySet()) {
                entryArr[i] = Maps.immutableEntry(entry.getKey(), entry.getValue());
                i++;
            }
            this.analyticsHelper.trackStateWithSTEM(analyticsStateModel.getState(), hybridListener.getHybridActivity().getClass().getSimpleName(), entryArr);
        }
        callBackFunction.onCallBack(new Gson().toJson(HybridResponse.constructDefaultSuccessResponse()));
    }
}
