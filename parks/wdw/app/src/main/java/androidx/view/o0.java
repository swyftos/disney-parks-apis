package androidx.view;

import android.annotation.SuppressLint;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0097@¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/lifecycle/o0;", "T", "Landroidx/lifecycle/n0;", "Landroidx/lifecycle/g;", "target", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Landroidx/lifecycle/g;Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/lifecycle/m0;", "source", "Lkotlinx/coroutines/i1;", "a", "(Landroidx/lifecycle/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", ResidentOffersDataFactory.EMPTY_STRING, "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/g;", "b", "()Landroidx/lifecycle/g;", "setTarget$lifecycle_livedata", "(Landroidx/lifecycle/g;)V", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o0<T> implements n0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private g<T> target;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: androidx.lifecycle.o0$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", i = {}, l = {ReaderConnectionParams.DEFAULT_APDU_FRAGMENT_TIMER_TIMEOUT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ o0<T> p;
        final /* synthetic */ T q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(o0<T> o0Var, T t, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.p = o0Var;
            this.q = t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p0(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                g<T> gVarB = this.p.b();
                this.o = 1;
                if (gVarB.c(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.p.b().setValue(this.q);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.o0$b, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/i1;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/i1;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LiveDataScopeImpl$emitSource$2", f = "CoroutineLiveData.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0346b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super i1>, Object> {
        int o;
        final /* synthetic */ o0<T> p;
        final /* synthetic */ m0<T> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0346b(o0<T> o0Var, m0<T> m0Var, Continuation<? super C0346b> continuation) {
            super(2, continuation);
            this.p = o0Var;
            this.q = m0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0346b(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            g<T> gVarB = this.p.b();
            m0<T> m0Var = this.q;
            this.o = 1;
            Object objD = gVarB.d(m0Var, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super i1> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public o0(@NotNull g<T> gVar, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(gVar, "target");
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        this.target = gVar;
        this.coroutineContext = coroutineContext.plus(g1.c().getImmediate());
    }

    @Override // androidx.view.n0
    @Nullable
    public Object a(@NotNull m0<T> m0Var, @NotNull Continuation<? super i1> continuation) {
        return i.g(this.coroutineContext, new C0346b(this, m0Var, null), continuation);
    }

    @NotNull
    public final g<T> b() {
        return this.target;
    }

    @Override // androidx.view.n0
    @SuppressLint({"NullSafeMutableLiveData"})
    @Nullable
    public Object emit(T t, @NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(this.coroutineContext, new p0(this, t, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
