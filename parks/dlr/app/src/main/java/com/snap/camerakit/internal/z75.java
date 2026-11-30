package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z75 implements ir3 {
    public static final /* synthetic */ boolean c = true;
    public final zh5 a;
    public final /* synthetic */ mt0 b;

    public z75(mt0 mt0Var, zh5 zh5Var) {
        this.b = mt0Var;
        this.a = zh5Var;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0247  */
    @Override // com.snap.camerakit.internal.ir3
    public final void a(lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        boolean z;
        boolean z2;
        t12 t12Var;
        boolean z3;
        mt0 mt0Var;
        p71 p71Var;
        boolean z4;
        boolean z5;
        Integer numValueOf = -1;
        synchronized (this.b.i) {
            mt0 mt0Var2 = this.b;
            mt0Var2.o = mt0Var2.o.d(this.a);
            this.b.n.a.add(String.valueOf(lg2Var.a));
        }
        if (this.b.r.decrementAndGet() == Integer.MIN_VALUE) {
            if (!c && this.b.s == null) {
                throw new AssertionError();
            }
            hj4 hj4Var = this.b.c;
            hj4Var.b.add((Runnable) gt0.a(new o14(this), "runnable is null"));
            hj4Var.a();
            return;
        }
        zh5 zh5Var = this.a;
        if (zh5Var.c) {
            mt0 mt0Var3 = this.b;
            nq3 nq3VarA = mt0Var3.a(zh5Var);
            if (nq3VarA != null) {
                mt0Var3.b.execute(nq3VarA);
            }
            if (this.b.o.f == this.a) {
                this.b.n(lg2Var, ug3Var, jg1Var);
                return;
            }
            return;
        }
        ug3 ug3Var2 = ug3.MISCARRIED;
        if (ug3Var == ug3Var2 && this.b.q.incrementAndGet() > 1000) {
            mt0 mt0Var4 = this.b;
            nq3 nq3VarA2 = mt0Var4.a(this.a);
            if (nq3VarA2 != null) {
                mt0Var4.b.execute(nq3VarA2);
            }
            if (this.b.o.f == this.a) {
                this.b.n(lg2.n.e("Too many transparent retries. Might be a bug in gRPC").b(lg2Var.d()), ug3Var, jg1Var);
                return;
            }
            return;
        }
        if (this.b.o.f == null) {
            if (ug3Var == ug3Var2 || (ug3Var == ug3.REFUSED && this.b.p.compareAndSet(false, true))) {
                zh5 zh5VarK = this.b.k(this.a.d, true);
                if (zh5VarK == null) {
                    return;
                }
                mt0 mt0Var5 = this.b;
                if (mt0Var5.h) {
                    synchronized (mt0Var5.i) {
                        mt0 mt0Var6 = this.b;
                        mt0Var6.o = mt0Var6.o.b(this.a, zh5VarK);
                    }
                }
                this.b.b.execute(new ub4(this, zh5VarK));
                return;
            }
            if (ug3Var == ug3.DROPPED) {
                mt0 mt0Var7 = this.b;
                if (mt0Var7.h) {
                    mt0Var7.r();
                }
            } else {
                this.b.p.set(true);
                mt0 mt0Var8 = this.b;
                if (mt0Var8.h) {
                    String str = (String) jg1Var.d(mt0.F);
                    if (str != null) {
                        try {
                            numValueOf = Integer.valueOf(str);
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    boolean zContains = this.b.g.c.contains(lg2Var.a);
                    if (this.b.m == null || (!zContains && (numValueOf == null || numValueOf.intValue() >= 0))) {
                        z4 = false;
                    } else {
                        ur5 ur5Var = this.b.m;
                        while (true) {
                            int i = ur5Var.d.get();
                            if (i != 0) {
                                int i2 = i - 1000;
                                if (ur5Var.d.compareAndSet(i, Math.max(i2, 0))) {
                                    if (i2 > ur5Var.b) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            z5 = false;
                            break;
                        }
                        z4 = !z5;
                    }
                    if (zContains && !z4 && !lg2Var.f() && numValueOf != null && numValueOf.intValue() > 0) {
                        numValueOf = 0;
                    }
                    boolean z6 = zContains && !z4;
                    if (z6) {
                        mt0.m(this.b, numValueOf);
                    }
                    synchronized (this.b.i) {
                        try {
                            mt0 mt0Var9 = this.b;
                            mt0Var9.o = mt0Var9.o.c(this.a);
                            if (z6) {
                                mt0 mt0Var10 = this.b;
                                if (!mt0Var10.p(mt0Var10.o)) {
                                    if (!this.b.o.d.isEmpty()) {
                                    }
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    li liVar = mt0Var8.f;
                    long nanos = 0;
                    if (liVar == null) {
                        t12Var = new t12(0L, false);
                    } else {
                        boolean zContains2 = liVar.f.contains(lg2Var.a);
                        String str2 = (String) jg1Var.d(mt0.F);
                        if (str2 != null) {
                            try {
                                numValueOf = Integer.valueOf(str2);
                            } catch (NumberFormatException unused2) {
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (this.b.m == null || (!zContains2 && (numValueOf == null || numValueOf.intValue() >= 0))) {
                            z = false;
                        } else {
                            ur5 ur5Var2 = this.b.m;
                            while (true) {
                                int i3 = ur5Var2.d.get();
                                if (i3 != 0) {
                                    int i4 = i3 - 1000;
                                    if (ur5Var2.d.compareAndSet(i3, Math.max(i4, 0))) {
                                        if (i4 > ur5Var2.b) {
                                            z3 = true;
                                            break;
                                        }
                                    }
                                }
                                z3 = false;
                                break;
                            }
                            z = !z3;
                        }
                        mt0 mt0Var11 = this.b;
                        if (mt0Var11.f.a <= this.a.d + 1 || z) {
                            z2 = false;
                        } else if (numValueOf == null) {
                            if (zContains2) {
                                nanos = (long) (mt0.H.nextDouble() * mt0Var11.x);
                                mt0 mt0Var12 = this.b;
                                double d = mt0Var12.x;
                                li liVar2 = mt0Var12.f;
                                mt0Var12.x = Math.min((long) (d * liVar2.d), liVar2.c);
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else if (numValueOf.intValue() >= 0) {
                            nanos = TimeUnit.MILLISECONDS.toNanos(numValueOf.intValue());
                            mt0 mt0Var13 = this.b;
                            mt0Var13.x = mt0Var13.f.b;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        t12Var = new t12(nanos, z2);
                    }
                    if (t12Var.a) {
                        zh5 zh5VarK2 = this.b.k(this.a.d + 1, false);
                        if (zh5VarK2 == null) {
                            return;
                        }
                        synchronized (this.b.i) {
                            mt0Var = this.b;
                            p71Var = new p71(mt0Var.i);
                            mt0Var.v = p71Var;
                        }
                        p71Var.a(mt0Var.d.schedule(new uq3(this, p71Var, zh5VarK2), t12Var.b, TimeUnit.NANOSECONDS));
                        return;
                    }
                }
            }
        }
        mt0 mt0Var14 = this.b;
        nq3 nq3VarA3 = mt0Var14.a(this.a);
        if (nq3VarA3 != null) {
            mt0Var14.b.execute(nq3VarA3);
        }
        if (this.b.o.f == this.a) {
            this.b.n(lg2Var, ug3Var, jg1Var);
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void b(jg1 jg1Var) {
        int i;
        int i2;
        if (this.a.d > 0) {
            mr mrVar = mt0.E;
            jg1Var.a(mrVar);
            jg1Var.b(mrVar, String.valueOf(this.a.d));
        }
        mt0 mt0Var = this.b;
        zh5 zh5Var = this.a;
        mr mrVar2 = mt0.E;
        nq3 nq3VarA = mt0Var.a(zh5Var);
        if (nq3VarA != null) {
            mt0Var.b.execute(nq3VarA);
        }
        if (this.b.o.f == this.a) {
            ur5 ur5Var = this.b.m;
            if (ur5Var != null) {
                do {
                    i = ur5Var.d.get();
                    i2 = ur5Var.a;
                    if (i == i2) {
                        break;
                    }
                } while (!ur5Var.d.compareAndSet(i, Math.min(ur5Var.c + i, i2)));
            }
            hj4 hj4Var = this.b.c;
            hj4Var.b.add((Runnable) gt0.a(new y53(this, jg1Var), "runnable is null"));
            hj4Var.a();
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void c(fq1 fq1Var) {
        dw2 dw2Var = this.b.o;
        gt0.f("Headers should be received prior to messages.", dw2Var.f != null);
        if (dw2Var.f == this.a) {
            hj4 hj4Var = this.b.c;
            hj4Var.b.add((Runnable) gt0.a(new bo4(this, fq1Var), "runnable is null"));
            hj4Var.a();
        } else {
            Logger logger = hi2.a;
            while (true) {
                InputStream inputStreamA = fq1Var.a();
                if (inputStreamA == null) {
                    return;
                } else {
                    hi2.e(inputStreamA);
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a() {
        if (this.b.isReady()) {
            hj4 hj4Var = this.b.c;
            hj4Var.b.add((Runnable) gt0.a(new ay4(this), "runnable is null"));
            hj4Var.a();
        }
    }
}
