package hk0;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b6 implements ra {
    public final Callable a;

    public b6(Callable callable) {
        this.a = callable;
    }

    public static b6 b(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return new b6(callable);
    }

    public final d5 a(vj vjVar) {
        return new d5(this, vjVar);
    }

    public final void c(t7 t7Var) {
        try {
            d(t7Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            gd.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final void d(t7 t7Var) {
        qn qnVarA = p4.a();
        t7Var.a((p4) qnVarA);
        if (qnVarA.c()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            Objects.requireNonNull(objCall, "The callable returned a null value");
            if (qnVarA.c()) {
                return;
            }
            t7Var.a(objCall);
        } catch (Throwable th) {
            gd.a(th);
            if (qnVarA.c()) {
                w.f(th);
            } else {
                t7Var.onError(th);
            }
        }
    }
}
