package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ei1 implements ik3, gc0 {
    public final ik3 a;
    public gc0 b;
    public boolean c;

    public ei1(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.c) {
            return;
        }
        if (this.b == null) {
            this.c = true;
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.a.c(m16.INSTANCE);
                try {
                    this.a.a((Throwable) nullPointerException);
                    return;
                } catch (Throwable th) {
                    lc4.a(th);
                    ud0.g(new xx2(Arrays.asList(nullPointerException, th)));
                    return;
                }
            } catch (Throwable th2) {
                lc4.a(th2);
                ud0.g(new xx2(Arrays.asList(nullPointerException, th2)));
                return;
            }
        }
        if (obj == null) {
            NullPointerException nullPointerExceptionA = z14.a("onNext called with a null value.");
            try {
                this.b.c();
                a((Throwable) nullPointerExceptionA);
                return;
            } catch (Throwable th3) {
                lc4.a(th3);
                a((Throwable) new xx2(Arrays.asList(nullPointerExceptionA, th3)));
                return;
            }
        }
        try {
            this.a.a(obj);
        } catch (Throwable th4) {
            lc4.a(th4);
            try {
                this.b.c();
                a(th4);
            } catch (Throwable th5) {
                lc4.a(th5);
                a((Throwable) new xx2(Arrays.asList(th4, th5)));
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            try {
                this.a.c(this);
            } catch (Throwable th) {
                lc4.a(th);
                this.c = true;
                try {
                    gc0Var.c();
                    ud0.g(th);
                } catch (Throwable th2) {
                    lc4.a(th2);
                    ud0.g(new xx2(Arrays.asList(th, th2)));
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.c) {
            ud0.g(th);
            return;
        }
        this.c = true;
        if (this.b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.a.c(m16.INSTANCE);
                try {
                    this.a.a((Throwable) new xx2(Arrays.asList(th, nullPointerException)));
                    return;
                } catch (Throwable th2) {
                    lc4.a(th2);
                    ud0.g(new xx2(Arrays.asList(th, nullPointerException, th2)));
                    return;
                }
            } catch (Throwable th3) {
                lc4.a(th3);
                ud0.g(new xx2(Arrays.asList(th, nullPointerException, th3)));
                return;
            }
        }
        if (th == null) {
            th = z14.a("onError called with a null Throwable.");
        }
        try {
            this.a.a(th);
        } catch (Throwable th4) {
            lc4.a(th4);
            ud0.g(new xx2(Arrays.asList(th, th4)));
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        if (this.b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.a.c(m16.INSTANCE);
                try {
                    this.a.a((Throwable) nullPointerException);
                    return;
                } catch (Throwable th) {
                    lc4.a(th);
                    ud0.g(new xx2(Arrays.asList(nullPointerException, th)));
                    return;
                }
            } catch (Throwable th2) {
                lc4.a(th2);
                ud0.g(new xx2(Arrays.asList(nullPointerException, th2)));
                return;
            }
        }
        try {
            this.a.a();
        } catch (Throwable th3) {
            lc4.a(th3);
            ud0.g(th3);
        }
    }
}
