package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ud0 {
    public static volatile rr0 a;
    public static volatile uo0 b;
    public static volatile t81 c;
    public static volatile vy0 d;
    public static volatile wi1 e;

    public static y22 a(ut utVar) {
        t81 t81Var = c;
        if (t81Var == null) {
            return b(utVar);
        }
        try {
            t81Var.a(utVar);
            ks3 ks3Var = ks3.c;
            Objects.requireNonNull(ks3Var, "Scheduler Supplier result can't be null");
            return ks3Var;
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }

    public static y22 b(f72 f72Var) {
        try {
            Object obj = f72Var.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (y22) obj;
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }

    public static Runnable c(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return runnable;
    }

    public static void d(c9 c9Var) {
        wi1 wi1Var = e;
        if (wi1Var == null) {
            b(c9Var);
            return;
        }
        try {
            wi1Var.a(c9Var);
            Objects.requireNonNull(ks3.c, "Scheduler Supplier result can't be null");
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }

    public static void e(ui5 ui5Var) {
        uo0 uo0Var = b;
        if (uo0Var == null) {
            b(ui5Var);
            return;
        }
        try {
            uo0Var.a(ui5Var);
            Objects.requireNonNull(ks3.c, "Scheduler Supplier result can't be null");
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }

    public static void f(qs5 qs5Var) {
        vy0 vy0Var = d;
        if (vy0Var == null) {
            b(qs5Var);
            return;
        }
        try {
            vy0Var.a(qs5Var);
            Objects.requireNonNull(ks3.c, "Scheduler Supplier result can't be null");
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }

    public static void g(Throwable th) {
        rr0 rr0Var = a;
        if (th == null) {
            th = z14.a("onError called with a null Throwable.");
        } else if (!(th instanceof nr0) && !(th instanceof i16) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof xx2)) {
            th = new zv0(th);
        }
        if (rr0Var != null) {
            try {
                rr0Var.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
