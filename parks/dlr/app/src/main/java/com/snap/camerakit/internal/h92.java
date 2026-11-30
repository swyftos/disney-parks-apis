package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h92 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        String strB = yx4Var.b();
        if (strB.length() == 1) {
            return Character.valueOf(strB.charAt(0));
        }
        throw new sr5("Expecting character, got: ".concat(strB));
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Character ch = (Character) obj;
        jd0Var.H(ch == null ? null : String.valueOf(ch));
    }
}
