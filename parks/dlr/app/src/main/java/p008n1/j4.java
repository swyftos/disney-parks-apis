package p008n1;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.c;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"n1/k4", "n1/l4", "n1/m4", "n1/p4", "n1/q4"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class j4 {
    @NotNull
    public static final <T> v4<T> a(@NotNull StateFlow<? extends T> stateFlow, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i6, int i7) {
        return m4.b(stateFlow, coroutineContext, mVar, i6, i7);
    }

    @NotNull
    public static final <T extends R, R> v4<R> b(@NotNull i<? extends T> iVar, R r6, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i6, int i7) {
        return m4.c(iVar, r6, coroutineContext, mVar, i6, i7);
    }

    @NotNull
    public static final c<t0> c() {
        return k4.b();
    }

    @NotNull
    public static final <T> v4<T> d(@NotNull Function0<? extends T> function0) {
        return k4.c(function0);
    }

    @NotNull
    public static final <T> v4<T> e(@NotNull i4<T> i4Var, @NotNull Function0<? extends T> function0) {
        return k4.d(i4Var, function0);
    }

    @NotNull
    public static final <T> SnapshotStateList<T> f() {
        return q4.a();
    }

    @NotNull
    public static final <T> SnapshotStateList<T> g(@NotNull T... tArr) {
        return q4.b(tArr);
    }

    @NotNull
    public static final <T> b2<T> h(T t5, @NotNull i4<T> i4Var) {
        return q4.c(t5, i4Var);
    }

    @NotNull
    public static final <T> i4<T> j() {
        return p4.a();
    }

    @NotNull
    public static final <T> v4<T> k(T t5, @Nullable Object obj, @Nullable Object obj2, @NotNull Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i6) {
        return l4.a(t5, obj, obj2, function2, mVar, i6);
    }

    @NotNull
    public static final <T> v4<T> l(T t5, @NotNull Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i6) {
        return l4.b(t5, function2, mVar, i6);
    }

    @NotNull
    public static final <T> v4<T> m(T t5, @NotNull Object[] objArr, @NotNull Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i6) {
        return l4.c(t5, objArr, function2, mVar, i6);
    }

    @NotNull
    public static final <T> i4<T> n() {
        return p4.b();
    }

    @NotNull
    public static final <T> v4<T> o(T t5, @Nullable m mVar, int i6) {
        return q4.e(t5, mVar, i6);
    }

    @NotNull
    public static final <T> i<T> p(@NotNull Function0<? extends T> function0) {
        return m4.e(function0);
    }

    @NotNull
    public static final <T> i4<T> q() {
        return p4.c();
    }

    @NotNull
    public static final <T> SnapshotStateList<T> r(@NotNull Collection<? extends T> collection) {
        return q4.f(collection);
    }
}
