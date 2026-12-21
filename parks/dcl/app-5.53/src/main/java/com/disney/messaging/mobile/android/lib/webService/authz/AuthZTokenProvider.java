package com.disney.messaging.mobile.android.lib.webService.authz;

import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.messaging.mobile.android.lib.hook.UmConfigurationHolder;
import com.disney.messaging.mobile.android.lib.model.Token;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.util.ResponseUtils;
import com.disney.messaging.mobile.android.lib.webService.TokenProvider;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthZTokenProvider implements TokenProvider {
    private AuthZWebServiceFactory authZWebServiceFactory;
    private CurrentTokenHolder currentTokenHolder;

    public AuthZTokenProvider(AuthZWebServiceFactory authZWebServiceFactory, CurrentTokenHolder currentTokenHolder) {
        this.authZWebServiceFactory = authZWebServiceFactory;
        this.currentTokenHolder = currentTokenHolder;
    }

    @Override // com.disney.messaging.mobile.android.lib.webService.TokenProvider
    public Token getToken() {
        if (!this.currentTokenHolder.isCurrentTokenValid()) {
            this.currentTokenHolder.updateCurrentToken(getNewToken());
        }
        return this.currentTokenHolder.getCurrentToken();
    }

    private Token getNewToken() {
        Response responseExecute;
        UmConfiguration umConfigurationProvider = UmConfigurationHolder.getUmConfigurationProvider();
        try {
            responseExecute = this.authZWebServiceFactory.getAuthZWebService().getNewToken("client_credentials", "RETURN_ALL_CLIENT_SCOPES", umConfigurationProvider.getAuthzClientid(), umConfigurationProvider.getAuthzClientSecret()).execute();
        } catch (Exception e) {
            ResponseUtils.handleException(e);
            responseExecute = null;
        }
        if (responseExecute.code() != 200) {
            throw new UmError("Got unexpected " + responseExecute.code() + " message from AuthZ");
        }
        return (Token) responseExecute.body();
    }
}
