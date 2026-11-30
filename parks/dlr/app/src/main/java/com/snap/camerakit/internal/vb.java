package com.snap.camerakit.internal;

import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vb {
    public static final List a = Collections.unmodifiableList(Arrays.asList(eu0.HTTP_2));

    public static SSLSocket a(SSLSocketFactory sSLSocketFactory, Socket socket, String str, int i, ny2 ny2Var) throws SSLPeerUnverifiedException {
        String[] strArr;
        gt0.a(sSLSocketFactory, "sslSocketFactory");
        gt0.a(socket, "socket");
        gt0.a(ny2Var, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i, true);
        if (ny2Var.b != null) {
            strArr = (String[]) x43.a(ny2Var.b, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        String[] strArr2 = (String[]) x43.a(ny2Var.c, sSLSocket.getEnabledProtocols());
        yd2 yd2Var = new yd2(ny2Var);
        if (!yd2Var.a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        if (strArr == null) {
            yd2Var.b = null;
        } else {
            yd2Var.b = (String[]) strArr.clone();
        }
        if (!yd2Var.a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (strArr2 == null) {
            yd2Var.c = null;
        } else {
            yd2Var.c = (String[]) strArr2.clone();
        }
        ny2 ny2Var2 = new ny2(yd2Var);
        sSLSocket.setEnabledProtocols(ny2Var2.c);
        String[] strArr3 = ny2Var2.b;
        if (strArr3 != null) {
            sSLSocket.setEnabledCipherSuites(strArr3);
        }
        String strC = k56.d.c(sSLSocket, str, ny2Var.d ? a : null);
        List list = a;
        gt0.h(strC, "Only " + list + " are supported, but negotiated protocol is %s", list.contains(eu0.a(strC)));
        if (fb5.a.verify((str.startsWith("[") && str.endsWith("]")) ? str.substring(1, str.length() - 1) : str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
    }
}
