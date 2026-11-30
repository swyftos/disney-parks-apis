package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class op2 implements d03 {
    public final zh0 a;
    public final bd4 b;
    public final a5 c;
    public final long d;
    public final TimeUnit e;
    public final r8 f;

    public op2(zh0 zh0Var, bd4 bd4Var, a5 a5Var) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a aVar = a.a;
        vc0.j(timeUnit, "disposalDelayTimeUnit");
        this.a = zh0Var;
        this.b = bd4Var;
        this.c = a5Var;
        this.d = 10L;
        this.e = timeUnit;
        this.f = aVar;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        ou5 ou5VarW0 = this.b.w0(new jf2(this));
        kr5 kr5Var = new kr5();
        ou5VarW0.m(kr5Var);
        long j = this.d;
        TimeUnit timeUnit = this.e;
        y22 y22Var = this.c.g;
        Closeable closeable = ki1.a;
        vc0.j(timeUnit, "timeUnit");
        vc0.j(y22Var, "scheduler");
        return new ho0(kr5Var, y22Var, j, timeUnit);
    }
}
