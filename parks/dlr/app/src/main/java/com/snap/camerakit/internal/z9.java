package com.snap.camerakit.internal;

import android.net.http.X509TrustManagerExtensions;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z9 extends ah1 {
    public final X509TrustManager a;
    public final X509TrustManagerExtensions b;

    public z9(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.a = x509TrustManager;
        this.b = x509TrustManagerExtensions;
    }

    @Override // com.snap.camerakit.internal.ah1
    public final List a(String str, List list) throws SSLPeerUnverifiedException {
        vc0.j(list, "chain");
        vc0.j(str, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.b.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), Constants.RSA_ALGORITHM, str);
            vc0.i(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z9) && ((z9) obj).a == this.a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }
}
