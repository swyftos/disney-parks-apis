package com.snap.camerakit.internal;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ml2 implements X509TrustManager {
    public final et4 a = new et4(new mb2());

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        vc0.j(x509CertificateArr, "chain");
        vc0.j(str, "authType");
        ((X509TrustManager) this.a.getValue()).checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        vc0.j(x509CertificateArr, "chain");
        vc0.j(str, "authType");
        ((X509TrustManager) this.a.getValue()).checkServerTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] acceptedIssuers = ((X509TrustManager) this.a.getValue()).getAcceptedIssuers();
        vc0.i(acceptedIssuers, "trustManager.acceptedIssuers");
        return acceptedIssuers;
    }
}
