package hk0;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w {
    public static s9 a(ud udVar) {
        try {
            Object obj = udVar.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (s9) obj;
        } catch (Throwable th) {
            throw cc.b(th);
        }
    }

    public static s9 b(tj tjVar) {
        try {
            Object obj = tjVar.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (s9) obj;
        } catch (Throwable th) {
            throw cc.b(th);
        }
    }

    public static Runnable c(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return runnable;
    }

    public static void d(qe qeVar) {
        try {
            Object obj = qeVar.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
        } catch (Throwable th) {
            throw cc.b(th);
        }
    }

    public static void e(xh xhVar) {
        try {
            Object obj = xhVar.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
        } catch (Throwable th) {
            throw cc.b(th);
        }
    }

    public static void f(Throwable th) {
        if (th == null) {
            cb cbVar = cc.a;
            th = new NullPointerException("onError called with a null Throwable.".concat(" Null values are generally not allowed in 3.x operators and sources."));
        } else if (!(th instanceof pn) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof e8)) {
            th = new tn(th);
        }
        th.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
