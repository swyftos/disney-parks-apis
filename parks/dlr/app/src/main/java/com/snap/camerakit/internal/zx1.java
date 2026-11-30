package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zx1 implements Comparable {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;

    public zx1(th4 th4Var, t31 t31Var, int i, String str) {
        int iC;
        boolean z = false;
        this.b = zh2.g(i, false);
        int i2 = th4Var.d & (~t31Var.z);
        this.c = (i2 & 1) != 0;
        this.d = (i2 & 2) != 0;
        if5 if5VarH = t31Var.r.isEmpty() ? u43.h(Utils.Str.EMPTY_STRING) : t31Var.r;
        int i3 = 0;
        while (true) {
            if (i3 >= if5VarH.size()) {
                i3 = IntCompanionObject.MAX_VALUE;
                iC = 0;
                break;
            } else {
                iC = zh2.c(th4Var, (String) if5VarH.get(i3), t31Var.t);
                if (iC > 0) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.e = i3;
        this.f = iC;
        int iBitCount = Integer.bitCount(th4Var.e & t31Var.s);
        this.g = iBitCount;
        this.i = (th4Var.e & 1088) != 0;
        int iC2 = zh2.c(th4Var, str, zh2.e(str) == null);
        this.h = iC2;
        if (iC > 0 || ((t31Var.r.isEmpty() && iBitCount > 0) || this.c || (this.d && iC2 > 0))) {
            z = true;
        }
        this.a = z;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zx1 zx1Var) {
        a34 a34VarG = fi3.g(z31.a(this.b, zx1Var.b));
        Integer numValueOf = Integer.valueOf(this.e);
        Integer numValueOf2 = Integer.valueOf(zx1Var.e);
        aq2 aq2Var = b24.a;
        aq2Var.getClass();
        a22 a22Var = a22.a;
        a34 a34VarE = a34VarG.d(numValueOf, numValueOf2, a22Var).b(this.f, zx1Var.f).b(this.g, zx1Var.g).e(this.c, zx1Var.c);
        Boolean boolValueOf = Boolean.valueOf(this.d);
        Boolean boolValueOf2 = Boolean.valueOf(zx1Var.d);
        if (this.f != 0) {
            aq2Var = a22Var;
        }
        a34 a34VarB = a34VarE.d(boolValueOf, boolValueOf2, aq2Var).b(this.h, zx1Var.h);
        if (this.g == 0) {
            a34VarB = a34VarB.f(this.i, zx1Var.i);
        }
        return a34VarB.a();
    }
}
