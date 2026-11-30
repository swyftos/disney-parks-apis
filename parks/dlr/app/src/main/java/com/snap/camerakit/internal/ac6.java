package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ac6 extends va0 {
    public va0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rk4 d;
    public final /* synthetic */ np5 e;
    public final /* synthetic */ c f;

    public ac6(c cVar, boolean z, boolean z2, rk4 rk4Var, np5 np5Var) {
        this.f = cVar;
        this.b = z;
        this.c = z2;
        this.d = rk4Var;
        this.e = np5Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (this.b) {
            yx4Var.D();
            return null;
        }
        va0 va0Var = this.a;
        if (va0Var == null) {
            rk4 rk4Var = this.d;
            tk0 tk0Var = this.f;
            np5 np5Var = this.e;
            if (!rk4Var.e.contains(tk0Var)) {
                tk0Var = rk4Var.d;
            }
            boolean z = false;
            for (tk0 tk0Var2 : rk4Var.e) {
                if (z) {
                    va0 va0VarA = tk0Var2.a(rk4Var, np5Var);
                    if (va0VarA != null) {
                        this.a = va0VarA;
                        va0Var = va0VarA;
                    }
                } else if (tk0Var2 == tk0Var) {
                    z = true;
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + np5Var);
        }
        return va0Var.a(yx4Var);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        if (this.c) {
            jd0Var.W();
            return;
        }
        va0 va0Var = this.a;
        if (va0Var == null) {
            rk4 rk4Var = this.d;
            tk0 tk0Var = this.f;
            np5 np5Var = this.e;
            if (!rk4Var.e.contains(tk0Var)) {
                tk0Var = rk4Var.d;
            }
            boolean z = false;
            for (tk0 tk0Var2 : rk4Var.e) {
                if (z) {
                    va0 va0VarA = tk0Var2.a(rk4Var, np5Var);
                    if (va0VarA != null) {
                        this.a = va0VarA;
                        va0Var = va0VarA;
                    }
                } else if (tk0Var2 == tk0Var) {
                    z = true;
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + np5Var);
        }
        va0Var.b(jd0Var, obj);
    }
}
