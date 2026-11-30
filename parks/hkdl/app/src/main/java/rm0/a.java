package rm0;

import java.util.concurrent.Callable;
import qm0.k;
import um0.b;
import vm0.d;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {
    private static volatile d<Callable<k>, k> a;
    private static volatile d<k, k> b;

    static <T, R> R a(d<T, R> dVar, T t) {
        try {
            return dVar.apply(t);
        } catch (Throwable th) {
            throw b.a(th);
        }
    }

    static k b(d<Callable<k>, k> dVar, Callable<k> callable) {
        k kVar = (k) a(dVar, callable);
        if (kVar != null) {
            return kVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    static k c(Callable<k> callable) {
        try {
            k kVarCall = callable.call();
            if (kVarCall != null) {
                return kVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw b.a(th);
        }
    }

    public static k d(Callable<k> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        d<Callable<k>, k> dVar = a;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static k e(k kVar) {
        if (kVar == null) {
            throw new NullPointerException("scheduler == null");
        }
        d<k, k> dVar = b;
        return dVar == null ? kVar : (k) a(dVar, kVar);
    }
}
