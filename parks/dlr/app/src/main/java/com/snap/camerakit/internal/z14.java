package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class z14 {
    public static final er3 a = new er3();

    public static NullPointerException a(String str) {
        return new NullPointerException(str.concat(" Null values are generally not allowed in 3.x operators and sources."));
    }

    public static RuntimeException b(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }

    public static Throwable c(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        er3 er3Var = a;
        return th != er3Var ? (Throwable) atomicReference.getAndSet(er3Var) : th;
    }

    public static boolean d(AtomicReference atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = (Throwable) atomicReference.get();
            if (th2 == a) {
                return false;
            }
        } while (!a0.d1.a(atomicReference, th2, th2 == null ? th : new xx2(Arrays.asList(th2, th))));
        return true;
    }
}
