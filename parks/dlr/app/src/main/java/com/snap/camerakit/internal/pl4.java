package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pl4 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        try {
            String strB = yx4Var.b();
            if ("null".equals(strB)) {
                return null;
            }
            return new URI(strB);
        } catch (URISyntaxException e) {
            throw new rl2(e);
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        URI uri = (URI) obj;
        jd0Var.H(uri == null ? null : uri.toASCIIString());
    }
}
