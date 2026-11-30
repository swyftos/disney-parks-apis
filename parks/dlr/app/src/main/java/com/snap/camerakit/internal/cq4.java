package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cq4 {
    public static final LinkedHashSet b;
    public final List a;

    static {
        l50 l50Var = l50.c;
        wj1 wj1Var = wj1.c;
        tt1 tt1Var = tt1.c;
        r91 r91Var = r91.c;
        tz0 tz0Var = tz0.c;
        cg4 cg4Var = cg4.c;
        bo2 bo2Var = bo2.c;
        u95 u95Var = u95.c;
        jy2 jy2Var = jy2.c;
        vp0 vp0Var = vp0.c;
        xu xuVar = xu.c;
        uj5 uj5Var = uj5.c;
        s36 s36Var = s36.c;
        m0 m0Var = m0.c;
        rt5 rt5Var = rt5.c;
        da daVar = da.c;
        b = (LinkedHashSet) me2.f(new cq4[]{l50Var, wj1Var, tt1Var, r91Var, tz0Var, if0.c, cg4Var, bo2Var, c83.c, u95Var, a44.c, jy2Var, vp0Var, xuVar, xs3.c, ud2.c, dj3.c, uj5Var, s36Var, m0Var, rt5Var, daVar}, new LinkedHashSet(i45.a(22)));
        bu5.d(l50Var, cg4Var, bo2Var, u95Var, jy2Var, vp0Var, xuVar, wj1Var, tt1Var, r91Var, tz0Var, uj5Var, s36Var, m0Var, rt5Var, daVar);
    }

    public cq4(List list) {
        this.a = list;
    }

    public String toString() {
        return vd5.a(new StringBuilder("ApplicableContext("), wy4.i(this.a, null, null, null, null, 63), ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cq4(String str) {
        List listSingletonList = Collections.singletonList(str);
        vc0.i(listSingletonList, "singletonList(element)");
        this(listSingletonList);
    }
}
