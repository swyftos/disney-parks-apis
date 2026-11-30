package androidx.p000work;

import androidx.concurrent.futures.c;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.util.concurrent.p;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/r0;", "start", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "block", "Lcom/google/common/util/concurrent/p;", "j", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;)Lcom/google/common/util/concurrent/p;", "V", "Ljava/util/concurrent/Executor;", ResidentOffersDataFactory.EMPTY_STRING, "debugTag", "Lkotlin/Function0;", "f", "(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/google/common/util/concurrent/p;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class x {

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.ListenableFutureKt$launchFuture$1$2", f = "ListenableFuture.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ Function2<p0, Continuation<? super T>, Object> q;
        final /* synthetic */ c.a<T> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, c.a<T> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = function2;
            this.r = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, continuation);
            aVar.p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    p0 p0Var = (p0) this.p;
                    Function2<p0, Continuation<? super T>, Object> function2 = this.q;
                    this.o = 1;
                    obj = function2.invoke(p0Var, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.r.c(obj);
            } catch (CancellationException unused) {
                this.r.d();
            } catch (Throwable th2) {
                this.r.f(th2);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <V> p<V> f(@NotNull final Executor executor, @NotNull final String str, @NotNull final Function0<? extends V> function0) {
        Intrinsics.checkNotNullParameter(executor, "<this>");
        Intrinsics.checkNotNullParameter(str, "debugTag");
        Intrinsics.checkNotNullParameter(function0, "block");
        p<V> pVarA = c.a(new c.c() { // from class: androidx.work.s
            public final Object attachCompleter(c.a aVar) {
                return x.g(executor, str, function0, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(pVarA, "getFuture { completer ->… }\n        debugTag\n    }");
        return pVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Executor executor, String str, final Function0 function0, final c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: androidx.work.u
            @Override // java.lang.Runnable
            public final void run() {
                x.h(atomicBoolean);
            }
        }, k.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.v
            @Override // java.lang.Runnable
            public final void run() {
                x.i(atomicBoolean, aVar, function0);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, c.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(function0.invoke());
        } catch (Throwable th2) {
            aVar.f(th2);
        }
    }

    @NotNull
    public static final <T> p<T> j(@NotNull final CoroutineContext coroutineContext, @NotNull final r0 r0Var, @NotNull final Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        Intrinsics.checkNotNullParameter(r0Var, "start");
        Intrinsics.checkNotNullParameter(function2, "block");
        p<T> pVarA = c.a(new c.c() { // from class: androidx.work.t
            public final Object attachCompleter(c.a aVar) {
                return x.l(coroutineContext, r0Var, function2, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(pVarA, "getFuture { completer ->…owable)\n        }\n    }\n}");
        return pVarA;
    }

    public static /* synthetic */ p k(CoroutineContext coroutineContext, r0 r0Var, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            r0Var = r0.DEFAULT;
        }
        return j(coroutineContext, r0Var, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(CoroutineContext coroutineContext, r0 r0Var, Function2 function2, c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "completer");
        final f2 f2Var = coroutineContext.get(f2.f0);
        aVar.a(new Runnable() { // from class: androidx.work.w
            @Override // java.lang.Runnable
            public final void run() {
                x.m(f2Var);
            }
        }, k.INSTANCE);
        return i.d(q0.a(coroutineContext), (CoroutineContext) null, r0Var, new a(function2, aVar, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(f2 f2Var) {
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
