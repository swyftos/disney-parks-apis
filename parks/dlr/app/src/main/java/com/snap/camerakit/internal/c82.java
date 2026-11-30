package com.snap.camerakit.internal;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c82 implements Comparable {
    public final boolean a;
    public final t31 b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:41:0x005e  */
    public c82(th4 th4Var, t31 t31Var, int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        this.b = t31Var;
        boolean z3 = true;
        int i8 = 0;
        if (!z || (((i5 = th4Var.q) != -1 && i5 > t31Var.a) || ((i6 = th4Var.r) != -1 && i6 > t31Var.b))) {
            z2 = false;
        } else {
            float f = th4Var.s;
            if ((f == -1.0f || f <= t31Var.c) && ((i7 = th4Var.h) == -1 || i7 <= t31Var.d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.a = z2;
        if (!z || (((i2 = th4Var.q) != -1 && i2 < t31Var.e) || ((i3 = th4Var.r) != -1 && i3 < t31Var.f))) {
            z3 = false;
        } else {
            float f2 = th4Var.s;
            if ((f2 != -1.0f && f2 < t31Var.g) || ((i4 = th4Var.h) != -1 && i4 < t31Var.h)) {
                z3 = false;
            }
        }
        this.c = z3;
        this.d = zh2.g(i, false);
        this.e = th4Var.h;
        this.f = th4Var.a();
        while (i8 < t31Var.l.size()) {
            String str = th4Var.l;
            if (str != null && str.equals(t31Var.l.get(i8))) {
                this.g = i8;
            }
            i8++;
        }
        i8 = IntCompanionObject.MAX_VALUE;
        this.g = i8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(c82 c82Var) {
        aq2 aq2VarA = (this.a && this.d) ? zh2.e : zh2.e.a();
        a34 a34VarE = fi3.g(z31.a(this.d, c82Var.d)).e(this.a, c82Var.a).e(this.c, c82Var.c);
        Integer numValueOf = Integer.valueOf(this.g);
        Integer numValueOf2 = Integer.valueOf(c82Var.g);
        b24.a.getClass();
        return a34VarE.d(numValueOf, numValueOf2, a22.a).d(Integer.valueOf(this.e), Integer.valueOf(c82Var.e), this.b.u ? zh2.e.a() : zh2.f).d(Integer.valueOf(this.f), Integer.valueOf(c82Var.f), aq2VarA).d(Integer.valueOf(this.e), Integer.valueOf(c82Var.e), aq2VarA).a();
    }
}
