package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import android.text.TextUtils;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CloseHybridAction implements HybridAction {

    public class CloseHybridData {
        boolean isTopHybridView;

        public CloseHybridData() {
        }

        public boolean isTopView() {
            return this.isTopHybridView;
        }

        public void setTopView(boolean z) {
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CloseHybridData closeHybridData = (CloseHybridData) new Gson().fromJson(str, CloseHybridData.class);
        if (hybridListener == null || closeHybridData == null) {
            return;
        }
        hybridListener.closeActivity(closeHybridData.isTopHybridView);
    }
}
