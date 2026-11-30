package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dq4 extends z62 implements ik3, Runnable {
    public final ik3 a;
    public final ms1 b;
    public final int c;
    public t83 d;
    public gc0 e;
    public Throwable f;
    public volatile boolean g;
    public volatile boolean h;
    public int i;
    public boolean j;

    public dq4(ik3 ik3Var, ms1 ms1Var, int i) {
        this.a = ik3Var;
        this.b = ms1Var;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.g) {
            return;
        }
        if (this.i != 2) {
            this.d.offer(obj);
        }
        if (getAndIncrement() == 0) {
            this.b.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.e, gc0Var)) {
            this.e = gc0Var;
            if (gc0Var instanceof lp) {
                lp lpVar = (lp) gc0Var;
                int iA = lpVar.a(7);
                if (iA == 1) {
                    this.i = iA;
                    this.d = lpVar;
                    this.g = true;
                    this.a.c(this);
                    if (getAndIncrement() == 0) {
                        this.b.c(this);
                        return;
                    }
                    return;
                }
                if (iA == 2) {
                    this.i = iA;
                    this.d = lpVar;
                    this.a.c(this);
                    return;
                }
            }
            this.d = new iv3(this.c);
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.d.clear();
    }

    public final boolean d(boolean z, boolean z2, ik3 ik3Var) {
        if (this.h) {
            this.d.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f;
        if (th != null) {
            this.h = true;
            this.d.clear();
            ik3Var.a(th);
            this.b.c();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.h = true;
        ik3Var.a();
        this.b.c();
        return true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.h;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        return this.d.poll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.j) {
            int iAddAndGet = 1;
            while (!this.h) {
                boolean z = this.g;
                Throwable th = this.f;
                if (z && th != null) {
                    this.h = true;
                    this.a.a(this.f);
                    this.b.c();
                    return;
                }
                this.a.a((Object) null);
                if (z) {
                    this.h = true;
                    Throwable th2 = this.f;
                    if (th2 != null) {
                        this.a.a(th2);
                    } else {
                        this.a.a();
                    }
                    this.b.c();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            return;
        }
        t83 t83Var = this.d;
        ik3 ik3Var = this.a;
        int iAddAndGet2 = 1;
        while (!d(this.g, t83Var.isEmpty(), ik3Var)) {
            while (true) {
                boolean z2 = this.g;
                try {
                    Object objPoll = t83Var.poll();
                    boolean z3 = objPoll == null;
                    if (d(z2, z3, ik3Var)) {
                        return;
                    }
                    if (z3) {
                        break;
                    } else {
                        ik3Var.a(objPoll);
                    }
                } catch (Throwable th3) {
                    lc4.a(th3);
                    this.h = true;
                    this.e.c();
                    t83Var.clear();
                    ik3Var.a(th3);
                    this.b.c();
                    return;
                }
            }
            iAddAndGet2 = addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.g) {
            ud0.g(th);
            return;
        }
        this.f = th;
        this.g = true;
        if (getAndIncrement() == 0) {
            this.b.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        if (getAndIncrement() == 0) {
            this.b.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        this.j = true;
        return 2;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.c();
        this.b.c();
        if (this.j || getAndIncrement() != 0) {
            return;
        }
        this.d.clear();
    }
}
