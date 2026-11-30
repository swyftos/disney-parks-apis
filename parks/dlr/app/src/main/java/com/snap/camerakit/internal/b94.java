package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b94 {
    public final z82 a;
    public final ArrayList b;
    public final int c;
    public final ki5 d;
    public final w43 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public b94(z82 z82Var, ArrayList arrayList, int i, ki5 ki5Var, w43 w43Var, int i2, int i3, int i4) {
        vc0.j(z82Var, "call");
        this.a = z82Var;
        this.b = arrayList;
        this.c = i;
        this.d = ki5Var;
        this.e = w43Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static b94 b(b94 b94Var, int i, ki5 ki5Var, w43 w43Var, int i2) {
        if ((i2 & 1) != 0) {
            i = b94Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            ki5Var = b94Var.d;
        }
        ki5 ki5Var2 = ki5Var;
        if ((i2 & 4) != 0) {
            w43Var = b94Var.e;
        }
        w43 w43Var2 = w43Var;
        int i4 = b94Var.f;
        int i5 = b94Var.g;
        int i6 = b94Var.h;
        vc0.j(w43Var2, "request");
        return new b94(b94Var.a, b94Var.b, i3, ki5Var2, w43Var2, i4, i5, i6);
    }

    public final z20 a(w43 w43Var) {
        vc0.j(w43Var, "request");
        if (this.c >= this.b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.i++;
        ki5 ki5Var = this.d;
        if (ki5Var != null) {
            g26 g26Var = ki5Var.c;
            g43 g43Var = w43Var.a;
            g26Var.getClass();
            vc0.j(g43Var, "url");
            g43 g43Var2 = g26Var.b.h;
            if (g43Var.e != g43Var2.e || !vc0.f(g43Var.d, g43Var2.d)) {
                throw new IllegalStateException(("network interceptor " + this.b.get(this.c - 1) + " must retain the same host and port").toString());
            }
            if (this.i != 1) {
                throw new IllegalStateException(("network interceptor " + this.b.get(this.c - 1) + " must call proceed() exactly once").toString());
            }
        }
        b94 b94VarB = b(this, this.c + 1, null, w43Var, 58);
        b53 b53Var = (b53) this.b.get(this.c);
        z20 z20VarA = b53Var.a(b94VarB);
        if (z20VarA == null) {
            throw new NullPointerException("interceptor " + b53Var + " returned null");
        }
        if (this.d != null && this.c + 1 < this.b.size() && b94VarB.i != 1) {
            throw new IllegalStateException(("network interceptor " + b53Var + " must call proceed() exactly once").toString());
        }
        if (z20VarA.g != null) {
            return z20VarA;
        }
        throw new IllegalStateException(("interceptor " + b53Var + " returned a response with no body").toString());
    }
}
