package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sq4 {
    public static s60 a(yq5 yq5Var, Context context, lk lkVar, ou4 ou4Var, jq0 jq0Var) {
        vc0.j(lkVar, "configurationRepository");
        u44 u44Var = new u44(yq5Var, context, lkVar, ou4Var);
        s60 s60Var = new s60();
        s60Var.b = u44Var;
        s60Var.d = te0.a;
        s60 s60VarG = s60Var.g(sg3.DISABLED);
        s60VarG.g = h22.a;
        s60VarG.f = gq3.a;
        s60VarG.h = ug4.b;
        s60VarG.i = ab.a;
        s60VarG.j = t3.a;
        s60VarG.k = dt1.a;
        Boolean bool = Boolean.TRUE;
        s60VarG.l = bool;
        s60VarG.m = bool;
        s60VarG.n = ap1.i;
        Boolean bool2 = Boolean.FALSE;
        s60VarG.o = bool2;
        lt5 lt5Var = lt5.a;
        s60VarG.p = lt5Var;
        s60VarG.q = bool2;
        s60VarG.r = bool2;
        s60VarG.s = bool2;
        s60VarG.t = bool2;
        s60VarG.u = lt5Var;
        s60VarG.v = bd4.j0(0);
        s60VarG.w = bool2;
        s60VarG.y = null;
        s60VarG.c = jq0Var;
        return s60VarG;
    }
}
