package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"kotlinx/coroutines/j2"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class i2 {
    @NotNull
    public static final a0 a(@Nullable f2 f2Var) {
        return j2.a(f2Var);
    }

    public static final void c(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        j2.c(coroutineContext, cancellationException);
    }

    public static final void d(@NotNull f2 f2Var, @NotNull String str, @Nullable Throwable th) {
        j2.d(f2Var, str, th);
    }

    @Nullable
    public static final Object g(@NotNull f2 f2Var, @NotNull Continuation<? super Unit> continuation) {
        return j2.g(f2Var, continuation);
    }

    public static final void h(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        j2.h(coroutineContext, cancellationException);
    }

    @NotNull
    public static final i1 j(@NotNull f2 f2Var, @NotNull i1 i1Var) {
        return j2.j(f2Var, i1Var);
    }

    public static final void k(@NotNull CoroutineContext coroutineContext) {
        j2.k(coroutineContext);
    }

    public static final void l(@NotNull f2 f2Var) {
        j2.l(f2Var);
    }

    @NotNull
    public static final f2 m(@NotNull CoroutineContext coroutineContext) {
        return j2.m(coroutineContext);
    }

    @NotNull
    public static final i1 n(@NotNull f2 f2Var, boolean z, @NotNull k2 k2Var) {
        return j2.n(f2Var, z, k2Var);
    }

    public static final boolean p(@NotNull CoroutineContext coroutineContext) {
        return j2.p(coroutineContext);
    }
}
