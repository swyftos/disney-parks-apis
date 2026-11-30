package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wp4 extends gr2 {
    public final ik3 a;
    public final Iterator b;
    public volatile boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    public wp4(ik3 ik3Var, Iterator it) {
        this.a = ik3Var;
        this.b = it;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        this.d = true;
        return 1;
    }

    public final void b() {
        while (!this.c) {
            try {
                Object next = this.b.next();
                Objects.requireNonNull(next, "The iterator returned a null value");
                this.a.a(next);
                if (this.c) {
                    return;
                }
                try {
                    if (!this.b.hasNext()) {
                        if (this.c) {
                            return;
                        }
                        this.a.a();
                        return;
                    }
                } catch (Throwable th) {
                    lc4.a(th);
                    this.a.a(th);
                    return;
                }
            } catch (Throwable th2) {
                lc4.a(th2);
                this.a.a(th2);
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c = true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.e = true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        if (this.e) {
            return null;
        }
        if (!this.f) {
            this.f = true;
        } else if (!this.b.hasNext()) {
            this.e = true;
            return null;
        }
        Object next = this.b.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        return next;
    }
}
