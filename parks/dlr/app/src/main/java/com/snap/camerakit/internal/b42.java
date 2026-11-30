package com.snap.camerakit.internal;

import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b42 implements t86 {
    @Override // com.snap.camerakit.internal.t86
    public final bv3 a(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError(mg.a(cls, "No OpenSSLSocketImpl superclass of socket of type "));
            }
        }
        return new qd2(superclass);
    }

    @Override // com.snap.camerakit.internal.t86
    public final boolean b(SSLSocket sSLSocket) {
        return rn.r(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }
}
