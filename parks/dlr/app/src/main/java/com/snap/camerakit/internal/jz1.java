package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jz1 extends wi0 {
    public final /* synthetic */ l92 e;
    public final /* synthetic */ a46 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz1(String str, l92 l92Var, a46 a46Var) {
        super(str, true);
        this.e = l92Var;
        this.f = a46Var;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        int i;
        long jA;
        gb0[] gb0VarArr;
        l92 l92Var = this.e;
        a46 a46Var = this.f;
        l92Var.getClass();
        af1 af1Var = new af1();
        tl4 tl4Var = l92Var.b;
        synchronized (tl4Var.w) {
            try {
                synchronized (tl4Var) {
                    try {
                        a46 a46Var2 = tl4Var.q;
                        a46 a46Var3 = new a46();
                        vc0.j(a46Var2, "other");
                        for (int i2 = 0; i2 < 10; i2++) {
                            if (((1 << i2) & a46Var2.a) != 0) {
                                a46Var3.b(i2, a46Var2.b[i2]);
                            }
                        }
                        for (int i3 = 0; i3 < 10; i3++) {
                            if (((1 << i3) & a46Var.a) != 0) {
                                a46Var3.b(i3, a46Var.b[i3]);
                            }
                        }
                        af1Var.a = a46Var3;
                        jA = ((long) a46Var3.a()) - ((long) a46Var2.a());
                        gb0VarArr = (jA == 0 || tl4Var.b.isEmpty()) ? null : (gb0[]) tl4Var.b.values().toArray(new gb0[0]);
                        a46 a46Var4 = (a46) af1Var.a;
                        vc0.j(a46Var4, "<set-?>");
                        tl4Var.q = a46Var4;
                        tl4Var.j.b(new f51(tl4Var.c + " onSettings", tl4Var, af1Var), 0L);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    tl4Var.w.m((a46) af1Var.a);
                } catch (IOException e) {
                    ql2 ql2Var = ql2.PROTOCOL_ERROR;
                    tl4Var.n(ql2Var, ql2Var, e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (gb0VarArr == null) {
            return -1L;
        }
        for (gb0 gb0Var : gb0VarArr) {
            synchronized (gb0Var) {
                gb0Var.f += jA;
                if (jA > 0) {
                    gb0Var.notifyAll();
                }
            }
        }
        return -1L;
    }
}
