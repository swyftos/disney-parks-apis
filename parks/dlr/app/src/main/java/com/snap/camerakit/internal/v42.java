package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v42 implements dd5 {
    public v42 a;

    @Override // com.snap.camerakit.internal.dd5
    public final void a(int i, Object obj) {
        if (i == 7) {
            this.a = (v42) obj;
        } else if (i == 8) {
        } else if (i == 10000 && obj != null) {
            throw new ClassCastException();
        }
    }

    public final void b(long j, long j2) {
        v42 v42Var = this.a;
        if (v42Var != null) {
            v42Var.b(j, j2);
        }
    }
}
