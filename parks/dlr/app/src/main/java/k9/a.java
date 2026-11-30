package k9;

import androidx.coroutines.f0;
import androidx.coroutines.q0;
import d9.PagingState;
import d9.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"k9/b"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class a {
    @Nullable
    public static final <Value> Integer a(@NotNull PagingState<Integer, Value> pagingState) {
        return b.a(pagingState);
    }

    public static final int b(@NotNull o0.a<Integer> aVar, int i) {
        return b.b(aVar, i);
    }

    public static final int c(@NotNull o0.a<Integer> aVar, int i, int i2) {
        return b.c(aVar, i, i2);
    }

    @Nullable
    public static final <Value> Object d(@NotNull o0.a<Integer> aVar, @NotNull q0 q0Var, int i, @NotNull Function3<? super q0, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> function3, @NotNull Continuation<? super o0.b<Integer, Value>> continuation) {
        return b.d(aVar, q0Var, i, function3, continuation);
    }

    @Nullable
    public static final Object e(@NotNull q0 q0Var, @NotNull f0 f0Var, @NotNull Continuation<? super Integer> continuation) {
        return b.e(q0Var, f0Var, continuation);
    }
}
