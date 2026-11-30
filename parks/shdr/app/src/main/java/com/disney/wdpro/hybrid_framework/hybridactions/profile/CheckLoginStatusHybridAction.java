package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.LoginStatusHybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CheckLoginStatusHybridAction implements HybridAction {
    private AuthenticationManager authenticationManager;

    @Inject
    public CheckLoginStatusHybridAction(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        LoginStatusHybridResponse loginStatusHybridResponse = new LoginStatusHybridResponse();
        loginStatusHybridResponse.setLogin(this.authenticationManager.isUserAuthenticated());
        loginStatusHybridResponse.setResultCode(0);
        callBackFunction.onCallBack(new Gson().toJson(loginStatusHybridResponse));
    }
}
