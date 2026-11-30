package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class qx0 {
    public static void a(AtomicReference atomicReference, gc0 gc0Var, Class cls) {
        Objects.requireNonNull(gc0Var, "next is null");
        if (a0.d1.a(atomicReference, (Object) null, gc0Var)) {
            return;
        }
        gc0Var.c();
        if (atomicReference.get() != d04.DISPOSED) {
            String name = cls.getName();
            ud0.g(new x31("It is not allowed to subscribe with a(n) " + name + " multiple times. Please create a fresh instance of " + name + " and subscribe that to the target source instead."));
        }
    }
}
