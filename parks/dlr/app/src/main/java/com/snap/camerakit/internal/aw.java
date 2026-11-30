package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aw implements p1 {
    public final p1 a;
    public final /* synthetic */ h60 b;

    public aw(h60 h60Var, p1 p1Var) {
        this.b = h60Var;
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        try {
            this.b.b.accept(obj);
            this.a.b(obj);
        } catch (Throwable th) {
            lc4.a(th);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        this.a.c(gc0Var);
    }
}
