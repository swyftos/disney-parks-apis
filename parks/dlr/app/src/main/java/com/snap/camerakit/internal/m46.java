package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m46 implements p1 {
    public final p1 a;
    public final /* synthetic */ h1 b;

    public m46(h1 h1Var, p1 p1Var) {
        this.b = h1Var;
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        try {
            this.b.b.accept(th);
        } catch (Throwable th2) {
            lc4.a(th2);
            th = new xx2(Arrays.asList(th, th2));
        }
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        this.a.c(gc0Var);
    }
}
