package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lkotlinx/coroutines/n;", "Lkotlinx/coroutines/m;", "handler", "", "c", "(Lkotlinx/coroutines/n;Lkotlinx/coroutines/m;)V", "Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/coroutines/p;", "b", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/i1;", "handle", "a", "(Lkotlinx/coroutines/n;Lkotlinx/coroutines/i1;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancellableContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n1#2:499\n*E\n"})
public final class r {
    public static final void a(@NotNull n<?> nVar, @NotNull i1 i1Var) {
        c(nVar, new j1(i1Var));
    }

    @NotNull
    public static final <T> p<T> b(@NotNull Continuation<? super T> continuation) {
        if (!(continuation instanceof bn0.i)) {
            return new p<>(continuation, 1);
        }
        p<T> pVarI = ((bn0.i) continuation).i();
        if (pVarI != null) {
            if (!pVarI.N()) {
                pVarI = null;
            }
            if (pVarI != null) {
                return pVarI;
            }
        }
        return new p<>(continuation, 2);
    }

    public static final <T> void c(@NotNull n<? super T> nVar, @NotNull m mVar) {
        if (!(nVar instanceof p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((p) nVar).G(mVar);
    }
}
