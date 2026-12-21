package W4;

import com.google.android.gms.common.internal.C2608m;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: W4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2005m {
    public static <TResult> TResult a(AbstractC2002j<TResult> abstractC2002j) throws ExecutionException, InterruptedException {
        C2608m.j();
        C2608m.h();
        C2608m.m(abstractC2002j, "Task must not be null");
        if (abstractC2002j.q()) {
            return (TResult) i(abstractC2002j);
        }
        p pVar = new p(null);
        j(abstractC2002j, pVar);
        pVar.c();
        return (TResult) i(abstractC2002j);
    }

    public static <TResult> TResult b(AbstractC2002j<TResult> abstractC2002j, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C2608m.j();
        C2608m.h();
        C2608m.m(abstractC2002j, "Task must not be null");
        C2608m.m(timeUnit, "TimeUnit must not be null");
        if (abstractC2002j.q()) {
            return (TResult) i(abstractC2002j);
        }
        p pVar = new p(null);
        j(abstractC2002j, pVar);
        if (pVar.d(j10, timeUnit)) {
            return (TResult) i(abstractC2002j);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    public static <TResult> AbstractC2002j<TResult> c(Executor executor, Callable<TResult> callable) {
        C2608m.m(executor, "Executor must not be null");
        C2608m.m(callable, "Callback must not be null");
        N n10 = new N();
        executor.execute(new O(n10, callable));
        return n10;
    }

    public static <TResult> AbstractC2002j<TResult> d() {
        N n10 = new N();
        n10.w();
        return n10;
    }

    public static <TResult> AbstractC2002j<TResult> e(Exception exc) {
        N n10 = new N();
        n10.u(exc);
        return n10;
    }

    public static <TResult> AbstractC2002j<TResult> f(TResult tresult) {
        N n10 = new N();
        n10.v(tresult);
        return n10;
    }

    public static AbstractC2002j<Void> g(Collection<? extends AbstractC2002j<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return f(null);
        }
        Iterator<? extends AbstractC2002j<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        N n10 = new N();
        r rVar = new r(collection.size(), n10);
        Iterator<? extends AbstractC2002j<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            j(it2.next(), rVar);
        }
        return n10;
    }

    public static AbstractC2002j<Void> h(AbstractC2002j<?>... abstractC2002jArr) {
        return (abstractC2002jArr == null || abstractC2002jArr.length == 0) ? f(null) : g(Arrays.asList(abstractC2002jArr));
    }

    private static Object i(AbstractC2002j abstractC2002j) throws ExecutionException {
        if (abstractC2002j.r()) {
            return abstractC2002j.n();
        }
        if (abstractC2002j.p()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC2002j.m());
    }

    private static void j(AbstractC2002j abstractC2002j, q qVar) {
        Executor executor = C2004l.f12691b;
        abstractC2002j.i(executor, qVar);
        abstractC2002j.f(executor, qVar);
        abstractC2002j.a(executor, qVar);
    }
}
