package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ek2 implements d03 {
    public final /* synthetic */ Runtime a;
    public final /* synthetic */ cs1 b;
    public final /* synthetic */ r8 c;

    public ek2(Runtime runtime, cs1 cs1Var, r8 r8Var) {
        this.a = runtime;
        this.b = cs1Var;
        this.c = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        this.b.a(new aa4("runtime", this.a.availableProcessors(), this.c.a(TimeUnit.MILLISECONDS)));
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        return m16Var;
    }
}
