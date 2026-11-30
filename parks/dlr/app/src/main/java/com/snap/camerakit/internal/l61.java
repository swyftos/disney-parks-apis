package com.snap.camerakit.internal;

import android.content.SharedPreferences;
import java.io.Closeable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l61 implements d03 {
    public final bd4 a;
    public final b56 b;
    public final bd4 c;
    public final bd4 d;
    public final cs1 e;
    public final a5 f;
    public final bd4 g;
    public final SharedPreferences h;
    public final r8 i;
    public final r8 j;
    public final hc k;
    public final long l;
    public final TimeUnit m;

    public l61(bd4 bd4Var, b56 b56Var, bd4 bd4Var2, bd4 bd4Var3, cs1 cs1Var, a5 a5Var, bd4 bd4Var4, SharedPreferences sharedPreferences) {
        ec6 ec6Var = ec6.a;
        a aVar = a.a;
        ka4 ka4Var = ka4.b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "minSwipeDurationTimeUnit");
        this.a = bd4Var;
        this.b = b56Var;
        this.c = bd4Var2;
        this.d = bd4Var3;
        this.e = cs1Var;
        this.f = a5Var;
        this.g = bd4Var4;
        this.h = sharedPreferences;
        this.i = ec6Var;
        this.j = aVar;
        this.k = ka4Var;
        this.l = 100L;
        this.m = timeUnit;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        final in3 in3Var = new in3();
        gc0 gc0VarI = this.a.v0(new cc0(this, in3Var)).q0(new im0(this)).I(this.f.i).i(new tw0(this), oi4.e, oi4.c);
        long j = this.l;
        TimeUnit timeUnit = this.m;
        y22 y22Var = this.f.g;
        Closeable closeable = ki1.a;
        vc0.j(timeUnit, "timeUnit");
        vc0.j(y22Var, "scheduler");
        final ho0 ho0Var = new ho0(gc0VarI, y22Var, j, timeUnit);
        return gc0.i(new jz4() { // from class: com.snap.camerakit.internal.k61
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                l61.b(in3Var, ho0Var);
            }
        });
    }

    public static final void b(in3 in3Var, gc0 gc0Var) {
        vc0.j(in3Var, "$disposeSignal");
        vc0.j(gc0Var, "$subscription");
        in3Var.a(u92.a);
        gc0Var.c();
    }
}
