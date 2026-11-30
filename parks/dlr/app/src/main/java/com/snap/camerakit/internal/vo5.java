package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class vo5 extends z62 {
    public final ik3 a;
    public Object b;

    public vo5(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        lazySet(8);
        return 2;
    }

    public void b(Object obj) {
        d(obj);
    }

    public void c() {
        set(4);
        this.b = null;
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void d(Object obj) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        ik3 ik3Var = this.a;
        if (i == 8) {
            this.b = obj;
            lazySet(16);
            ik3Var.a((Object) null);
        } else {
            lazySet(2);
            ik3Var.a(obj);
        }
        if (get() != 4) {
            ik3Var.a();
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == 4;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.b;
        this.b = null;
        lazySet(32);
        return obj;
    }

    public void a(Throwable th) {
        if ((get() & 54) != 0) {
            ud0.g(th);
        } else {
            lazySet(2);
            this.a.a(th);
        }
    }

    public void a() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.a.a();
    }
}
