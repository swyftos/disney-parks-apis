package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gm4 implements sr {
    public final bd4 a;
    public final b56 b;
    public final sc3 c;
    public final long d;
    public final TimeUnit e;
    public final et4 f;

    public gm4(bd4 bd4Var, b56 b56Var, sc3 sc3Var) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "showDefaultHintAfterTimeoutUnit");
        this.a = bd4Var;
        this.b = b56Var;
        this.c = sc3Var;
        this.d = 300L;
        this.e = timeUnit;
        this.f = new et4(new iz3(this));
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        throw null;
    }
}
