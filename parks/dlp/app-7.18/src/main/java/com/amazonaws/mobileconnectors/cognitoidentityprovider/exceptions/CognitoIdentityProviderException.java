package com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions;

import com.amazonaws.AmazonClientException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class CognitoIdentityProviderException extends AmazonClientException {
    private static final long serialVersionUID = 8038301061230088279L;

    public CognitoIdentityProviderException(String str, Throwable th) {
        super(str, th);
    }

    public CognitoIdentityProviderException(String str) {
        super(str);
    }
}
