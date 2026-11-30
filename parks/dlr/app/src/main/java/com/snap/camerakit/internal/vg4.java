package com.snap.camerakit.internal;

import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vg4 extends ec2 implements hx {
    public static final vg4 b = new vg4();

    public vg4() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "it");
        return Boolean.valueOf((th instanceof ConnectException) || (th instanceof SocketTimeoutException) || (th instanceof TimeoutException) || (th instanceof UnknownHostException) || (th instanceof InterruptedIOException) || (th instanceof SocketException) || (th instanceof SSLException) || ((th instanceof rv3) && l1.a.contains(Integer.valueOf(((rv3) th).a.a.b()))));
    }
}
