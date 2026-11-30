package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hv1 implements pq2 {
    public final /* synthetic */ qy2 a;
    public final /* synthetic */ cn b;

    public hv1(qy2 qy2Var, cn cnVar) {
        this.a = qy2Var;
        this.b = cnVar;
    }

    public static final void b(qy2 qy2Var, cn cnVar, byte[] bArr) {
        vc0.j(qy2Var, "$core");
        vc0.j(cnVar, "$request");
        vc0.j(bArr, "$readBytes");
        qy2Var.e().b().accept(new rx(((x2) cnVar).a, bArr));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final kz4 a(final byte[] bArr) {
        vc0.j(bArr, "readBytes");
        final qy2 qy2Var = this.a;
        final cn cnVar = this.b;
        return ep4.c(new jz4() { // from class: com.snap.camerakit.internal.av1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                hv1.b(qy2Var, cnVar, bArr);
            }
        });
    }
}
