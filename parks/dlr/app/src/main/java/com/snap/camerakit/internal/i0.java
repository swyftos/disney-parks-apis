package com.snap.camerakit.internal;

import android.net.http.X509TrustManagerExtensions;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class i0 {
    public static z9 a(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            return new z9(x509TrustManager, x509TrustManagerExtensions);
        }
        return null;
    }
}
