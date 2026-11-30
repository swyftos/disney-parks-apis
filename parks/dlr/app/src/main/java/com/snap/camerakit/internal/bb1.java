package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bb1 extends AtomicInteger implements ku3, at0 {
    public final ku3 a;
    public final lz1 b;
    public final nl3 c;
    public final AtomicLong d;
    public final int e;
    public final int f;
    public volatile boolean g;
    public volatile boolean h;
    public Throwable i;
    public at0 j;
    public Object k;
    public int l;

    public bb1(ku3 ku3Var, lz1 lz1Var, Object obj, int i) {
        this.a = ku3Var;
        this.b = lz1Var;
        this.k = obj;
        this.e = i;
        this.f = i - (i >> 2);
        nl3 nl3Var = new nl3(i);
        this.c = nl3Var;
        nl3Var.offer(obj);
        this.d = new AtomicLong();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.h) {
            return;
        }
        try {
            Object objA = this.b.a(this.k, obj);
            this.k = objA;
            this.c.offer(objA);
            c();
        } catch (Throwable th) {
            lc4.a(th);
            this.j.b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.g = true;
        this.j.b();
        if (getAndIncrement() == 0) {
            this.c.clear();
        }
    }

    public final void c() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        ku3 ku3Var = this.a;
        nl3 nl3Var = this.c;
        int i = this.f;
        int i2 = this.l;
        int iAddAndGet = 1;
        do {
            long j = this.d.get();
            long j2 = 0;
            while (j2 != j) {
                if (this.g) {
                    nl3Var.clear();
                    return;
                }
                boolean z = this.h;
                if (z && (th = this.i) != null) {
                    nl3Var.clear();
                    ku3Var.a(th);
                    return;
                }
                Object objPoll = nl3Var.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    ku3Var.a();
                    return;
                }
                if (z2) {
                    break;
                }
                ku3Var.a(objPoll);
                j2++;
                i2++;
                if (i2 == i) {
                    this.j.a(i);
                    i2 = 0;
                }
            }
            if (j2 == j && this.h) {
                Throwable th2 = this.i;
                if (th2 != null) {
                    nl3Var.clear();
                    ku3Var.a(th2);
                    return;
                } else if (nl3Var.isEmpty()) {
                    ku3Var.a();
                    return;
                }
            }
            if (j2 != 0) {
                vl3.d(this.d, j2);
            }
            this.l = i2;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.j, at0Var)) {
            this.j = at0Var;
            this.a.d(this);
            at0Var.a(this.e - 1);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.h) {
            ud0.g(th);
            return;
        }
        this.i = th;
        this.h = true;
        c();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.d, j);
            c();
        }
    }
}
