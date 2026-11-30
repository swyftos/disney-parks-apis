package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum xc1 implements at0 {
    CANCELLED;

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
    }

    public static boolean a(at0 at0Var, at0 at0Var2) {
        if (at0Var2 == null) {
            ud0.g(new NullPointerException("next is null"));
            return false;
        }
        if (at0Var == null) {
            return true;
        }
        at0Var2.b();
        ud0.g(new x31("Subscription already set!"));
        return false;
    }

    public static boolean b(long j) {
        if (j > 0) {
            return true;
        }
        ud0.g(new IllegalArgumentException(jx.a("n > 0 required but it was ", j)));
        return false;
    }

    public static boolean a(AtomicReference atomicReference, at0 at0Var) {
        Objects.requireNonNull(at0Var, "s is null");
        if (a0.d1.a(atomicReference, (Object) null, at0Var)) {
            return true;
        }
        at0Var.b();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        ud0.g(new x31("Subscription already set!"));
        return false;
    }

    public static void a(AtomicReference atomicReference) {
        at0 at0Var;
        at0 at0Var2 = (at0) atomicReference.get();
        xc1 xc1Var = CANCELLED;
        if (at0Var2 == xc1Var || (at0Var = (at0) atomicReference.getAndSet(xc1Var)) == xc1Var || at0Var == null) {
            return;
        }
        at0Var.b();
    }

    public static void a(AtomicReference atomicReference, AtomicLong atomicLong, at0 at0Var) {
        if (a(atomicReference, at0Var)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                at0Var.a(andSet);
            }
        }
    }

    public static void a(AtomicReference atomicReference, AtomicLong atomicLong, long j) {
        at0 at0Var = (at0) atomicReference.get();
        if (at0Var != null) {
            at0Var.a(j);
            return;
        }
        if (b(j)) {
            vl3.b(atomicLong, j);
            at0 at0Var2 = (at0) atomicReference.get();
            if (at0Var2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    at0Var2.a(andSet);
                }
            }
        }
    }
}
