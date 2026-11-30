package kotlinx.coroutines;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.Sequence;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001f\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b!\u0010\u0017\"\u0015\u0010$\u001a\u00020\u0001*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0015\u0010'\u001a\u00020\u0000*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lkotlinx/coroutines/f2;", "", "invokeImmediately", "Lkotlinx/coroutines/k2;", "handler", "Lkotlinx/coroutines/i1;", "n", "(Lkotlinx/coroutines/f2;ZLkotlinx/coroutines/k2;)Lkotlinx/coroutines/i1;", "parent", "Lkotlinx/coroutines/a0;", "a", "(Lkotlinx/coroutines/f2;)Lkotlinx/coroutines/a0;", "handle", "j", "(Lkotlinx/coroutines/f2;Lkotlinx/coroutines/i1;)Lkotlinx/coroutines/i1;", "", "g", "(Lkotlinx/coroutines/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "c", "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V", "l", "(Lkotlinx/coroutines/f2;)V", "k", "(Lkotlin/coroutines/CoroutineContext;)V", "", "message", "", "d", "(Lkotlinx/coroutines/f2;Ljava/lang/String;Ljava/lang/Throwable;)V", "h", "p", "(Lkotlin/coroutines/CoroutineContext;)Z", "isActive", "m", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/f2;", "job", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/JobKt")
@SourceDebugExtension({"SMAP\nJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,692:1\n1317#2,2:693\n1317#2,2:695\n1317#2,2:697\n1317#2,2:699\n*S KotlinDebug\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n*L\n520#1:693,2\n534#1:695,2\n628#1:697,2\n652#1:699,2\n*E\n"})
final /* synthetic */ class j2 {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        a(Object obj) {
            super(1, obj, k2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void a(Throwable th) {
            ((k2) ((CallableReference) this).receiver).v(th);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final a0 a(@Nullable f2 f2Var) {
        return new h2(f2Var);
    }

    public static /* synthetic */ a0 b(f2 f2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f2Var = null;
        }
        return i2.a(f2Var);
    }

    public static final void c(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        f2 f2Var = (f2) coroutineContext.get(f2.INSTANCE);
        if (f2Var != null) {
            f2Var.cancel(cancellationException);
        }
    }

    public static final void d(@NotNull f2 f2Var, @NotNull String str, @Nullable Throwable th) {
        f2Var.cancel(r1.a(str, th));
    }

    public static /* synthetic */ void e(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        i2.c(coroutineContext, cancellationException);
    }

    public static /* synthetic */ void f(f2 f2Var, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        i2.d(f2Var, str, th);
    }

    @Nullable
    public static final Object g(@NotNull f2 f2Var, @NotNull Continuation<? super Unit> continuation) {
        f2.a.b(f2Var, null, 1, null);
        Object objJoin = f2Var.join(continuation);
        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
    }

    public static final void h(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        Sequence<f2> children;
        f2 f2Var = (f2) coroutineContext.get(f2.INSTANCE);
        if (f2Var == null || (children = f2Var.getChildren()) == null) {
            return;
        }
        Iterator<f2> it = children.iterator();
        while (it.hasNext()) {
            it.next().cancel(cancellationException);
        }
    }

    public static /* synthetic */ void i(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        i2.h(coroutineContext, cancellationException);
    }

    @NotNull
    public static final i1 j(@NotNull f2 f2Var, @NotNull i1 i1Var) {
        return o(f2Var, false, new k1(i1Var), 1, null);
    }

    public static final void k(@NotNull CoroutineContext coroutineContext) {
        f2 f2Var = (f2) coroutineContext.get(f2.INSTANCE);
        if (f2Var != null) {
            i2.l(f2Var);
        }
    }

    public static final void l(@NotNull f2 f2Var) {
        if (!f2Var.isActive()) {
            throw f2Var.getCancellationException();
        }
    }

    @NotNull
    public static final f2 m(@NotNull CoroutineContext coroutineContext) {
        f2 f2Var = (f2) coroutineContext.get(f2.INSTANCE);
        if (f2Var != null) {
            return f2Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    @NotNull
    public static final i1 n(@NotNull f2 f2Var, boolean z, @NotNull k2 k2Var) {
        return f2Var instanceof l2 ? ((l2) f2Var).l0(z, k2Var) : f2Var.invokeOnCompletion(k2Var.u(), z, new a(k2Var));
    }

    public static /* synthetic */ i1 o(f2 f2Var, boolean z, k2 k2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return i2.n(f2Var, z, k2Var);
    }

    public static final boolean p(@NotNull CoroutineContext coroutineContext) {
        f2 f2Var = (f2) coroutineContext.get(f2.INSTANCE);
        if (f2Var != null) {
            return f2Var.isActive();
        }
        return true;
    }
}
