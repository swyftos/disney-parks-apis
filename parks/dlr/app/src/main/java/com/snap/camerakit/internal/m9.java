package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m9 extends AtomicReference implements gu, gc0 {
    public final j73 a;

    public m9(j73 j73Var) {
        this.a = j73Var;
    }

    public final void a() {
        gc0 gc0Var;
        Object obj = get();
        d04 d04Var = d04.DISPOSED;
        if (obj == d04Var || (gc0Var = (gc0) getAndSet(d04Var)) == d04Var) {
            return;
        }
        try {
            this.a.a();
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
        return m9.class.getSimpleName() + Constants.URL_TOKEN_CHARACTER_START + super.toString() + Constants.URL_TOKEN_CHARACTER_END;
    }
}
