package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vk5 extends tg2 implements ku3 {
    public final ku3 a;
    public final zy2 b;
    public final jw1 c;
    public at0 d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable g;
    public final AtomicLong h = new AtomicLong();
    public boolean i;

    public vk5(ku3 ku3Var, int i, boolean z, jw1 jw1Var) {
        this.a = ku3Var;
        this.c = jw1Var;
        this.b = z ? new iv3(i) : new nl3(i);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.b.offer(obj)) {
            if (this.i) {
                this.a.a((Object) null);
                return;
            } else {
                f();
                return;
            }
        }
        this.d.b();
        i16 i16Var = new i16("Buffer is full");
        try {
            this.c.getClass();
        } catch (Throwable th) {
            lc4.a(th);
            i16Var.initCause(th);
        }
        a((Throwable) i16Var);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d.b();
        if (this.i || getAndIncrement() != 0) {
            return;
        }
        this.b.clear();
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.b.clear();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.d, at0Var)) {
            this.d = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    public final boolean e(boolean z, boolean z2, ku3 ku3Var) {
        if (this.e) {
            this.b.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.g;
        if (th != null) {
            this.b.clear();
            ku3Var.a(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        ku3Var.a();
        return true;
    }

    public final void f() {
        if (getAndIncrement() == 0) {
            zy2 zy2Var = this.b;
            ku3 ku3Var = this.a;
            int iAddAndGet = 1;
            while (!e(this.f, zy2Var.isEmpty(), ku3Var)) {
                long j = this.h.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.f;
                    Object objPoll = zy2Var.poll();
                    boolean z2 = objPoll == null;
                    if (e(z, z2, ku3Var)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    ku3Var.a(objPoll);
                    j2++;
                }
                if (j2 == j && e(this.f, zy2Var.isEmpty(), ku3Var)) {
                    return;
                }
                if (j2 != 0 && j != LongCompanionObject.MAX_VALUE) {
                    this.h.addAndGet(-j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        return this.b.poll();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.g = th;
        this.f = true;
        if (this.i) {
            this.a.a(th);
        } else {
            f();
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.f = true;
        if (this.i) {
            this.a.a();
        } else {
            f();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (this.i || !xc1.b(j)) {
            return;
        }
        vl3.b(this.h, j);
        f();
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        this.i = true;
        return 2;
    }
}
