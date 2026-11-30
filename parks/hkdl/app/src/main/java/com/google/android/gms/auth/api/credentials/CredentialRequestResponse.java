package com.google.android.gms.auth.api.credentials;

import com.google.android.gms.common.api.Response;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated
public class CredentialRequestResponse extends Response<CredentialRequestResult> {
    public Credential getCredential() {
        return getResult().getCredential();
    }
}
