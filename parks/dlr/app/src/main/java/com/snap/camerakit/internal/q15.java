package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q15 implements l45, qo2 {
    public final m2 a;
    public final bd4 b;
    public final AtomicReference c = new AtomicReference();

    public q15(m2 m2Var, bd4 bd4Var) {
        this.a = m2Var;
        this.b = bd4Var;
    }

    public static final void b(q15 q15Var, ik3 ik3Var) {
        vc0.j(q15Var, "this$0");
        vc0.j(ik3Var, "$observer");
        if (a0.d1.a(q15Var.c, ik3Var, (Object) null)) {
            return;
        }
        fu0.a.a("AttachTextInputToCamera", "New input preview observer subscribed before previous one was disposed.", new Object[0]);
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        return (d03) ((m2) this.a.d(this.b, new pr4(this))).build();
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(final ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        ik3Var.c(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.j15
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                q15.b(this.a, ik3Var);
            }
        }));
        this.c.set(ik3Var);
    }
}
