package com.snap.camerakit.internal;

import android.os.Looper;
import java.io.Closeable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jv1 implements Closeable {
    public final z40 a = new z40(m16.INSTANCE);
    public final AtomicBoolean b = new AtomicBoolean();
    public final wh0 c;
    public final yd1 d;
    public final pm0 e;
    public final yd1 f;
    public final yd1 g;
    public final yd1 h;
    public final nl1 i;
    public final yd1 j;
    public final yd1 k;
    public final yd1 l;
    public final pm0 m;
    public final yd1 n;

    public jv1(wh0 wh0Var, bd4 bd4Var, fv3 fv3Var, q70 q70Var, Map map, Long l) {
        this.c = wh0Var;
        z02 z02Var = new z02(new yb4(pm0.b(q70Var)));
        this.d = z02Var;
        pm0 pm0VarA = pm0.a(map);
        this.e = pm0VarA;
        z02 z02Var2 = new z02(new c63(pm0VarA, z02Var));
        this.f = z02Var2;
        z02 z02Var3 = new z02(xb2.a);
        this.g = z02Var3;
        z02 z02Var4 = new z02(yq3.a);
        this.h = z02Var4;
        nl1 nl1Var = new nl1(wh0Var);
        this.i = nl1Var;
        this.j = new z02(new x12(z02Var2, z02Var3, z02Var4, nl1Var));
        z02 z02Var5 = new z02(new kg3(nl1Var, pm0VarA, z02Var2));
        this.k = z02Var5;
        this.l = new z02(new hw2(nl1Var, pm0.a(l), z02Var5));
        pm0 pm0VarA2 = pm0.a(bd4Var);
        this.m = pm0VarA2;
        this.n = new z02(new fo4(pm0VarA2, pm0.a(fv3Var), z02Var3, z02Var5));
    }

    public static final void b(jv1 jv1Var) {
        int i;
        vc0.j(jv1Var, "this$0");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && looperMyLooper.equals(Looper.getMainLooper())) {
            throw new IllegalStateException("Expected to be called not on the main thread");
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            nj1 nj1Var = (nj1) jv1Var.h.get();
            if (nj1Var.b) {
                i = 0;
            } else {
                synchronized (nj1Var) {
                    try {
                        if (nj1Var.b) {
                            i = 0;
                        } else {
                            l11 l11Var = nj1Var.a;
                            i = l11Var != null ? l11Var.b : 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (i == 0 || Thread.currentThread().isInterrupted()) {
                break;
            } else {
                Thread.yield();
            }
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        fu0.a.a("EventAggregator", "Wait for reporting for [" + TimeUnit.NANOSECONDS.toMillis(jNanoTime2) + "ms].", new Object[0]);
    }

    public final xx4 a(Class cls) {
        w75 w75Var = (w75) this.j.get();
        w75Var.getClass();
        return new xx4(w75Var.a, w75Var.b, w75Var.c, cls, w75Var.d, w75Var.e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.b.compareAndSet(false, true)) {
            fu0.a.f("EventAggregator", "Closed already", new Object[0]);
            return;
        }
        ez0 ez0VarF = ep4.f(new Runnable() { // from class: com.snap.camerakit.internal.iv1
            @Override // java.lang.Runnable
            public final void run() {
                jv1.b(this.a);
            }
        });
        a5 a5Var = new a5(new l2("EventAggregator#close"), ((yq5) vi0.a((yq5) ((h11) this.c).H.get())).a);
        z40 z40Var = this.a;
        dj5 dj5VarJ = ez0VarF.k(a5Var.g).j((ep4) this.l.get());
        kr5 kr5Var = new kr5();
        dj5VarJ.m(kr5Var);
        d04.b(z40Var.a, kr5Var);
    }
}
