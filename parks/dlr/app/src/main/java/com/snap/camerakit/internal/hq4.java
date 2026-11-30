package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class hq4 extends AtomicLong implements mt3, at0 {
    public final ku3 a;
    public final lu b = new lu();

    public hq4(ku3 ku3Var) {
        this.a = ku3Var;
    }

    public void a() {
        e();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        lu luVar = this.b;
        luVar.getClass();
        d04.a((AtomicReference) luVar);
        i();
    }

    public final boolean c(Throwable th) {
        lu luVar;
        if (g()) {
            return false;
        }
        try {
            this.a.a(th);
            return true;
        } finally {
            luVar = this.b;
            luVar.getClass();
            d04.a((AtomicReference) luVar);
        }
    }

    public final void d(Throwable th) {
        if (f(th)) {
            return;
        }
        ud0.g(th);
    }

    public final void e() {
        if (g()) {
            return;
        }
        try {
            this.a.a();
        } finally {
            lu luVar = this.b;
            luVar.getClass();
            d04.a((AtomicReference) luVar);
        }
    }

    public boolean f(Throwable th) {
        return c(th);
    }

    public final boolean g() {
        return d04.a((gc0) this.b.get());
    }

    public void h() {
    }

    public void i() {
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return getClass().getSimpleName() + Constants.URL_TOKEN_CHARACTER_START + super.toString() + Constants.URL_TOKEN_CHARACTER_END;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this, j);
            h();
        }
    }

    public final void b(gc0 gc0Var) {
        lu luVar = this.b;
        luVar.getClass();
        d04.b(luVar, gc0Var);
    }
}
