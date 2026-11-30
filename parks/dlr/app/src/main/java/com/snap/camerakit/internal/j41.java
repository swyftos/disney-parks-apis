package com.snap.camerakit.internal;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class j41 {
    public static qo1 a(SSLSession sSLSession) throws IOException {
        List listM;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        wq3 wq3VarA = wq3.b.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        aa0.Companion.getClass();
        aa0 aa0VarA = uz.a(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listM = peerCertificates != null ? bf3.m(Arrays.copyOf(peerCertificates, peerCertificates.length)) : y7.a;
        } catch (SSLPeerUnverifiedException unused) {
            listM = y7.a;
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new qo1(aa0VarA, wq3VarA, localCertificates != null ? bf3.m(Arrays.copyOf(localCertificates, localCertificates.length)) : y7.a, new qu0(listM));
    }
}
