package com.snap.camerakit.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class pv3 {
    public static final e34 a(androidx.lifecycle.u uVar) {
        final WeakReference weakReference = new WeakReference(uVar);
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.nv3
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                pv3.c(weakReference, oj5Var);
            }
        });
    }

    public static final void b(androidx.lifecycle.u uVar, lh5 lh5Var) {
        vc0.j(lh5Var, "$observer");
        ne.a();
        uVar.d(lh5Var);
    }

    public static final void c(WeakReference weakReference, oj5 oj5Var) {
        vc0.j(weakReference, "$weakLifecycle");
        vc0.j(oj5Var, "emitter");
        final androidx.lifecycle.u uVar = (androidx.lifecycle.u) weakReference.get();
        bs3 bs3Var = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var.get()) || uVar == null) {
            return;
        }
        ne.a();
        final lh5 lh5Var = new lh5(oj5Var);
        uVar.a(lh5Var);
        d04.b(bs3Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.ov3
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                pv3.b(uVar, lh5Var);
            }
        }));
    }
}
