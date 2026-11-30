package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j95 extends gp1 {
    public j95(jz4 jz4Var) {
        super(jz4Var);
    }

    @Override // com.snap.camerakit.internal.gp1
    public final void a(Object obj) {
        try {
            ((jz4) obj).run();
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return "ActionDisposable(disposed=" + o() + ", " + get() + ")";
    }
}
