package com.snap.camerakit.internal;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nj0 implements Comparable {
    public final boolean a;
    public final String b;
    public final t31 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;

    public nj0(th4 th4Var, t31 t31Var, int i) {
        int i2;
        int iC;
        int iC2;
        this.c = t31Var;
        this.b = zh2.e(th4Var.c);
        this.d = zh2.g(i, false);
        int i3 = 0;
        while (true) {
            int size = t31Var.m.size();
            i2 = IntCompanionObject.MAX_VALUE;
            if (i3 >= size) {
                iC = 0;
                i3 = Integer.MAX_VALUE;
                break;
            } else {
                iC = zh2.c(th4Var, (String) t31Var.m.get(i3), false);
                if (iC > 0) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.f = i3;
        this.e = iC;
        this.g = Integer.bitCount(th4Var.e & t31Var.n);
        boolean z = true;
        this.j = (th4Var.d & 1) != 0;
        int i4 = th4Var.y;
        this.k = i4;
        this.l = th4Var.z;
        int i5 = th4Var.h;
        this.m = i5;
        if ((i5 != -1 && i5 > t31Var.p) || (i4 != -1 && i4 > t31Var.o)) {
            z = false;
        }
        this.a = z;
        String[] strArrX = up3.x();
        int i6 = 0;
        while (true) {
            if (i6 >= strArrX.length) {
                iC2 = 0;
                i6 = Integer.MAX_VALUE;
                break;
            } else {
                iC2 = zh2.c(th4Var, strArrX[i6], false);
                if (iC2 > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.h = i6;
        this.i = iC2;
        for (int i7 = 0; i7 < t31Var.q.size(); i7++) {
            String str = th4Var.l;
            if (str != null && str.equals(t31Var.q.get(i7))) {
                i2 = i7;
                break;
            }
        }
        this.n = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(nj0 nj0Var) {
        aq2 aq2VarA = (this.a && this.d) ? zh2.e : zh2.e.a();
        a34 a34VarG = fi3.g(z31.a(this.d, nj0Var.d));
        Integer numValueOf = Integer.valueOf(this.f);
        Integer numValueOf2 = Integer.valueOf(nj0Var.f);
        b24.a.getClass();
        a22 a22Var = a22.a;
        a34 a34VarD = a34VarG.d(numValueOf, numValueOf2, a22Var).b(this.e, nj0Var.e).b(this.g, nj0Var.g).e(this.a, nj0Var.a).d(Integer.valueOf(this.n), Integer.valueOf(nj0Var.n), a22Var).d(Integer.valueOf(this.m), Integer.valueOf(nj0Var.m), this.c.u ? zh2.e.a() : zh2.f).e(this.j, nj0Var.j).d(Integer.valueOf(this.h), Integer.valueOf(nj0Var.h), a22Var).b(this.i, nj0Var.i).d(Integer.valueOf(this.k), Integer.valueOf(nj0Var.k), aq2VarA).d(Integer.valueOf(this.l), Integer.valueOf(nj0Var.l), aq2VarA);
        Integer numValueOf3 = Integer.valueOf(this.m);
        Integer numValueOf4 = Integer.valueOf(nj0Var.m);
        if (!up3.p(this.b, nj0Var.b)) {
            aq2VarA = zh2.f;
        }
        return a34VarD.d(numValueOf3, numValueOf4, aq2VarA).a();
    }
}
