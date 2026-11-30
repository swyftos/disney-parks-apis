package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wn5 implements lw4 {
    public final lw4[] a;

    public wn5(lw4... lw4VarArr) {
        this.a = lw4VarArr;
    }

    @Override // com.snap.camerakit.internal.lw4
    public final boolean a(Class cls) {
        for (lw4 lw4Var : this.a) {
            if (lw4Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.lw4
    public final xy5 b(Class cls) {
        for (lw4 lw4Var : this.a) {
            if (lw4Var.a(cls)) {
                return lw4Var.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
