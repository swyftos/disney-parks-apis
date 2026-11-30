package zm0;

import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"zm0/l", "zm0/m", "zm0/n", "zm0/o", "zm0/q", "zm0/t", "zm0/u", "zm0/v", "zm0/w", "zm0/x", "zm0/y", "zm0/z", "zm0/a0", "zm0/b0"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class k {
    @NotNull
    public static final <T> i<T> A(@NotNull i<? extends T> iVar) {
        return a0.a(iVar);
    }

    @Nullable
    public static final <T> Object B(@NotNull i<? extends T> iVar, @NotNull Continuation<? super T> continuation) {
        return y.a(iVar, continuation);
    }

    @Nullable
    public static final <T> Object C(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return y.b(iVar, function2, continuation);
    }

    @Nullable
    public static final <T> Object D(@NotNull i<? extends T> iVar, @NotNull Continuation<? super T> continuation) {
        return y.c(iVar, continuation);
    }

    @Nullable
    public static final <T> Object E(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return y.d(iVar, function2, continuation);
    }

    @NotNull
    public static final ym0.x<Unit> F(@NotNull kotlinx.coroutines.p0 p0Var, long j) {
        return q.e(p0Var, j);
    }

    @NotNull
    public static final <T, R> i<R> G(@NotNull i<? extends T> iVar, int i, @NotNull Function2<? super T, ? super Continuation<? super i<? extends R>>, ? extends Object> function2) {
        return x.a(iVar, i, function2);
    }

    @NotNull
    public static final <T> i<T> I(@NotNull i<? extends i<? extends T>> iVar) {
        return x.c(iVar);
    }

    @NotNull
    public static final <T> i<T> J(@NotNull i<? extends i<? extends T>> iVar, int i) {
        return x.d(iVar, i);
    }

    @NotNull
    public static final <T> i<T> K(@BuilderInference @NotNull Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return l.e(function2);
    }

    @JvmName(name = "flowCombine")
    @NotNull
    public static final <T1, T2, R> i<R> L(@NotNull i<? extends T1> iVar, @NotNull i<? extends T2> iVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return b0.f(iVar, iVar2, function3);
    }

    @NotNull
    public static final <T> i<T> M(T t) {
        return l.f(t);
    }

    @NotNull
    public static final <T> i<T> N(@NotNull T... tArr) {
        return l.g(tArr);
    }

    @NotNull
    public static final <T> i<T> O(@NotNull i<? extends T> iVar, @NotNull CoroutineContext coroutineContext) {
        return o.f(iVar, coroutineContext);
    }

    @NotNull
    public static final <T> f2 P(@NotNull i<? extends T> iVar, @NotNull kotlinx.coroutines.p0 p0Var) {
        return n.d(iVar, p0Var);
    }

    @NotNull
    public static final <T, R> i<R> Q(@NotNull i<? extends T> iVar, @BuilderInference @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return x.e(iVar, function2);
    }

    @NotNull
    public static final <T> i<T> R(@NotNull Iterable<? extends i<? extends T>> iterable) {
        return x.f(iterable);
    }

    @NotNull
    public static final <T> i<T> S(@NotNull i<? extends T>... iVarArr) {
        return x.g(iVarArr);
    }

    @NotNull
    public static final <T> i<T> T(@NotNull i<? extends T> iVar, @NotNull Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return u.d(iVar, function3);
    }

    @NotNull
    public static final <T> i<T> U(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return a0.b(iVar, function2);
    }

    @NotNull
    public static final <T> i<T> V(@NotNull i<? extends T> iVar, @NotNull Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return u.e(iVar, function2);
    }

    @NotNull
    public static final <T> h0<T> W(@NotNull h0<? extends T> h0Var, @NotNull Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return z.e(h0Var, function2);
    }

    @NotNull
    public static final <T> i<T> X(@NotNull ym0.x<? extends T> xVar) {
        return m.e(xVar);
    }

    @NotNull
    public static final <T> i<T> Y(@NotNull i<? extends T> iVar, @NotNull Function4<? super j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
        return v.e(iVar, function4);
    }

    @NotNull
    public static final <T, R> i<R> Z(@NotNull i<? extends T> iVar, R r, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return a0.c(iVar, r, function3);
    }

    @NotNull
    public static final <T> i<T> a(@NotNull Iterable<? extends T> iterable) {
        return l.a(iterable);
    }

    @NotNull
    public static final <T> i<T> a0(@NotNull i<? extends T> iVar, long j) {
        return q.f(iVar, j);
    }

    @NotNull
    public static final <T> h0<T> b(@NotNull c0<T> c0Var) {
        return z.a(c0Var);
    }

    @NotNull
    public static final <T, R> i<R> b0(@NotNull i<? extends T> iVar, R r, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return a0.d(iVar, r, function3);
    }

    @NotNull
    public static final <T> StateFlow<T> c(@NotNull d0<T> d0Var) {
        return z.b(d0Var);
    }

    @NotNull
    public static final <T> h0<T> c0(@NotNull i<? extends T> iVar, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull n0 n0Var, int i) {
        return z.f(iVar, p0Var, n0Var, i);
    }

    @NotNull
    public static final <T> i<T> d(@NotNull i<? extends T> iVar, int i, @NotNull ym0.a aVar) {
        return o.a(iVar, i, aVar);
    }

    @NotNull
    public static final <T> StateFlow<T> e0(@NotNull i<? extends T> iVar, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull n0 n0Var, T t) {
        return z.h(iVar, p0Var, n0Var, t);
    }

    @NotNull
    public static final <T> i<T> f(@BuilderInference @NotNull Function2<? super ym0.v<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return l.b(function2);
    }

    @NotNull
    public static final <T> i<T> f0(@NotNull i<? extends T> iVar, int i) {
        return w.e(iVar, i);
    }

    @NotNull
    public static final <T> i<T> g(@NotNull i<? extends T> iVar) {
        return o.c(iVar);
    }

    @NotNull
    public static final <T> i<T> g0(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return w.f(iVar, function2);
    }

    @NotNull
    public static final <T> i<T> h(@NotNull i<? extends T> iVar, @NotNull Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return v.a(iVar, function3);
    }

    @NotNull
    public static final <T, R> i<R> h0(@NotNull i<? extends T> iVar, @BuilderInference @NotNull Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return x.h(iVar, function3);
    }

    @Nullable
    public static final <T> Object i(@NotNull i<? extends T> iVar, @NotNull j<? super T> jVar, @NotNull Continuation<? super Throwable> continuation) {
        return v.b(iVar, jVar, continuation);
    }

    @NotNull
    public static final <T> i<IndexedValue<T>> i0(@NotNull i<? extends T> iVar) {
        return a0.e(iVar);
    }

    @NotNull
    public static final <T> i<T> j(@BuilderInference @NotNull Function2<? super ym0.v<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return l.c(function2);
    }

    @Nullable
    public static final Object k(@NotNull i<?> iVar, @NotNull Continuation<? super Unit> continuation) {
        return n.a(iVar, continuation);
    }

    @Nullable
    public static final <T> Object l(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return n.b(iVar, function2, continuation);
    }

    @NotNull
    public static final <T1, T2, R> i<R> m(@NotNull i<? extends T1> iVar, @NotNull i<? extends T2> iVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return b0.b(iVar, iVar2, function3);
    }

    @NotNull
    public static final <T1, T2, T3, R> i<R> n(@NotNull i<? extends T1> iVar, @NotNull i<? extends T2> iVar2, @NotNull i<? extends T3> iVar3, @BuilderInference @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return b0.c(iVar, iVar2, iVar3, function4);
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> i<R> o(@NotNull i<? extends T1> iVar, @NotNull i<? extends T2> iVar2, @NotNull i<? extends T3> iVar3, @NotNull i<? extends T4> iVar4, @NotNull i<? extends T5> iVar5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return b0.d(iVar, iVar2, iVar3, iVar4, iVar5, function6);
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> i<R> p(@NotNull i<? extends T1> iVar, @NotNull i<? extends T2> iVar2, @NotNull i<? extends T3> iVar3, @NotNull i<? extends T4> iVar4, @BuilderInference @NotNull Function6<? super j<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> function6) {
        return b0.e(iVar, iVar2, iVar3, iVar4, function6);
    }

    @NotNull
    public static final <T> i<T> q(@NotNull i<? extends T> iVar) {
        return o.e(iVar);
    }

    @NotNull
    public static final <T> i<T> r(@NotNull ym0.x<? extends T> xVar) {
        return m.b(xVar);
    }

    @NotNull
    public static final <T> i<T> s(@NotNull i<? extends T> iVar, long j) {
        return q.b(iVar, j);
    }

    @NotNull
    public static final <T> i<T> t(@NotNull i<? extends T> iVar) {
        return t.e(iVar);
    }

    @NotNull
    public static final <T> i<T> u(@NotNull i<? extends T> iVar, int i) {
        return w.b(iVar, i);
    }

    @NotNull
    public static final <T> i<T> v(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return w.c(iVar, function2);
    }

    @Nullable
    public static final <T> Object w(@NotNull j<? super T> jVar, @NotNull ym0.x<? extends T> xVar, @NotNull Continuation<? super Unit> continuation) {
        return m.c(jVar, xVar, continuation);
    }

    @Nullable
    public static final <T> Object x(@NotNull j<? super T> jVar, @NotNull i<? extends T> iVar, @NotNull Continuation<? super Unit> continuation) {
        return n.c(jVar, iVar, continuation);
    }

    @NotNull
    public static final <T> i<T> y() {
        return l.d();
    }

    public static final void z(@NotNull j<?> jVar) {
        u.b(jVar);
    }
}
