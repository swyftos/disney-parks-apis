package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aN\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\r\u001aZ\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aT\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/r0;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "c", "(Lkotlinx/coroutines/p0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "T", "Lkotlinx/coroutines/w0;", "a", "(Lkotlinx/coroutines/p0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/w0;", "e", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
@SourceDebugExtension({"SMAP\nBuilders.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,268:1\n91#2,5:269\n*S KotlinDebug\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n*L\n164#1:269,5\n*E\n"})
public final /* synthetic */ class k {
    public static final <T> w0<T> a(p0 p0Var, CoroutineContext coroutineContext, r0 r0Var, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2) {
        CoroutineContext coroutineContextK = j0.k(p0Var, coroutineContext);
        x0 n2Var = r0Var.isLazy() ? new n2(coroutineContextK, function2) : new x0(coroutineContextK, true);
        ((a) n2Var).R0(r0Var, n2Var, function2);
        return (w0<T>) n2Var;
    }

    public static /* synthetic */ w0 b(p0 p0Var, CoroutineContext coroutineContext, r0 r0Var, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            r0Var = r0.DEFAULT;
        }
        return i.a(p0Var, coroutineContext, r0Var, function2);
    }

    public static final f2 c(p0 p0Var, CoroutineContext coroutineContext, r0 r0Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        CoroutineContext coroutineContextK = j0.k(p0Var, coroutineContext);
        a o2Var = r0Var.isLazy() ? new o2(coroutineContextK, function2) : new y2(coroutineContextK, true);
        o2Var.R0(r0Var, o2Var, function2);
        return o2Var;
    }

    public static /* synthetic */ f2 d(p0 p0Var, CoroutineContext coroutineContext, r0 r0Var, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            r0Var = r0.DEFAULT;
        }
        return i.c(p0Var, coroutineContext, r0Var, function2);
    }

    public static final <T> Object e(CoroutineContext coroutineContext, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        Object objT0;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextJ = j0.j(context, coroutineContext);
        i2.k(coroutineContextJ);
        if (coroutineContextJ == context) {
            nn0.a0 a0Var = new nn0.a0(coroutineContextJ, continuation);
            objT0 = on0.b.d(a0Var, a0Var, function2);
        } else {
            ContinuationInterceptor.Companion key = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.areEqual(coroutineContextJ.get(key), context.get(key))) {
                o3 o3Var = new o3(coroutineContextJ, continuation);
                CoroutineContext context2 = o3Var.getContext();
                Object objI = nn0.l0.i(context2, null);
                try {
                    Object objD = on0.b.d(o3Var, o3Var, function2);
                    nn0.l0.f(context2, objI);
                    objT0 = objD;
                } catch (Throwable th) {
                    nn0.l0.f(context2, objI);
                    throw th;
                }
            } else {
                c1 c1Var = new c1(coroutineContextJ, continuation);
                on0.a.c(function2, c1Var, c1Var);
                objT0 = c1Var.T0();
            }
        }
        if (objT0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objT0;
    }
}
