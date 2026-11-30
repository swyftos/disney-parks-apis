package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i70 implements Closeable {
    public static final j12 z;
    public final yd1 a;
    public final pl5 b;
    public final yd1 c;
    public final yb d;
    public final pm0 e;
    public final qb5 f;
    public final yd1 g;
    public final yd1 h;
    public final jm i;
    public final r15 j;
    public final n56 k;
    public final f2 l;
    public final yw m;
    public final yd1 n;
    public final yd1 o;
    public final tv5 p;
    public final yd1 q;
    public final yd1 r;
    public final yd1 s;
    public final yd1 t;
    public final yd1 u;
    public final yd1 v;
    public final yd1 w;
    public final yd1 x;
    public final yd1 y;

    static {
        zf4 zf4Var = new zf4(Float.TYPE, Float.valueOf(0.75f));
        zf4Var.c = "CAMERA_KIT_LENS_CACHE_CONTENT_RATIO";
        z = new j12("CAMERA_KIT_LENS_CACHE_CONTENT_RATIO", zf4Var);
    }

    public i70(u26 u26Var, Long l, Set set) {
        z02 z02Var = new z02(new uw(new pm0(set)));
        this.a = z02Var;
        pl5 pl5Var = new pl5(u26Var);
        this.b = pl5Var;
        z02 z02Var2 = new z02(new ll5(pl5Var));
        this.c = z02Var2;
        yb ybVar = new yb(u26Var);
        this.d = ybVar;
        pm0 pm0Var = new pm0(l);
        this.e = pm0Var;
        qb5 qb5Var = new qb5(u26Var);
        this.f = qb5Var;
        z02 z02Var3 = new z02(new e70(qb5Var));
        this.g = z02Var3;
        z02 z02Var4 = new z02(ub.a);
        this.h = z02Var4;
        jm jmVar = new jm(u26Var);
        this.i = jmVar;
        r15 r15Var = new r15(u26Var);
        this.j = r15Var;
        n56 n56Var = new n56(u26Var);
        this.k = n56Var;
        f2 f2Var = new f2(u26Var);
        this.l = f2Var;
        yw ywVar = new yw(u26Var);
        this.m = ywVar;
        z02 z02Var5 = new z02(new mr0(pl5Var, z02Var2, ybVar, pm0Var, z02Var3, z02Var4, jmVar, r15Var, n56Var, f2Var, ywVar));
        this.n = z02Var5;
        z02 z02Var6 = new z02(new sp2(pl5Var, pm0Var, z02Var3, jmVar));
        this.o = z02Var6;
        tv5 tv5Var = new tv5(u26Var);
        this.p = tv5Var;
        z02 z02Var7 = new z02(new k11(z02Var2, ybVar, z02Var6, qb5Var, tv5Var, z02Var4, jmVar, r15Var, n56Var, f2Var, ywVar));
        this.q = z02Var7;
        z02 z02Var8 = new z02(new w52(z02Var2, ybVar, z02Var6, z02Var4, jmVar, r15Var, n56Var, f2Var, ywVar));
        this.r = z02Var8;
        z02 z02Var9 = new z02(new of2(z02Var2, ybVar, z02Var6, z02Var4, jmVar, r15Var, n56Var, f2Var, ywVar));
        this.s = z02Var9;
        z02 z02Var10 = new z02(ql1.a);
        this.t = z02Var10;
        z02 z02Var11 = new z02(new j56(pl5Var, z02Var2));
        this.u = z02Var11;
        int i = do2.c;
        wd2 wd2Var = new wd2(6, 1);
        boolean z2 = wd2.c;
        wd2Var.b.add(z02Var);
        wd2 wd2VarA = wd2Var.a(z02Var5).a(z02Var7).a(z02Var8).a(z02Var9).a(z02Var10).a(z02Var11);
        if (!z2 && kw.b(wd2VarA.a)) {
            throw new AssertionError("Codegen error?  Duplicates in the provider list");
        }
        if (!z2 && kw.b(wd2VarA.b)) {
            throw new AssertionError("Codegen error?  Duplicates in the provider list");
        }
        z02 z02Var12 = new z02(new nv5(new do2(wd2VarA.a, wd2VarA.b)));
        this.v = z02Var12;
        this.w = new z02(new jb1(z02Var12, ywVar));
        this.x = new z02(new zg0(tv5Var, ywVar, z02Var12));
        this.y = new z02(new c2(qb5Var, z02Var12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r90 r90Var = fu0.a;
        r90Var.a("LensesContentComponent", "close", new Object[0]);
        ((nj1) this.h.get()).c();
        r90Var.a("LensesContentComponent", "closed", new Object[0]);
    }
}
