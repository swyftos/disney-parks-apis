package com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public interface AuthenticationHandler {
    void authenticationChallenge(ChallengeContinuation challengeContinuation);

    void getAuthenticationDetails(AuthenticationContinuation authenticationContinuation, String str);

    void getMFACode(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation);

    void onFailure(Exception exc);

    void onSuccess(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice);
}
