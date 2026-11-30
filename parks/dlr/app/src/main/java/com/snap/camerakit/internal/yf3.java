package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yf3 implements zy2 {
    public final AtomicReference a;
    public final AtomicReference b;

    public yf3() {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.b = atomicReference2;
        q53 q53Var = new q53();
        atomicReference2.lazySet(q53Var);
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return ((q53) this.b.get()) == ((q53) this.a.get());
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        q53 q53Var = new q53(obj);
        ((q53) this.a.getAndSet(q53Var)).a(q53Var);
        return true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        q53 q53Var;
        q53 q53Var2 = (q53) this.b.get();
        q53 q53Var3 = (q53) q53Var2.get();
        if (q53Var3 != null) {
            Object obj = q53Var3.a;
            q53Var3.a = null;
            this.b.lazySet(q53Var3);
            return obj;
        }
        if (q53Var2 == ((q53) this.a.get())) {
            return null;
        }
        do {
            q53Var = (q53) q53Var2.get();
        } while (q53Var == null);
        Object obj2 = q53Var.a;
        q53Var.a = null;
        this.b.lazySet(q53Var);
        return obj2;
    }
}
