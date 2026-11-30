package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum d04 implements gc0 {
    DISPOSED;

    public static boolean a(gc0 gc0Var) {
        return gc0Var == DISPOSED;
    }

    public static boolean b(AtomicReference atomicReference, gc0 gc0Var) {
        gc0 gc0Var2;
        do {
            gc0Var2 = (gc0) atomicReference.get();
            if (gc0Var2 == DISPOSED) {
                if (gc0Var == null) {
                    return false;
                }
                gc0Var.c();
                return false;
            }
        } while (!a0.d1.a(atomicReference, gc0Var2, gc0Var));
        if (gc0Var2 == null) {
            return true;
        }
        gc0Var2.c();
        return true;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return true;
    }

    public static boolean a(AtomicReference atomicReference, gc0 gc0Var) {
        gc0 gc0Var2;
        do {
            gc0Var2 = (gc0) atomicReference.get();
            if (gc0Var2 == DISPOSED) {
                if (gc0Var == null) {
                    return false;
                }
                gc0Var.c();
                return false;
            }
        } while (!a0.d1.a(atomicReference, gc0Var2, gc0Var));
        return true;
    }

    public static boolean c(AtomicReference atomicReference, gc0 gc0Var) {
        Objects.requireNonNull(gc0Var, "d is null");
        if (a0.d1.a(atomicReference, (Object) null, gc0Var)) {
            return true;
        }
        gc0Var.c();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        ud0.g(new x31("Disposable already set!"));
        return false;
    }

    public static void a(AtomicReference atomicReference) {
        gc0 gc0Var;
        gc0 gc0Var2 = (gc0) atomicReference.get();
        d04 d04Var = DISPOSED;
        if (gc0Var2 == d04Var || (gc0Var = (gc0) atomicReference.getAndSet(d04Var)) == d04Var || gc0Var == null) {
            return;
        }
        gc0Var.c();
    }

    public static boolean a(gc0 gc0Var, gc0 gc0Var2) {
        if (gc0Var2 == null) {
            ud0.g(new NullPointerException("next is null"));
            return false;
        }
        if (gc0Var == null) {
            return true;
        }
        gc0Var2.c();
        ud0.g(new x31("Disposable already set!"));
        return false;
    }
}
