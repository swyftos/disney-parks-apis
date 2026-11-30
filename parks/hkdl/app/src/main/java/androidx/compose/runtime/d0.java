package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;
import p008k1.f2;
import p008k1.l3;
import p008k1.n3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"androidx/compose/runtime/e0", "androidx/compose/runtime/f0", "androidx/compose/runtime/g0", "androidx/compose/runtime/j0", "androidx/compose/runtime/k0"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class d0 {
    public static final <T> n3<T> a(StateFlow<? extends T> stateFlow, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        return g0.b(stateFlow, coroutineContext, composer, i6, i7);
    }

    public static final <T extends R, R> n3<R> b(ln0.i<? extends T> iVar, R r6, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        return g0.c(iVar, r6, coroutineContext, composer, i6, i7);
    }

    public static final m1.c<p008k1.k0> c() {
        return e0.b();
    }

    public static final <T> n3<T> d(l3<T> l3Var, Function0<? extends T> function0) {
        return e0.c(l3Var, function0);
    }

    public static final <T> n3<T> e(Function0<? extends T> function0) {
        return e0.d(function0);
    }

    public static final <T> SnapshotStateList<T> f() {
        return k0.a();
    }

    public static final <T> SnapshotStateList<T> g(T... tArr) {
        return k0.b(tArr);
    }

    public static final <T> o1<T> h(T t6, l3<T> l3Var) {
        return k0.c(t6, l3Var);
    }

    public static final <T> l3<T> j() {
        return j0.a();
    }

    public static final <T> n3<T> k(T t6, Object obj, Object obj2, Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        return f0.a(t6, obj, obj2, function2, composer, i6);
    }

    public static final <T> n3<T> l(T t6, Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        return f0.b(t6, function2, composer, i6);
    }

    public static final <T> n3<T> m(T t6, Object[] objArr, Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        return f0.c(t6, objArr, function2, composer, i6);
    }

    public static final <T> l3<T> n() {
        return j0.b();
    }

    public static final <T> n3<T> o(T t6, Composer composer, int i6) {
        return k0.e(t6, composer, i6);
    }

    public static final <T> ln0.i<T> p(Function0<? extends T> function0) {
        return g0.e(function0);
    }

    public static final <T> l3<T> q() {
        return j0.c();
    }

    public static final <T> SnapshotStateList<T> r(Collection<? extends T> collection) {
        return k0.f(collection);
    }
}
