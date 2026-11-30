package hk0;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vp extends sn {
    public final vi a;
    public final boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable g;
    public boolean j;
    public final AtomicReference c = new AtomicReference(null);
    public final AtomicReference b = new AtomicReference();
    public final AtomicBoolean h = new AtomicBoolean();
    public final vo i = new vo(this);

    public vp(int i, boolean z) {
        this.a = new vi(i);
        this.d = z;
    }

    public static vp p() {
        return new vp(fl.a, true);
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (this.f || this.e) {
            p4Var.b();
        }
    }

    @Override // hk0.qo
    public final void n(rm rmVar) {
        if (this.h.get() || !this.h.compareAndSet(false, true)) {
            IllegalStateException illegalStateException = new IllegalStateException("Only a single observer allowed.");
            rmVar.a(ek.INSTANCE);
            rmVar.onError(illegalStateException);
        } else {
            rmVar.a(this.i);
            this.b.lazySet(rmVar);
            if (this.e) {
                this.b.lazySet(null);
            } else {
                q();
            }
        }
    }

    @Override // hk0.rm
    public final void onComplete() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        Runnable runnable = (Runnable) this.c.get();
        if (runnable != null && a0.d1.a(this.c, runnable, (Object) null)) {
            runnable.run();
        }
        q();
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        cc.a(th, "onError called with a null Throwable.");
        if (this.f || this.e) {
            w.f(th);
            return;
        }
        this.g = th;
        this.f = true;
        Runnable runnable = (Runnable) this.c.get();
        if (runnable != null && a0.d1.a(this.c, runnable, (Object) null)) {
            runnable.run();
        }
        q();
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        cc.a(obj, "onNext called with a null value.");
        if (this.f || this.e) {
            return;
        }
        this.a.a(obj);
        q();
    }

    public final void q() {
        Throwable th;
        if (this.i.getAndIncrement() != 0) {
            return;
        }
        rm rmVar = (rm) this.b.get();
        int iAddAndGet = 1;
        int iAddAndGet2 = 1;
        while (rmVar == null) {
            iAddAndGet2 = this.i.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                rmVar = (rm) this.b.get();
            }
        }
        if (this.j) {
            vi viVar = this.a;
            boolean z = this.d;
            while (!this.e) {
                boolean z2 = this.f;
                if (!z && z2 && (th = this.g) != null) {
                    this.b.lazySet(null);
                    viVar.clear();
                    rmVar.onError(th);
                    return;
                }
                rmVar.onNext(null);
                if (z2) {
                    this.b.lazySet(null);
                    Throwable th2 = this.g;
                    if (th2 != null) {
                        rmVar.onError(th2);
                        return;
                    } else {
                        rmVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.b.lazySet(null);
            return;
        }
        vi viVar2 = this.a;
        boolean z3 = this.d;
        boolean z4 = true;
        int iAddAndGet3 = 1;
        while (!this.e) {
            boolean z5 = this.f;
            Object objD = this.a.d();
            boolean z6 = objD == null;
            if (z5) {
                if (!z3 && z4) {
                    Throwable th3 = this.g;
                    if (th3 != null) {
                        this.b.lazySet(null);
                        viVar2.clear();
                        rmVar.onError(th3);
                        return;
                    }
                    z4 = false;
                }
                if (z6) {
                    this.b.lazySet(null);
                    Throwable th4 = this.g;
                    if (th4 != null) {
                        rmVar.onError(th4);
                        return;
                    } else {
                        rmVar.onComplete();
                        return;
                    }
                }
            }
            if (z6) {
                iAddAndGet3 = this.i.addAndGet(-iAddAndGet3);
                if (iAddAndGet3 == 0) {
                    return;
                }
            } else {
                rmVar.onNext(objD);
            }
        }
        this.b.lazySet(null);
        viVar2.clear();
    }
}
