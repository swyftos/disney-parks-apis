package X4;

import com.google.android.gms.common.internal.C0819m;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: X4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0769m {
    public static <TResult> TResult a(AbstractC0766j<TResult> abstractC0766j) throws ExecutionException, InterruptedException {
        C0819m.j();
        C0819m.h();
        C0819m.m(abstractC0766j, "Task must not be null");
        if (abstractC0766j.q()) {
            return (TResult) l(abstractC0766j);
        }
        q qVar = new q(null);
        m(abstractC0766j, qVar);
        qVar.c();
        return (TResult) l(abstractC0766j);
    }

    public static <TResult> TResult b(AbstractC0766j<TResult> abstractC0766j, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C0819m.j();
        C0819m.h();
        C0819m.m(abstractC0766j, "Task must not be null");
        C0819m.m(timeUnit, "TimeUnit must not be null");
        if (abstractC0766j.q()) {
            return (TResult) l(abstractC0766j);
        }
        q qVar = new q(null);
        m(abstractC0766j, qVar);
        if (qVar.d(j, timeUnit)) {
            return (TResult) l(abstractC0766j);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    public static <TResult> AbstractC0766j<TResult> c(Executor executor, Callable<TResult> callable) {
        C0819m.m(executor, "Executor must not be null");
        C0819m.m(callable, "Callback must not be null");
        O o = new O();
        executor.execute(new P(o, callable));
        return o;
    }

    public static <TResult> AbstractC0766j<TResult> d() {
        O o = new O();
        o.w();
        return o;
    }

    public static <TResult> AbstractC0766j<TResult> e(Exception exc) {
        O o = new O();
        o.u(exc);
        return o;
    }

    public static <TResult> AbstractC0766j<TResult> f(TResult tresult) {
        O o = new O();
        o.v(tresult);
        return o;
    }

    public static AbstractC0766j<Void> g(Collection<? extends AbstractC0766j<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return f(null);
        }
        Iterator<? extends AbstractC0766j<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        O o = new O();
        s sVar = new s(collection.size(), o);
        Iterator<? extends AbstractC0766j<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            m(it2.next(), sVar);
        }
        return o;
    }

    public static AbstractC0766j<Void> h(AbstractC0766j<?>... abstractC0766jArr) {
        return (abstractC0766jArr == null || abstractC0766jArr.length == 0) ? f(null) : g(Arrays.asList(abstractC0766jArr));
    }

    public static AbstractC0766j<List<AbstractC0766j<?>>> i(Collection<? extends AbstractC0766j<?>> collection) {
        return j(C0768l.a, collection);
    }

    public static AbstractC0766j<List<AbstractC0766j<?>>> j(Executor executor, Collection<? extends AbstractC0766j<?>> collection) {
        return (collection == null || collection.isEmpty()) ? f(Collections.EMPTY_LIST) : g(collection).l(executor, new C0771o(collection));
    }

    public static AbstractC0766j<List<AbstractC0766j<?>>> k(AbstractC0766j<?>... abstractC0766jArr) {
        return (abstractC0766jArr == null || abstractC0766jArr.length == 0) ? f(Collections.EMPTY_LIST) : i(Arrays.asList(abstractC0766jArr));
    }

    private static Object l(AbstractC0766j abstractC0766j) throws ExecutionException {
        if (abstractC0766j.r()) {
            return abstractC0766j.n();
        }
        if (abstractC0766j.p()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC0766j.m());
    }

    private static void m(AbstractC0766j abstractC0766j, r rVar) {
        Executor executor = C0768l.b;
        abstractC0766j.i(executor, rVar);
        abstractC0766j.f(executor, rVar);
        abstractC0766j.a(executor, rVar);
    }
}
