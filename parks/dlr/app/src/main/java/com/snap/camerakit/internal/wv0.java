package com.snap.camerakit.internal;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wv0 extends SocketAddress {
    public static final /* synthetic */ int e = 0;
    public final SocketAddress a;
    public final InetSocketAddress b;
    public final String c;
    public final String d;

    public wv0(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        gt0.a(socketAddress, "proxyAddress");
        gt0.a(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            gt0.h(socketAddress, "The proxy address %s is not resolved", !((InetSocketAddress) socketAddress).isUnresolved());
        }
        this.a = socketAddress;
        this.b = inetSocketAddress;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wv0)) {
            return false;
        }
        wv0 wv0Var = (wv0) obj;
        return ur3.a(this.a, wv0Var.a) && ur3.a(this.b, wv0Var.b) && ur3.a(this.c, wv0Var.c) && ur3.a(this.d, wv0Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        return new lx0(wv0.class.getSimpleName()).a(this.a, "proxyAddr").a(this.b, "targetAddr").a(this.c, "username").a(String.valueOf(this.d != null), "hasPassword").toString();
    }
}
