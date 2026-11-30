package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h36 implements pq2 {
    public final /* synthetic */ b0 a;

    public h36(b0 b0Var) {
        this.a = b0Var;
    }

    public static final void b(b0 b0Var) {
        vc0.j(b0Var, "this$0");
        b0Var.a.b().accept(new hr(0, 0, "ActivateIfDeactivated", 11));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final kz4 a(ue3 ue3Var) {
        vc0.j(ue3Var, "result");
        if (!(ue3Var instanceof r43)) {
            return u40.a;
        }
        final b0 b0Var = this.a;
        return ep4.c(new jz4() { // from class: com.snap.camerakit.internal.a36
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                h36.b(b0Var);
            }
        });
    }
}
