package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ProgressHybridAction implements HybridAction {

    class ProgressMessage {
        String message;
        boolean show;

        ProgressMessage() {
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        ProgressMessage progressMessage = (ProgressMessage) new Gson().fromJson(str, ProgressMessage.class);
        if (hybridListener.getHybridActivity() instanceof HybridWebViewActivity) {
            if (progressMessage.show) {
                ((HybridWebViewActivity) hybridListener.getHybridActivity()).showProgress(progressMessage.message);
            } else {
                ((HybridWebViewActivity) hybridListener.getHybridActivity()).hideProgress();
            }
        }
    }
}
