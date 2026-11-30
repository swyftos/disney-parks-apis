package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.response.RefreshTokenResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.google.gson.Gson;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RefreshTokenHybridAction implements HybridAction {
    private static final String TOKEN_TYPE_GUEST = "guest";
    private AuthenticationManager authenticationManager;
    private HybridWebViewManager hybridWebViewManager;

    class TokenRequest {
        String tokenType;

        TokenRequest() {
        }
    }

    @Inject
    public RefreshTokenHybridAction(AuthenticationManager authenticationManager, HybridWebViewManager hybridWebViewManager) {
        this.authenticationManager = authenticationManager;
        this.hybridWebViewManager = hybridWebViewManager;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        TokenRequest tokenRequest = (TokenRequest) new Gson().fromJson(str, TokenRequest.class);
        hybridListener.addToFunctions(HybridActionConstants.ACTION_REFRESH_TOKEN, callBackFunction);
        if (TOKEN_TYPE_GUEST.equals(tokenRequest.tokenType)) {
            if (this.authenticationManager.isUserAuthenticated()) {
                this.authenticationManager.invalidateAuthToken("com.disney.wdpro.android.mdx.guest");
                this.hybridWebViewManager.getTokens(this.authenticationManager.getUserSwid());
            } else {
                RefreshTokenResponse refreshTokenResponse = new RefreshTokenResponse();
                refreshTokenResponse.setResultCode(1001);
                callBackFunction.onCallBack(new Gson().toJson(refreshTokenResponse));
            }
        }
    }
}
