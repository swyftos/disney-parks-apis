package com.amazonaws.auth;

import com.amazonaws.Request;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface Signer {
    void sign(Request<?> request, AWSCredentials aWSCredentials);
}
