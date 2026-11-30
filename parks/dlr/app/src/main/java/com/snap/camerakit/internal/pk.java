package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pk extends AtomicReference implements ik3, gc0 {
    public static final la[] e = new la[0];
    public static final la[] f = new la[0];
    public final AtomicReference b;
    public Throwable d;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicReference c = new AtomicReference();

    public pk(AtomicReference atomicReference) {
        this.b = atomicReference;
        lazySet(e);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        for (la laVar : (la[]) get()) {
            laVar.a.a(obj);
        }
    }

    public final void b(la laVar) {
        la[] laVarArr;
        la[] laVarArr2;
        do {
            laVarArr = (la[]) get();
            int length = laVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (laVarArr[i] == laVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            laVarArr2 = e;
            if (length != 1) {
                laVarArr2 = new la[length - 1];
                System.arraycopy(laVarArr, 0, laVarArr2, 0, i);
                System.arraycopy(laVarArr, i + 1, laVarArr2, i, (length - i) - 1);
            }
        } while (!a0.d1.a(this, laVarArr, laVarArr2));
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.c, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == f;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        getAndSet(f);
        a0.d1.a(this.b, this, (Object) null);
        d04.a(this.c);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        Object obj = this.c.get();
        d04 d04Var = d04.DISPOSED;
        if (obj != d04Var) {
            this.d = th;
            this.c.lazySet(d04Var);
            for (la laVar : (la[]) getAndSet(f)) {
                laVar.a.a(th);
            }
            return;
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.c.lazySet(d04.DISPOSED);
        for (la laVar : (la[]) getAndSet(f)) {
            laVar.a.a();
        }
    }
}
