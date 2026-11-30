package ro0;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.e3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.o3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0010\u001a\u00020\u0006\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runnable", "", "c", "(Lkotlinx/coroutines/l0;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "", "d", "(Lkotlinx/coroutines/l0;Lkotlin/coroutines/CoroutineContext;)Z", "T", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "result", "b", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "Lro0/i;", "e", "(Lro0/i;)Z", "Lro0/e0;", "a", "Lro0/e0;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,313:1\n293#1,5:321\n298#1,12:327\n310#1:395\n297#1:397\n298#1,12:399\n310#1:428\n207#2,7:314\n214#2,23:342\n237#2,2:375\n239#2:379\n217#2:380\n219#2:396\n1#3:326\n1#3:398\n1#3:429\n184#4,3:339\n187#4,14:381\n184#4,17:411\n184#4,17:430\n103#5,10:365\n114#5,2:377\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n278#1:321,5\n278#1:327,12\n278#1:395\n283#1:397\n283#1:399,12\n283#1:428\n278#1:314,7\n278#1:342,23\n278#1:375,2\n278#1:379\n278#1:380\n278#1:396\n278#1:326\n283#1:398\n278#1:339,3\n278#1:381,14\n283#1:411,17\n309#1:430,17\n278#1:365,10\n278#1:377,2\n*E\n"})
public final class j {

    @NotNull
    private static final e0 a = new e0("UNDEFINED");

    @JvmField
    @NotNull
    public static final e0 b = new e0("REUSABLE_CLAIMED");

    public static final <T> void b(@NotNull Continuation<? super T> continuation, @NotNull Object obj) throws b1 {
        if (!(continuation instanceof i)) {
            continuation.resumeWith(obj);
            return;
        }
        i iVar = (i) continuation;
        Object objB = kotlinx.coroutines.e0.b(obj);
        if (d(iVar.dispatcher, iVar.getContext())) {
            iVar._state = objB;
            iVar.resumeMode = 1;
            c(iVar.dispatcher, iVar.getContext(), iVar);
            return;
        }
        m1 m1VarB = e3.a.b();
        if (m1VarB.u0()) {
            iVar._state = objB;
            iVar.resumeMode = 1;
            m1VarB.m0(iVar);
            return;
        }
        m1VarB.o0(true);
        try {
            f2 f2Var = (f2) iVar.getContext().get(f2.INSTANCE);
            if (f2Var == null || f2Var.isActive()) {
                Continuation<T> continuation2 = iVar.continuation;
                Object obj2 = iVar.countOrElement;
                CoroutineContext context = continuation2.getContext();
                Object objI = l0.i(context, obj2);
                o3<?> o3VarM = objI != l0.a ? kotlinx.coroutines.j0.m(continuation2, context, objI) : null;
                try {
                    iVar.continuation.resumeWith(obj);
                    Unit unit = Unit.INSTANCE;
                    if (o3VarM == null || o3VarM.V0()) {
                        l0.f(context, objI);
                    }
                } catch (Throwable th) {
                    if (o3VarM == null || o3VarM.V0()) {
                        l0.f(context, objI);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationException = f2Var.getCancellationException();
                iVar.b(objB, cancellationException);
                Result.Companion companion = Result.Companion;
                iVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(cancellationException)));
            }
            while (m1VarB.H0()) {
            }
        } catch (Throwable th2) {
            try {
                iVar.f(th2);
            } finally {
                m1VarB.M(true);
            }
        }
    }

    public static final void c(@NotNull kotlinx.coroutines.l0 l0Var, @NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) throws b1 {
        try {
            l0Var.dispatch(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new b1(th, l0Var, coroutineContext);
        }
    }

    public static final boolean d(@NotNull kotlinx.coroutines.l0 l0Var, @NotNull CoroutineContext coroutineContext) throws b1 {
        try {
            return l0Var.isDispatchNeeded(coroutineContext);
        } catch (Throwable th) {
            throw new b1(th, l0Var, coroutineContext);
        }
    }

    public static final boolean e(@NotNull i<? super Unit> iVar) {
        Unit unit = Unit.INSTANCE;
        m1 m1VarB = e3.a.b();
        if (m1VarB.y0()) {
            return false;
        }
        if (m1VarB.u0()) {
            iVar._state = unit;
            iVar.resumeMode = 1;
            m1VarB.m0(iVar);
            return true;
        }
        m1VarB.o0(true);
        try {
            iVar.run();
            do {
            } while (m1VarB.H0());
        } catch (Throwable th) {
            try {
                iVar.f(th);
            } finally {
                m1VarB.M(true);
            }
        }
        return false;
    }
}
