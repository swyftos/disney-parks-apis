package com.amazonaws.auth;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface AWSIdentityProvider {
    String getToken();

    String refresh();
}
