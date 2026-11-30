package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d41 extends AtomicReference implements ts2, gc0 {
    public final k41 a;

    public d41(k41 k41Var) {
        this.a = k41Var;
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
        return d41.class.getSimpleName() + Constants.URL_TOKEN_CHARACTER_START + super.toString() + Constants.URL_TOKEN_CHARACTER_END;
    }
}
