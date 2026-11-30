package d9;

import androidx.coroutines.f0;
import androidx.coroutines.q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import w8.PagingState;
import w8.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"d9/b"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final <Value> Integer a(PagingState<Integer, Value> pagingState) {
        return b.a(pagingState);
    }

    public static final int b(o0.a<Integer> aVar, int i) {
        return b.b(aVar, i);
    }

    public static final int c(o0.a<Integer> aVar, int i, int i2) {
        return b.c(aVar, i, i2);
    }

    public static final <Value> Object d(o0.a<Integer> aVar, q0 q0Var, int i, Function3<? super q0, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> function3, Continuation<? super o0.b<Integer, Value>> continuation) {
        return b.d(aVar, q0Var, i, function3, continuation);
    }

    public static final Object e(q0 q0Var, f0 f0Var, Continuation<? super Integer> continuation) {
        return b.e(q0Var, f0Var, continuation);
    }
}
