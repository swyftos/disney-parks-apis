package p000mn0;

import io.flutter.Build;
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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.k;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.i;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003Bw\u0012B\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001c\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0094@¢\u0006\u0004\b\u001c\u0010\u001dRP\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lmn0/j;", "T", "R", "Lmn0/h;", "Lkotlin/Function3;", "Lln0/j;", "Lkotlin/ParameterName;", "name", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", "Lln0/i;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lkn0/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function3;Lln0/i;Lkotlin/coroutines/CoroutineContext;ILkn0/a;)V", "Lmn0/e;", "j", "(Lkotlin/coroutines/CoroutineContext;ILkn0/a;)Lmn0/e;", "collector", "r", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lkotlin/jvm/functions/Function3;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class j<T, R> extends h<T, R> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function3<ln0.j<? super R>, T, Continuation<? super Unit>, Object> transform;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", i = {}, l = {Build.API_LEVELS.API_23}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ j<T, R> l;
        final /* synthetic */ ln0.j<R> m;

        /* JADX INFO: renamed from: mn0.j$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0064a<T> implements ln0.j {
            final /* synthetic */ Ref.ObjectRef<f2> a;
            final /* synthetic */ p0 b;
            final /* synthetic */ j<T, R> c;
            final /* synthetic */ ln0.j<R> d;

            /* JADX INFO: renamed from: mn0.j$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
            static final class C0065a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ j<T, R> k;
                final /* synthetic */ ln0.j<R> l;
                final /* synthetic */ T m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0065a(j<T, R> jVar, ln0.j<? super R> jVar2, T t, Continuation<? super C0065a> continuation) {
                    super(2, continuation);
                    this.k = jVar;
                    this.l = jVar2;
                    this.m = t;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0065a(this.k, this.l, this.m, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3 function3 = ((j) this.k).transform;
                        ln0.j<R> jVar = this.l;
                        T t = this.m;
                        this.j = 1;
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

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return ((C0065a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: mn0.j$a$a$b */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", i = {0, 0}, l = {Build.API_LEVELS.API_26}, m = "emit", n = {"this", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR}, s = {"L$0", "L$1"})
            static final class b extends ContinuationImpl {
                Object j;
                Object k;
                Object l;
                /* synthetic */ Object m;
                final /* synthetic */ C0064a<T> n;
                int o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0064a<? super T> c0064a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.n = c0064a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.o |= IntCompanionObject.MIN_VALUE;
                    return this.n.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0064a(Ref.ObjectRef<f2> objectRef, p0 p0Var, j<T, R> jVar, ln0.j<? super R> jVar2) {
                this.a = objectRef;
                this.b = p0Var;
                this.c = jVar;
                this.d = jVar2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // ln0.j
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                b bVar;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i = bVar.o;
                    if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                        bVar.o = i - IntCompanionObject.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj = bVar.m;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = bVar.o;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    f2 f2Var = this.a.element;
                    if (f2Var != null) {
                        f2Var.cancel((CancellationException) new l());
                        bVar.j = this;
                        bVar.k = t;
                        bVar.l = f2Var;
                        bVar.o = 1;
                        if (f2Var.join(bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t = (T) bVar.k;
                    this = (C0064a) bVar.j;
                    ResultKt.throwOnFailure(obj);
                }
                this.a.element = (T) k.d(this.b, null, r0.UNDISPATCHED, new C0065a(this.c, this.d, t, null), 1, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(j<T, R> jVar, ln0.j<? super R> jVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = jVar;
            this.m = jVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, continuation);
            aVar.k = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to mn0.j$a for r7v4 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.j
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r8)
                goto L37
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.k
                kotlinx.coroutines.p0 r8 = (kotlinx.coroutines.p0) r8
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                mn0.j<T, R> r3 = r7.l
                ln0.i<S> r4 = r3.flow
                mn0.j$a$a r5 = new mn0.j$a$a
                ln0.j<R> r6 = r7.m
                r5.<init>(r1, r8, r3, r6)
                r7.j = r2
                java.lang.Object r7 = r4.collect(r5, r7)
                if (r7 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: mn0.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ j(Function3 function3, i iVar, CoroutineContext coroutineContext, int i, kn0.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, iVar, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? kn0.a.SUSPEND : aVar);
    }

    @Override // p000mn0.e
    protected e<R> j(CoroutineContext context, int capacity, kn0.a onBufferOverflow) {
        return new j(this.transform, this.flow, context, capacity, onBufferOverflow);
    }

    @Override // p000mn0.h
    protected Object r(ln0.j<? super R> jVar, Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(this, jVar, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Function3<? super ln0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, i<? extends T> iVar, CoroutineContext coroutineContext, int i, kn0.a aVar) {
        super(iVar, coroutineContext, i, aVar);
        this.transform = function3;
    }
}
