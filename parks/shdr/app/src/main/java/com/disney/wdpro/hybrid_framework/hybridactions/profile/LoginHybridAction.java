package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.support.exception.ExceptionHandler;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LoginHybridAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        String string;
        try {
            string = new JSONObject(str).getString("businessCode");
        } catch (Exception e) {
            ExceptionHandler.normal(e);
            string = "API_GW";
        }
        if (HybridLoginManager.INSTANCE.isLogoutReminderShow()) {
            return;
        }
        hybridListener.navigateToLoginPageWithBusinessCode(str, string);
        hybridListener.addToFunctions("login", callBackFunction);
    }
}
