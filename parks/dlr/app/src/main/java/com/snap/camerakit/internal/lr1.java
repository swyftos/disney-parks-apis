package com.snap.camerakit.internal;

import android.view.MotionEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lr1 implements q32, d03 {
    public final f36 a;
    public final z40 b = new z40(m16.INSTANCE);

    public lr1(f36 f36Var) {
        this.a = f36Var;
    }

    @Override // com.snap.camerakit.internal.q32
    public final void a(MotionEvent motionEvent) {
        vc0.j(motionEvent, "event");
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        z40 z40Var = this.b;
        d04.b(z40Var.a, null);
        return z40Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.q32
    public final boolean b(float f, float f2) {
        gc0 gc0Var = (gc0) this.b.a.get();
        if (gc0Var == d04.DISPOSED) {
            gc0Var = m16.INSTANCE;
        }
        if (gc0Var != null && gc0Var.o()) {
            return false;
        }
        z40 z40Var = this.b;
        d04.b(z40Var.a, this.a.l0(new fh1(f, f2)).i(oi4.d, oi4.e, oi4.c));
        return false;
    }
}
