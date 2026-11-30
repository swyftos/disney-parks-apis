package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bs3 extends AtomicReference implements oj5, gc0 {
    public final ik3 a;

    public bs3(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.p75
    public final void a(Object obj) {
        if (obj != null) {
            if (d04.a((gc0) get())) {
                return;
            }
            this.a.a(obj);
        } else {
            NullPointerException nullPointerExceptionA = z14.a("onNext called with a null value.");
            if (b(nullPointerExceptionA)) {
                return;
            }
            ud0.g(nullPointerExceptionA);
        }
    }

    public final boolean b(Throwable th) {
        if (th == null) {
            th = z14.a("onError called with a null Throwable.");
        }
        if (d04.a((gc0) get())) {
            return false;
        }
        try {
            this.a.a(th);
            return true;
        } finally {
            d04.a((AtomicReference) this);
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
        return bs3.class.getSimpleName() + Constants.URL_TOKEN_CHARACTER_START + super.toString() + Constants.URL_TOKEN_CHARACTER_END;
    }

    @Override // com.snap.camerakit.internal.p75
    public final void a() {
        if (d04.a((gc0) get())) {
            return;
        }
        try {
            this.a.a();
        } finally {
            d04.a((AtomicReference) this);
        }
    }
}
