package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h15 implements d03 {
    public final bd4 a;
    public final bd4 b;
    public final hx c;
    public final sc3 d;

    public h15(bd4 bd4Var, bd4 bd4Var2, hx hxVar, sc3 sc3Var) {
        this.a = bd4Var;
        this.b = bd4Var2;
        this.c = hxVar;
        this.d = sc3Var;
    }

    public static final boolean b(h15 h15Var, hf0 hf0Var, boolean z) {
        h15Var.getClass();
        if (hf0Var instanceof k50) {
            r36 r36Var = ((k50) hf0Var).b;
            boolean z2 = r36Var.g;
            if (!z2 && !r36Var.f) {
                return false;
            }
            if (!r36Var.f || z2) {
                z = z2;
            }
            return z;
        }
        if (hf0Var instanceof gk) {
            r36 r36Var2 = ((gk) hf0Var).b;
            boolean z3 = r36Var2.g;
            if (!z3 && !r36Var2.f) {
                return false;
            }
            if (!r36Var2.f || z3) {
                z = z3;
            }
            return z;
        }
        if (hf0Var instanceof l0) {
            r36 r36Var3 = ((l0) hf0Var).b;
            boolean z4 = r36Var3.g;
            if (!z4 && !r36Var3.f) {
                return false;
            }
            if (!r36Var3.f || z4) {
                z = z4;
            }
            return z;
        }
        if (!(hf0Var instanceof wu)) {
            return false;
        }
        r36 r36Var4 = ((wu) hf0Var).b;
        boolean z5 = r36Var4.g;
        if (!z5 && !r36Var4.f) {
            return false;
        }
        if (!r36Var4.f || z5) {
            z = z5;
        }
        return z;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        ou5 ou5VarW0 = this.a.w0(new hr4(this));
        kr5 kr5Var = new kr5();
        ou5VarW0.m(kr5Var);
        return kr5Var;
    }
}
