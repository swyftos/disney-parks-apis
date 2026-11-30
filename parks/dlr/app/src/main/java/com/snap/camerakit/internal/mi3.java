package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mi3 implements j73 {
    public final j73 a;
    public final /* synthetic */ es3 b;

    public mi3(es3 es3Var, j73 j73Var) {
        this.b = es3Var;
        this.a = j73Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        this.a.c(gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        try {
            if (this.b.b.b(th)) {
                this.a.a();
            } else {
                this.a.a(th);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            this.a.a(new xx2(Arrays.asList(th, th2)));
        }
    }
}
