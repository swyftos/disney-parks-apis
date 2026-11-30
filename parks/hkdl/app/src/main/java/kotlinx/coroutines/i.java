package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"kotlinx/coroutines/j", "kotlinx/coroutines/k"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class i {
    public static final <T> w0<T> a(p0 p0Var, CoroutineContext coroutineContext, r0 r0Var, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2) {
        return k.a(p0Var, coroutineContext, r0Var, function2);
    }

    public static final f2 c(p0 p0Var, CoroutineContext coroutineContext, r0 r0Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return k.c(p0Var, coroutineContext, r0Var, function2);
    }

    public static final <T> T e(CoroutineContext coroutineContext, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2) throws InterruptedException {
        return (T) j.a(coroutineContext, function2);
    }

    public static final <T> Object g(CoroutineContext coroutineContext, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return k.e(coroutineContext, function2, continuation);
    }
}
