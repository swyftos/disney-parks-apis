package com.snap.camerakit.internal;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hy4 {
    public final wx2 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public hy4(wx2 wx2Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        vc0.j(inetSocketAddress, "socketAddress");
        this.a = wx2Var;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hy4)) {
            return false;
        }
        hy4 hy4Var = (hy4) obj;
        return vc0.f(hy4Var.a, this.a) && vc0.f(hy4Var.b, this.b) && vc0.f(hy4Var.c, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
