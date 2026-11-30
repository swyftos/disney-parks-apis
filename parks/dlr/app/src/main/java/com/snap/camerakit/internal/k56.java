package com.snap.camerakit.internal;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class k56 {
    public static final Logger b = Logger.getLogger(k56.class.getName());
    public static final zs0 c = zs0.d;
    public static final k56 d;
    public final zs0 a;

    static {
        k56 k56Var;
        ClassLoader classLoader = k56.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e) {
            b.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e2) {
                b.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e2);
                k56Var = new k56(c);
            }
        }
        k56Var = new ov5(c);
        d = k56Var;
    }

    public k56(zs0 zs0Var) {
        this.a = (zs0) gt0.a(zs0Var, "platform");
    }

    public String a(SSLSocket sSLSocket) {
        return this.a.d(sSLSocket);
    }

    public void b(SSLSocket sSLSocket, String str, List list) {
        this.a.c(sSLSocket, str, list);
    }

    public String c(SSLSocket sSLSocket, String str, List list) {
        if (list != null) {
            b(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strA = a(sSLSocket);
            if (strA != null) {
                this.a.b(sSLSocket);
                return strA;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } catch (Throwable th) {
            this.a.b(sSLSocket);
            throw th;
        }
    }
}
