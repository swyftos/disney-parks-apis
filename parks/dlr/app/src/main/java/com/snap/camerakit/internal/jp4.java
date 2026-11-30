package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class jp4 {
    public static final kd4 a = new kd4(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final kd4 a() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        kd4 kd4Var = a;
        kd4 kd4Var2 = (kd4) atomicReference.getAndSet(kd4Var);
        if (kd4Var2 == kd4Var) {
            return new kd4();
        }
        if (kd4Var2 == null) {
            atomicReference.set(null);
            return new kd4();
        }
        atomicReference.set(kd4Var2.f);
        kd4Var2.f = null;
        kd4Var2.c = 0;
        return kd4Var2;
    }

    public static final void b(kd4 kd4Var) {
        vc0.j(kd4Var, "segment");
        if (kd4Var.f != null || kd4Var.g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (kd4Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        kd4 kd4Var2 = a;
        kd4 kd4Var3 = (kd4) atomicReference.getAndSet(kd4Var2);
        if (kd4Var3 == kd4Var2) {
            return;
        }
        int i = kd4Var3 != null ? kd4Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(kd4Var3);
            return;
        }
        kd4Var.f = kd4Var3;
        kd4Var.b = 0;
        kd4Var.c = i + ConstantsKt.DEFAULT_BUFFER_SIZE;
        atomicReference.set(kd4Var);
    }
}
