package p000qo0;

import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.k;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003Bw\u0012B\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001c\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0094@¢\u0006\u0004\b\u001c\u0010\u001dRP\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lqo0/j;", "T", "R", "Lqo0/h;", "Lkotlin/Function3;", "Lpo0/j;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", "Lpo0/i;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Loo0/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function3;Lpo0/i;Lkotlin/coroutines/CoroutineContext;ILoo0/a;)V", "Lqo0/e;", "j", "(Lkotlin/coroutines/CoroutineContext;ILoo0/a;)Lqo0/e;", "collector", "r", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lkotlin/jvm/functions/Function3;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class j<T, R> extends h<T, R> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Function3<po0.j<? super R>, T, Continuation<? super Unit>, Object> transform;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ j<T, R> q;
        final /* synthetic */ po0.j<R> r;

        /* JADX INFO: renamed from: qo0.j$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0026a<T> implements po0.j {
            final /* synthetic */ Ref.ObjectRef<f2> a;
            final /* synthetic */ p0 b;
            final /* synthetic */ j<T, R> c;
            final /* synthetic */ po0.j<R> d;

            /* JADX INFO: renamed from: qo0.j$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
            static final class C0027a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int o;
                final /* synthetic */ j<T, R> p;
                final /* synthetic */ po0.j<R> q;
                final /* synthetic */ T r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0027a(j<T, R> jVar, po0.j<? super R> jVar2, T t, Continuation<? super C0027a> continuation) {
                    super(2, continuation);
                    this.p = jVar;
                    this.q = jVar2;
                    this.r = t;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0027a(this.p, this.q, this.r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3 function3 = ((j) this.p).transform;
                        po0.j<R> jVar = this.q;
                        T t = this.r;
                        this.o = 1;
                        if (function3.invoke(jVar, t, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: qo0.j$a$a$b */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", i = {0, 0}, l = {26}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
            static final class b extends ContinuationImpl {
                Object o;
                Object p;
                Object q;
                /* synthetic */ Object r;
                final /* synthetic */ C0026a<T> s;
                int t;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0026a<? super T> c0026a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.s = c0026a;
                }

                public final Object invokeSuspend(Object obj) {
                    this.r = obj;
                    this.t |= Integer.MIN_VALUE;
                    return this.s.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0026a(Ref.ObjectRef<f2> objectRef, p0 p0Var, j<T, R> jVar, po0.j<? super R> jVar2) {
                this.a = objectRef;
                this.b = p0Var;
                this.c = jVar;
                this.d = jVar2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // po0.j
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                b bVar;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i = bVar.t;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        bVar.t = i - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj = bVar.r;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = bVar.t;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    f2 f2Var = (f2) this.a.element;
                    if (f2Var != null) {
                        f2Var.cancel((CancellationException) new l());
                        bVar.o = this;
                        bVar.p = t;
                        bVar.q = f2Var;
                        bVar.t = 1;
                        if (f2Var.join(bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t = (T) bVar.p;
                    this = (C0026a) bVar.o;
                    ResultKt.throwOnFailure(obj);
                }
                this.a.element = k.d(this.b, null, r0.UNDISPATCHED, new C0027a(this.c, this.d, t, null), 1, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(j<T, R> jVar, po0.j<? super R> jVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = jVar;
            this.r = jVar2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, continuation);
            aVar.p = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.p;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                j<T, R> jVar = this.q;
                i<S> iVar = jVar.flow;
                C0026a c0026a = new C0026a(objectRef, p0Var, jVar, this.r);
                this.o = 1;
                if (iVar.collect(c0026a, (Continuation<? super Unit>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ j(Function3 function3, i iVar, CoroutineContext coroutineContext, int i, oo0.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, iVar, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? oo0.a.SUSPEND : aVar);
    }

    @Override // p000qo0.e
    @NotNull
    protected e<R> j(@NotNull CoroutineContext context, int capacity, @NotNull oo0.a onBufferOverflow) {
        return new j(this.transform, this.flow, context, capacity, onBufferOverflow);
    }

    @Override // p000qo0.h
    @Nullable
    protected Object r(@NotNull po0.j<? super R> jVar, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(this, jVar, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(@NotNull Function3<? super po0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull i<? extends T> iVar, @NotNull CoroutineContext coroutineContext, int i, @NotNull oo0.a aVar) {
        super(iVar, coroutineContext, i, aVar);
        this.transform = function3;
    }
}
