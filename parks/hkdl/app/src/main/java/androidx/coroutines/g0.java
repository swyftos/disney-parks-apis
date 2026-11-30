package androidx.coroutines;

import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"androidx/room/h0", "androidx/room/i0"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class g0 {
    public static final <R> Object a(f0 f0Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return i0.b(f0Var, function1, continuation);
    }

    public static final void b(f0 f0Var, f fVar) {
        h0.a(f0Var, fVar);
    }

    public static final void c(Set<Integer> set, Set<Integer> set2) {
        h0.b(set, set2);
    }

    public static final void d(f0 f0Var, f fVar) {
        h0.c(f0Var, fVar);
    }

    public static final <R> Object e(f0 f0Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return i0.e(f0Var, function1, continuation);
    }

    public static final <R> Object f(f0 f0Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return i0.f(f0Var, function1, continuation);
    }
}
