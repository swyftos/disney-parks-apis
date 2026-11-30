package androidx.coroutines;

import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"androidx/room/h0", "androidx/room/i0"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class g0 {
    @Nullable
    public static final <R> Object a(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return i0.b(f0Var, function1, continuation);
    }

    public static final void b(@NotNull f0 f0Var, @NotNull f fVar) {
        h0.a(f0Var, fVar);
    }

    public static final void c(@NotNull Set<Integer> set, @NotNull Set<Integer> set2) {
        h0.b(set, set2);
    }

    public static final void d(@NotNull f0 f0Var, @NotNull f fVar) {
        h0.c(f0Var, fVar);
    }

    @Nullable
    public static final <R> Object e(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return i0.e(f0Var, function1, continuation);
    }

    @Nullable
    public static final <R> Object f(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return i0.f(f0Var, function1, continuation);
    }
}
