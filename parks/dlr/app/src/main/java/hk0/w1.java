package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w1 extends AtomicReference implements q9, p4 {
    public final rm a;

    public w1(rm rmVar) {
        this.a = rmVar;
    }

    public final void a(Throwable th) {
        Throwable nullPointerException;
        if (th == null) {
            cb cbVar = cc.a;
            nullPointerException = new NullPointerException("onError called with a null Throwable.".concat(" Null values are generally not allowed in 3.x operators and sources."));
        } else {
            nullPointerException = th;
        }
        if (c()) {
            w.f(th);
            return;
        }
        try {
            this.a.onError(nullPointerException);
        } finally {
            d9.a((AtomicReference) this);
        }
    }

    @Override // hk0.p4
    public final void b() {
        d9.a((AtomicReference) this);
    }

    public final boolean c() {
        return d9.a((p4) get());
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return String.format("%s{%s}", w1.class.getSimpleName(), super.toString());
    }
}
