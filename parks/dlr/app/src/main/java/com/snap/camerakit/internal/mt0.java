package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mt0 implements n63 {
    public static final mr E;
    public static final mr F;
    public static final lg2 G;
    public static final Random H;
    public final /* synthetic */ rp3 A;
    public final /* synthetic */ v41 B;
    public final /* synthetic */ x42 C;
    public final /* synthetic */ h31 D;
    public final rp3 a;
    public final Executor b;
    public final hj4 c;
    public final ScheduledExecutorService d;
    public final jg1 e;
    public final li f;
    public final jk0 g;
    public final boolean h;
    public final Object i;
    public final tx0 j;
    public final long k;
    public final long l;
    public final ur5 m;
    public final hc0 n;
    public volatile dw2 o;
    public final AtomicBoolean p;
    public final AtomicInteger q;
    public final AtomicInteger r;
    public tb2 s;
    public long t;
    public ir3 u;
    public p71 v;
    public p71 w;
    public long x;
    public lg2 y;
    public boolean z;

    static {
        xg xgVar = jg1.d;
        BitSet bitSet = hm0.d;
        E = new mr("grpc-previous-rpc-attempts", xgVar);
        F = new mr("grpc-retry-pushback-ms", xgVar);
        G = lg2.f.e("Stream thrown away because RetriableStream committed");
        H = new Random();
    }

    public mt0(h31 h31Var, rp3 rp3Var, jg1 jg1Var, v41 v41Var, li liVar, jk0 jk0Var, x42 x42Var) {
        this.D = h31Var;
        this.A = rp3Var;
        this.B = v41Var;
        this.C = x42Var;
        wn1 wn1Var = h31Var.b;
        tx0 tx0Var = wn1Var.W;
        long j = wn1Var.X;
        long j2 = wn1Var.Y;
        Executor executor = v41Var.b;
        executor = executor == null ? wn1Var.j : executor;
        ScheduledExecutorService scheduledExecutorServiceE = wn1Var.h.a.e();
        ur5 ur5Var = h31Var.a;
        this.c = new hj4(new r53());
        this.i = new Object();
        this.n = new hc0();
        this.o = new dw2(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
        this.p = new AtomicBoolean();
        this.q = new AtomicInteger();
        this.r = new AtomicInteger();
        this.a = rp3Var;
        this.j = tx0Var;
        this.k = j;
        this.l = j2;
        this.b = executor;
        this.d = scheduledExecutorServiceE;
        this.e = jg1Var;
        this.f = liVar;
        if (liVar != null) {
            this.x = liVar.b;
        }
        this.g = jk0Var;
        if (!(liVar == null || jk0Var == null)) {
            throw new IllegalArgumentException("Should not provide both retryPolicy and hedgingPolicy");
        }
        this.h = jk0Var != null;
        this.m = ur5Var;
    }

    public static void m(mt0 mt0Var, Integer num) {
        mt0Var.getClass();
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            mt0Var.r();
            return;
        }
        synchronized (mt0Var.i) {
            try {
                p71 p71Var = mt0Var.w;
                if (p71Var == null) {
                    return;
                }
                p71Var.c = true;
                ScheduledFuture scheduledFuture = p71Var.b;
                p71 p71Var2 = new p71(mt0Var.i);
                mt0Var.w = p71Var2;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                p71Var2.a(mt0Var.d.schedule(new sr1(mt0Var, p71Var2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final nq3 a(zh5 zh5Var) {
        List list;
        boolean z;
        Collection collectionSingleton;
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        synchronized (this.i) {
            try {
                if (this.o.f != null) {
                    return null;
                }
                Collection collection = this.o.c;
                dw2 dw2Var = this.o;
                gt0.f("Already committed", dw2Var.f == null);
                List list2 = dw2Var.b;
                if (dw2Var.c.contains(zh5Var)) {
                    list = null;
                    collectionSingleton = Collections.singleton(zh5Var);
                    z = true;
                } else {
                    list = list2;
                    z = false;
                    collectionSingleton = Collections.EMPTY_LIST;
                }
                this.o = new dw2(list, collectionSingleton, dw2Var.d, zh5Var, dw2Var.g, z, dw2Var.h, dw2Var.e);
                this.j.a.addAndGet(-this.t);
                p71 p71Var = this.v;
                boolean z2 = p71Var != null ? p71Var.c : false;
                if (p71Var != null) {
                    p71Var.c = true;
                    ScheduledFuture scheduledFuture3 = p71Var.b;
                    this.v = null;
                    scheduledFuture = scheduledFuture3;
                } else {
                    scheduledFuture = null;
                }
                p71 p71Var2 = this.w;
                if (p71Var2 != null) {
                    p71Var2.c = true;
                    ScheduledFuture scheduledFuture4 = p71Var2.b;
                    this.w = null;
                    scheduledFuture2 = scheduledFuture4;
                } else {
                    scheduledFuture2 = null;
                }
                return new nq3(this, collection, zh5Var, scheduledFuture, z2, scheduledFuture2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b(int i) {
        l(new ph5(i));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void c(int i) {
        dw2 dw2Var = this.o;
        if (dw2Var.a) {
            dw2Var.f.a.c(i);
        } else {
            l(new ib6(i));
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void d(lg2 lg2Var) {
        zh5 zh5Var;
        zh5 zh5Var2 = new zh5(0);
        zh5Var2.a = new nr3();
        nq3 nq3VarA = a(zh5Var2);
        if (nq3VarA != null) {
            synchronized (this.i) {
                this.o = this.o.e(zh5Var2);
            }
            nq3VarA.run();
            n(lg2Var, ug3.PROCESSED, new jg1());
            return;
        }
        synchronized (this.i) {
            try {
                if (this.o.c.contains(this.o.f)) {
                    zh5Var = this.o.f;
                } else {
                    this.y = lg2Var;
                    zh5Var = null;
                }
                dw2 dw2Var = this.o;
                this.o = new dw2(dw2Var.b, dw2Var.c, dw2Var.d, dw2Var.f, true, dw2Var.a, dw2Var.h, dw2Var.e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zh5Var != null) {
            zh5Var.a.d(lg2Var);
        }
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void e(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void f(ic2 ic2Var) {
        l(new h14(ic2Var));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void flush() {
        dw2 dw2Var = this.o;
        if (dw2Var.a) {
            dw2Var.f.a.flush();
        } else {
            l(new px4());
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void g(ir3 ir3Var) {
        p71 p71Var;
        ur5 ur5Var;
        this.u = ir3Var;
        lg2 lg2VarS = s();
        if (lg2VarS != null) {
            d(lg2VarS);
            return;
        }
        synchronized (this.i) {
            this.o.b.add(new tl2(this));
        }
        zh5 zh5VarK = k(0, false);
        if (zh5VarK == null) {
            return;
        }
        if (this.h) {
            synchronized (this.i) {
                try {
                    this.o = this.o.a(zh5VarK);
                    if (!p(this.o) || ((ur5Var = this.m) != null && ur5Var.d.get() <= ur5Var.b)) {
                        p71Var = null;
                    } else {
                        p71Var = new p71(this.i);
                        this.w = p71Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (p71Var != null) {
                p71Var.a(this.d.schedule(new sr1(this, p71Var), this.g.b, TimeUnit.NANOSECONDS));
            }
        }
        q(zh5VarK);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void h(hc0 hc0Var) {
        dw2 dw2Var;
        synchronized (this.i) {
            hc0Var.a(this.n, "closed");
            dw2Var = this.o;
        }
        if (dw2Var.f != null) {
            hc0 hc0Var2 = new hc0();
            dw2Var.f.a.h(hc0Var2);
            hc0Var.a(hc0Var2, "committed");
            return;
        }
        hc0 hc0Var3 = new hc0();
        for (zh5 zh5Var : dw2Var.c) {
            hc0 hc0Var4 = new hc0();
            zh5Var.a.h(hc0Var4);
            hc0Var3.a.add(String.valueOf(hc0Var4));
        }
        hc0Var.a(hc0Var3, "open");
    }

    @Override // com.snap.camerakit.internal.n63
    public final void i(hw1 hw1Var) {
        l(new un4(hw1Var));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final boolean isReady() {
        Iterator it = this.o.c.iterator();
        while (it.hasNext()) {
            if (((zh5) it.next()).a.isReady()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.n63
    public final void j(c66 c66Var) {
        l(new kb4(c66Var));
    }

    public final zh5 k(int i, boolean z) {
        int i2;
        do {
            i2 = this.r.get();
            if (i2 < 0) {
                return null;
            }
        } while (!this.r.compareAndSet(i2, i2 + 1));
        zh5 zh5Var = new zh5(i);
        ei eiVar = new ei(new nn0(this, zh5Var));
        jg1 jg1Var = this.e;
        jg1 jg1Var2 = new jg1();
        jg1Var2.c(jg1Var);
        if (i > 0) {
            jg1Var2.b(E, String.valueOf(i));
        }
        v41 v41Var = this.B;
        v41Var.getClass();
        ArrayList arrayList = new ArrayList(v41Var.f.size() + 1);
        arrayList.addAll(v41Var.f);
        arrayList.add(eiVar);
        nk0 nk0VarA = v41.a(v41Var);
        nk0VarA.f = Collections.unmodifiableList(arrayList);
        v41 v41Var2 = new v41(nk0VarA);
        d24[] d24VarArrG = hi2.g(v41Var2, i, z);
        x42 x42VarA = this.C.a();
        try {
            n63 n63VarC = this.D.b.G.c(this.A, jg1Var2, v41Var2, d24VarArrG);
            this.C.b(x42VarA);
            zh5Var.a = n63VarC;
            return zh5Var;
        } catch (Throwable th) {
            this.C.b(x42VarA);
            throw th;
        }
    }

    public final void l(ed0 ed0Var) {
        Collection collection;
        synchronized (this.i) {
            try {
                if (!this.o.a) {
                    this.o.b.add(ed0Var);
                }
                collection = this.o.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ed0Var.a((zh5) it.next());
        }
    }

    public final void n(lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        this.s = new tb2(lg2Var, ug3Var, jg1Var);
        if (this.r.addAndGet(IntCompanionObject.MIN_VALUE) == Integer.MIN_VALUE) {
            hj4 hj4Var = this.c;
            hj4Var.b.add((Runnable) gt0.a(new g30(this, lg2Var, ug3Var, jg1Var), "runnable is null"));
            hj4Var.a();
        }
    }

    public final void o(Object obj) {
        dw2 dw2Var = this.o;
        if (dw2Var.a) {
            dw2Var.f.a.e(this.a.d.a(obj));
        } else {
            l(new b8(this, obj));
        }
    }

    public final boolean p(dw2 dw2Var) {
        return dw2Var.f == null && dw2Var.e < this.g.a && !dw2Var.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        if (r0.hasNext() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        r4 = (com.snap.camerakit.internal.ed0) r0.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        if ((r4 instanceof com.snap.camerakit.internal.tl2) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ac, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        r4 = r8.o;
        r5 = r4.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b3, code lost:
    
        if (r5 == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b8, code lost:
    
        if (r4.g == false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(zh5 zh5Var) {
        int iMin;
        int i = 0;
        rs rsVar = null;
        boolean z = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.i) {
                try {
                    dw2 dw2Var = this.o;
                    zh5 zh5Var2 = dw2Var.f;
                    if (zh5Var2 == null || zh5Var2 == zh5Var) {
                        if (!dw2Var.g) {
                            if (i == dw2Var.b.size()) {
                                this.o = dw2Var.e(zh5Var);
                                if (!isReady()) {
                                    return;
                                } else {
                                    rsVar = new rs(this);
                                }
                            } else {
                                if (zh5Var.b) {
                                    return;
                                }
                                iMin = Math.min(i + n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER, dw2Var.b.size());
                                if (arrayList == null) {
                                    arrayList = new ArrayList(dw2Var.b.subList(i, iMin));
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(dw2Var.b.subList(i, iMin));
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = iMin;
        }
        if (rsVar != null) {
            hj4 hj4Var = this.c;
            hj4Var.b.add((Runnable) gt0.a(rsVar, "runnable is null"));
            hj4Var.a();
        } else {
            if (!z) {
                zh5Var.a.g(new z75(this, zh5Var));
            }
            zh5Var.a.d(this.o.f == zh5Var ? this.y : G);
        }
    }

    public final void r() {
        ScheduledFuture scheduledFuture;
        synchronized (this.i) {
            try {
                p71 p71Var = this.w;
                scheduledFuture = null;
                if (p71Var != null) {
                    p71Var.c = true;
                    ScheduledFuture scheduledFuture2 = p71Var.b;
                    this.w = null;
                    scheduledFuture = scheduledFuture2;
                }
                dw2 dw2Var = this.o;
                if (!dw2Var.h) {
                    dw2Var = new dw2(dw2Var.b, dw2Var.c, dw2Var.d, dw2Var.f, dw2Var.g, dw2Var.a, true, dw2Var.e);
                }
                this.o = dw2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final lg2 s() {
        qd1 qd1Var = this.D.b.H;
        synchronized (qd1Var.a) {
            try {
                lg2 lg2Var = qd1Var.c;
                if (lg2Var != null) {
                    return lg2Var;
                }
                qd1Var.b.add(this);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b() {
        l(new s75());
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void a() {
        l(new p16());
    }

    @Override // com.snap.camerakit.internal.n63
    public final void a(int i) {
        l(new nr5(i));
    }
}
