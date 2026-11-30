package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m55 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return UUID.fromString(yx4Var.b());
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        UUID uuid = (UUID) obj;
        jd0Var.H(uuid == null ? null : uuid.toString());
    }
}
