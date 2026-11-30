package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.URL;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j94 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        String strB = yx4Var.b();
        if ("null".equals(strB)) {
            return null;
        }
        return new URL(strB);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        URL url = (URL) obj;
        jd0Var.H(url == null ? null : url.toExternalForm());
    }
}
