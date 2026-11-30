package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class bz5 extends tg2 {
    public final ku3 a;
    public Object b;

    public bz5(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        Object obj;
        if (xc1.b(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.b) == null) {
                        return;
                    }
                    this.b = null;
                    ku3 ku3Var = this.a;
                    ku3Var.a(obj);
                    if (get() != 4) {
                        ku3Var.a();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    public void b(Object obj) {
        e(obj);
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void e(Object obj) {
        int i = get();
        while (i != 8) {
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                ku3 ku3Var = this.a;
                ku3Var.a(obj);
                if (get() != 4) {
                    ku3Var.a();
                    return;
                }
                return;
            }
            this.b = obj;
            if (compareAndSet(0, 1)) {
                return;
            }
            i = get();
            if (i == 4) {
                this.b = null;
                return;
            }
        }
        this.b = obj;
        lazySet(16);
        ku3 ku3Var2 = this.a;
        ku3Var2.a((Object) null);
        if (get() != 4) {
            ku3Var2.a();
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // com.snap.camerakit.internal.at0
    public void b() {
        set(4);
        this.b = null;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        lazySet(8);
        return 2;
    }
}
