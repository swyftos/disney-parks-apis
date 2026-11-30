package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.InetAddress;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lv4 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return InetAddress.getByName(yx4Var.b());
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        jd0Var.H(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
