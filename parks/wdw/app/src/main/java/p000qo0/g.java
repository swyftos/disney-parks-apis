package p000qo0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.k;
import kotlinx.coroutines.p0;
import oo0.t;
import oo0.v;
import oo0.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;
import wo0.h;
import wo0.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BA\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lqo0/g;", "T", "Lqo0/e;", "Lpo0/i;", "flow", "", "concurrency", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Loo0/a;", "onBufferOverflow", "<init>", "(Lpo0/i;ILkotlin/coroutines/CoroutineContext;ILoo0/a;)V", "j", "(Lkotlin/coroutines/CoroutineContext;ILoo0/a;)Lqo0/e;", "Lkotlinx/coroutines/p0;", "scope", "Loo0/x;", "n", "(Lkotlinx/coroutines/p0;)Loo0/x;", "Loo0/v;", "", "f", "(Loo0/v;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "()Ljava/lang/String;", "Lpo0/i;", "e", "I", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g<T> extends e<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final i<i<T>> flow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int concurrency;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a<T> implements j {
        final /* synthetic */ f2 a;
        final /* synthetic */ h b;
        final /* synthetic */ v<T> c;
        final /* synthetic */ a0<T> d;

        /* JADX INFO: renamed from: qo0.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", f = "Merge.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
        static final class C0025a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ i<T> p;
            final /* synthetic */ a0<T> q;
            final /* synthetic */ h r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0025a(i<? extends T> iVar, a0<T> a0Var, h hVar, Continuation<? super C0025a> continuation) {
                super(2, continuation);
                this.p = iVar;
                this.q = a0Var;
                this.r = hVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0025a(this.p, this.q, this.r, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        i<T> iVar = this.p;
                        a0<T> a0Var = this.q;
                        this.o = 1;
                        if (iVar.collect(a0Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.r.release();
                    this = Unit.INSTANCE;
                    return this;
                } catch (Throwable th) {
                    this.r.release();
                    throw th;
                }
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", f = "Merge.kt", i = {0, 0}, l = {62}, m = "emit", n = {"this", "inner"}, s = {"L$0", "L$1"})
        static final class b extends ContinuationImpl {
            Object o;
            Object p;
            /* synthetic */ Object q;
            final /* synthetic */ a<T> r;
            int s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.r = aVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.q = obj;
                this.s |= Integer.MIN_VALUE;
                return this.r.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(f2 f2Var, h hVar, v<? super T> vVar, a0<T> a0Var) {
            this.a = f2Var;
            this.b = hVar;
            this.c = vVar;
            this.d = a0Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // po0.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(i<? extends T> iVar, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i = bVar.s;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.s = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj = bVar.q;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bVar.s;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2Var = this.a;
                if (f2Var != null) {
                    i2.l(f2Var);
                }
                h hVar = this.b;
                bVar.o = this;
                bVar.p = iVar;
                bVar.s = 1;
                if (hVar.d(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar = (i) bVar.p;
                this = (a) bVar.o;
                ResultKt.throwOnFailure(obj);
            }
            k.d(this.c, null, null, new C0025a(iVar, this.d, this.b, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ g(i iVar, int i, CoroutineContext coroutineContext, int i2, oo0.a aVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, i, (i3 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i3 & 8) != 0 ? -2 : i2, (i3 & 16) != 0 ? oo0.a.SUSPEND : aVar);
    }

    @Override // p000qo0.e
    @NotNull
    protected String d() {
        return "concurrency=" + this.concurrency;
    }

    @Override // p000qo0.e
    @Nullable
    protected Object f(@NotNull v<? super T> vVar, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect(new a((f2) continuation.getContext().get(f2.INSTANCE), l.b(this.concurrency, 0, 2, null), vVar, new a0(vVar)), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // p000qo0.e
    @NotNull
    protected e<T> j(@NotNull CoroutineContext context, int capacity, @NotNull oo0.a onBufferOverflow) {
        return new g(this.flow, this.concurrency, context, capacity, onBufferOverflow);
    }

    @Override // p000qo0.e
    @NotNull
    public x<T> n(@NotNull p0 scope) {
        return t.e(scope, this.context, this.capacity, l());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull i<? extends i<? extends T>> iVar, int i, @NotNull CoroutineContext coroutineContext, int i2, @NotNull oo0.a aVar) {
        super(coroutineContext, i2, aVar);
        this.flow = iVar;
        this.concurrency = i;
    }
}
