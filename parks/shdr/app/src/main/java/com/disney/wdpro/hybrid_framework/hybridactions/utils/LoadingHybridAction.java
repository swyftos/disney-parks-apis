package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LoadingHybridAction implements HybridAction {

    class LoadingMessage {
        String message;
        boolean show;

        LoadingMessage() {
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        LoadingMessage loadingMessage = (LoadingMessage) new Gson().fromJson(str, LoadingMessage.class);
        if (hybridListener instanceof HybridWebViewFragment) {
            if (loadingMessage.show) {
                ((HybridWebViewFragment) hybridListener).showProgressLoader(loadingMessage.message);
            } else {
                ((HybridWebViewFragment) hybridListener).hideProgressLoader();
            }
        }
    }
}
