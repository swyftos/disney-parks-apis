package com.disney.wdpro.media_player_lib.cache.https;

import com.disney.wdpro.support.exception.ExceptionHandler;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CertificateCheckUtils {
    public static final CertificateCheckUtils INSTANCE = new CertificateCheckUtils();

    private CertificateCheckUtils() {
    }

    public static final void checkClientTrusted(X509Certificate[] x509Certificates, String s) {
        Intrinsics.checkNotNullParameter(x509Certificates, "x509Certificates");
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            X509TrustManager x509TrustManager = null;
            trustManagerFactory.init((KeyStore) null);
            Iterator it = ArrayIteratorKt.iterator(trustManagerFactory.getTrustManagers());
            while (it.hasNext()) {
                TrustManager trustManager = (TrustManager) it.next();
                if (trustManager instanceof X509TrustManager) {
                    x509TrustManager = (X509TrustManager) trustManager;
                    break;
                }
            }
            if (x509TrustManager != null) {
                x509TrustManager.checkClientTrusted(x509Certificates, s);
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }
}
