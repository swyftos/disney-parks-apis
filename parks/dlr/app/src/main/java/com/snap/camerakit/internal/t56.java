package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t56 implements Callable {
    public final Callable a;
    public final l2 b;

    public t56(Callable callable, l2 l2Var) {
        vc0.j(callable, "actualCallable");
        this.a = callable;
        this.b = l2Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            ds3 ds3Var = d45.a;
            d45.a.a(new du4(this.b));
            return this.a.call();
        } finally {
            d45.a.a(fk4.b);
        }
    }
}
