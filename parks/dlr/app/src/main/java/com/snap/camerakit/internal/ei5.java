package com.snap.camerakit.internal;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ei5 extends ec2 implements hc {
    public static final ei5 b = new ei5();

    public ei5() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws IllegalAccessException, IOException, KeyStoreException, CertificateException, InvocationTargetException {
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        try {
            keyStore.load(null);
        } catch (Exception unused) {
        }
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        for (String str : zr5.b) {
            byte[] bytes = str.getBytes(hn0.a);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            try {
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
                vc0.g(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificateGenerateCertificate;
                wd0.a(byteArrayInputStream, null);
                keyStore.setCertificateEntry(c10.a().toString(), x509Certificate);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wd0.a(byteArrayInputStream, th);
                    throw th2;
                }
            }
        }
        return keyStore;
    }
}
