package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "Lkotlinx/coroutines/d1;", "", "mode", "", "a", "(Lkotlinx/coroutines/d1;I)V", "Lkotlin/coroutines/Continuation;", "delegate", "", "undispatched", "d", "(Lkotlinx/coroutines/d1;Lkotlin/coroutines/Continuation;Z)V", "e", "(Lkotlinx/coroutines/d1;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 4 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,220:1\n184#1,17:238\n1#2:221\n236#3:222\n237#3,2:233\n239#3:237\n103#4,10:223\n114#4,2:235\n57#5,2:255\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n*L\n174#1:238,17\n162#1:222\n162#1:233,2\n162#1:237\n162#1:223,10\n162#1:235,2\n204#1:255,2\n*E\n"})
public final class e1 {
    public static final <T> void a(@NotNull d1<? super T> d1Var, int i) {
        Continuation<? super T> continuationC = d1Var.c();
        boolean z = i == 4;
        if (z || !(continuationC instanceof bn0.i) || b(i) != b(d1Var.resumeMode)) {
            d(d1Var, continuationC, z);
            return;
        }
        bn0.i iVar = (bn0.i) continuationC;
        l0 l0Var = iVar.dispatcher;
        CoroutineContext context = iVar.getContext();
        if (bn0.j.d(l0Var, context)) {
            bn0.j.c(l0Var, context, d1Var);
        } else {
            e(d1Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final <T> void d(@NotNull d1<? super T> d1Var, @NotNull Continuation<? super T> continuation, boolean z) {
        Object objE;
        Object objG = d1Var.g();
        Throwable thD = d1Var.d(objG);
        if (thD != null) {
            Result.Companion companion = Result.Companion;
            objE = ResultKt.createFailure(thD);
        } else {
            Result.Companion companion2 = Result.Companion;
            objE = d1Var.e(objG);
        }
        Object obj = Result.constructor-impl(objE);
        if (!z) {
            continuation.resumeWith(obj);
            return;
        }
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        bn0.i iVar = (bn0.i) continuation;
        Continuation<T> continuation2 = iVar.continuation;
        Object obj2 = iVar.countOrElement;
        CoroutineContext context = continuation2.getContext();
        Object objI = bn0.l0.i(context, obj2);
        o3<?> o3VarM = objI != bn0.l0.a ? j0.m(continuation2, context, objI) : null;
        try {
            iVar.continuation.resumeWith(obj);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (o3VarM == null || o3VarM.V0()) {
                bn0.l0.f(context, objI);
            }
        }
    }

    private static final void e(d1<?> d1Var) {
        m1 m1VarB = e3.a.b();
        if (m1VarB.p0()) {
            m1VarB.W(d1Var);
            return;
        }
        m1VarB.d0(true);
        try {
            d(d1Var, d1Var.c(), true);
            do {
            } while (m1VarB.z0());
        } catch (Throwable th) {
            try {
                d1Var.f(th);
            } finally {
                m1VarB.K(true);
            }
        }
    }
}
