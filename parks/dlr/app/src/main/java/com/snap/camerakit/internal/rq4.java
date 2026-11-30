package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rq4 extends AtomicReference implements fg0, gc0 {
    public final p1 a;

    public rq4(p1 p1Var) {
        this.a = p1Var;
    }

    public final void a(Object obj) {
        gc0 gc0Var;
        Object obj2 = get();
        d04 d04Var = d04.DISPOSED;
        if (obj2 == d04Var || (gc0Var = (gc0) getAndSet(d04Var)) == d04Var) {
            return;
        }
        try {
            if (obj == null) {
                this.a.a(z14.a("onSuccess called with a null value."));
            } else {
                this.a.b(obj);
            }
            if (gc0Var != null) {
                gc0Var.c();
            }
        } catch (Throwable th) {
            if (gc0Var != null) {
                gc0Var.c();
            }
            throw th;
        }
    }

    public final boolean b(Throwable th) {
        gc0 gc0Var;
        Object obj = get();
        d04 d04Var = d04.DISPOSED;
        if (obj == d04Var || (gc0Var = (gc0) getAndSet(d04Var)) == d04Var) {
            return false;
        }
        try {
            this.a.a(th);
        } finally {
            if (gc0Var != null) {
                gc0Var.c();
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return rq4.class.getSimpleName() + Constants.URL_TOKEN_CHARACTER_START + super.toString() + Constants.URL_TOKEN_CHARACTER_END;
    }
}
