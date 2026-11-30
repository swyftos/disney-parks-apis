package com.snap.camerakit.internal;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dm3 implements yd1 {
    @Override // com.snap.camerakit.internal.yd1
    public final Object get() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{new ml2()}, null);
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        vc0.i(socketFactory, "getInstance(\"TLS\").let {…ntext.socketFactory\n    }");
        return socketFactory;
    }
}
