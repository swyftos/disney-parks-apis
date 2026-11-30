package zm0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\u0005\u001a!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"T", "Lzm0/i;", "", "timeoutMillis", "b", "(Lzm0/i;J)Lzm0/i;", "Lkotlin/Function1;", "timeoutMillisSelector", "d", "(Lzm0/i;Lkotlin/jvm/functions/Function1;)Lzm0/i;", "periodMillis", "f", "Lkotlinx/coroutines/p0;", "delayMillis", "Lym0/x;", "", "e", "(Lkotlinx/coroutines/p0;J)Lym0/x;", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n1#2:408\n*E\n"})
final /* synthetic */ class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lzm0/j;", "downstream", "", "<anonymous>", "(Lkotlinx/coroutines/p0;Lzm0/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {215, 415}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n14#2:408\n14#2:410\n1#3:409\n54#4,5:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n212#1:408\n215#1:410\n222#1:411,5\n*E\n"})
    static final class a<T> extends SuspendLambda implements Function3<kotlinx.coroutines.p0, j<? super T>, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        int q;
        private /* synthetic */ Object r;
        /* synthetic */ Object s;
        final /* synthetic */ Function1<T, Long> t;
        final /* synthetic */ i<T> u;

        /* JADX INFO: renamed from: zm0.q$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n14#2:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n*L\n226#1:408\n*E\n"})
        static final class C0172a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ j<T> p;
            final /* synthetic */ Ref.ObjectRef<Object> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0172a(j<? super T> jVar, Ref.ObjectRef<Object> objectRef, Continuation<? super C0172a> continuation) {
                super(1, continuation);
                this.p = jVar;
                this.q = objectRef;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0172a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    j<T> jVar = this.p;
                    bn0.e0 e0Var = kotlin.u.a;
                    Object obj2 = this.q.element;
                    if (obj2 == e0Var) {
                        obj2 = null;
                    }
                    this.o = 1;
                    if (jVar.emit((T) obj2, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.q.element = null;
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lym0/k;", "", "value", "", "<anonymous>", "(Lym0/k;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", i = {0}, l = {236}, m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n1009#2,2:408\n1026#2:410\n1027#2:413\n1#3:411\n14#4:412\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n*L\n232#1:408,2\n233#1:410\n233#1:413\n236#1:412\n*E\n"})
        static final class b extends SuspendLambda implements Function2<ym0.k<? extends Object>, Continuation<? super Unit>, Object> {
            Object o;
            int p;
            /* synthetic */ Object q;
            final /* synthetic */ Ref.ObjectRef<Object> r;
            final /* synthetic */ j<T> s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.ObjectRef<Object> objectRef, j<? super T> jVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.r = objectRef;
                this.s = jVar;
            }

            public final Object a(Object obj, Continuation<? super Unit> continuation) {
                return create(ym0.k.b(obj), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.r, this.s, continuation);
                bVar.q = obj;
                return bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((ym0.k) obj).getHolder(), (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef<Object> objectRef;
                Ref.ObjectRef<Object> objectRef2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object holder = ((ym0.k) this.q).getHolder();
                    objectRef = this.r;
                    boolean z = holder instanceof ym0.k.c;
                    if (!z) {
                        objectRef.element = holder;
                    }
                    j<T> jVar = this.s;
                    if (z) {
                        Throwable thE = ym0.k.e(holder);
                        if (thE != null) {
                            throw thE;
                        }
                        Object obj2 = objectRef.element;
                        if (obj2 != null) {
                            if (obj2 == kotlin.u.a) {
                                obj2 = null;
                            }
                            this.q = holder;
                            this.o = objectRef;
                            this.p = 1;
                            if (jVar.emit((T) obj2, (Continuation<? super Unit>) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef2 = objectRef;
                        }
                        objectRef.element = kotlin.u.c;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.o;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef2;
                objectRef.element = kotlin.u.c;
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lym0/v;", "", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<ym0.v<? super Object>, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ i<T> q;

            /* JADX INFO: renamed from: zm0.q$a$c$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C0173a<T> implements j {
                final /* synthetic */ ym0.v<Object> a;

                /* JADX INFO: renamed from: zm0.q$a$c$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", i = {}, l = {204}, m = "emit", n = {}, s = {})
                static final class C0174a extends ContinuationImpl {
                    /* synthetic */ Object o;
                    final /* synthetic */ C0173a<T> p;
                    int q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0174a(C0173a<? super T> c0173a, Continuation<? super C0174a> continuation) {
                        super(continuation);
                        this.p = c0173a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.o = obj;
                        this.q |= Integer.MIN_VALUE;
                        return this.p.emit(null, this);
                    }
                }

                C0173a(ym0.v<Object> vVar) {
                    this.a = vVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // zm0.j
                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    C0174a c0174a;
                    if (continuation instanceof C0174a) {
                        c0174a = (C0174a) continuation;
                        int i = c0174a.q;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0174a.q = i - Integer.MIN_VALUE;
                        } else {
                            c0174a = new C0174a(this, continuation);
                        }
                    } else {
                        c0174a = new C0174a(this, continuation);
                    }
                    Object obj = c0174a.o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0174a.q;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ym0.v<Object> vVar = this.a;
                        if (t == null) {
                            t = (T) kotlin.u.a;
                        }
                        c0174a.q = 1;
                        if (vVar.p(t, c0174a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(i<? extends T> iVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.q = iVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.q, continuation);
                cVar.p = obj;
                return cVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ym0.v vVar = (ym0.v) this.p;
                    i<T> iVar = this.q;
                    C0173a c0173a = new C0173a(vVar);
                    this.o = 1;
                    if (iVar.collect(c0173a, this) == coroutine_suspended) {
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

            public final Object invoke(ym0.v<Object> vVar, Continuation<? super Unit> continuation) {
                return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super T, Long> function1, i<? extends T> iVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.t = function1;
            this.u = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.p0 p0Var, j<? super T> jVar, Continuation<? super Unit> continuation) {
            a aVar = new a(this.t, this.u, continuation);
            aVar.r = p0Var;
            aVar.s = jVar;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0066  */
        /* JADX WARN: Code duplicated, block: B:16:0x006f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0075  */
        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
  0x00a4: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r5v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r6v2 ym0.x) = (r6v4 ym0.x), (r6v5 ym0.x), (r6v5 ym0.x) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r7v2 ??) = (r7v11 ??), (r7v12 ??), (r7v13 ??) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r15 == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7.o(r14) == r0) goto L38;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, zm0.j] */
        /* JADX WARN: Type inference failed for: r6v6 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, zm0.j] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            ?? r7;
            ym0.x xVar;
            ?? r8;
            Ref.LongRef longRef;
            Ref.LongRef longRef2;
            Ref.ObjectRef objectRef2;
            ym0.x xVar2;
            ?? r6;
            fn0.j jVar;
            ?? r9;
            Object obj2;
            bn0.e0 e0Var;
            long jLongValue;
            Object obj3;
            ?? r10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.q;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.r;
                j jVar2 = (j) this.s;
                ym0.x xVarG = ym0.t.g(p0Var, null, 0, new c(this.u, null), 3, null);
                objectRef = new Ref.ObjectRef();
                r7 = jVar2;
                xVar = xVarG;
                if (objectRef.element != kotlin.u.c) {
                    return Unit.INSTANCE;
                }
                longRef = new Ref.LongRef();
                obj2 = objectRef.element;
                if (obj2 != null) {
                    Function1<T, Long> function1 = this.t;
                    e0Var = kotlin.u.a;
                    if (obj2 == e0Var) {
                        r8 = r7;
                        obj2 = null;
                    }
                    r8 = r7;
                    jLongValue = ((Number) function1.invoke(obj2)).longValue();
                    longRef.element = jLongValue;
                    if (jLongValue < 0) {
                        throw new IllegalArgumentException("Debounce timeout should not be negative");
                    }
                    if (jLongValue != 0) {
                        r8 = r7;
                        r8 = r7;
                        longRef2 = longRef;
                        objectRef2 = objectRef;
                        xVar2 = xVar;
                        r6 = r8;
                        jVar = new fn0.j(getContext());
                        if (objectRef2.element != null) {
                            fn0.c.a(jVar, longRef2.element, new C0172a(r6, objectRef2, null));
                        }
                        jVar.c(xVar2.f(), new b(objectRef2, r6, null));
                        this.r = r6;
                        this.s = xVar2;
                        this.o = objectRef2;
                        this.p = null;
                        this.q = 2;
                        r10 = r6;
                    } else {
                        obj3 = objectRef.element;
                        if (obj3 == e0Var) {
                            r8 = r7;
                            obj3 = null;
                        }
                        r8 = r7;
                        this.r = r7;
                        this.s = xVar;
                        this.o = objectRef;
                        this.p = longRef;
                        this.q = 1;
                        Object objEmit = r7.emit(obj3, this);
                        r9 = r7;
                    }
                } else {
                    r8 = r7;
                    r8 = r7;
                    longRef2 = longRef;
                    objectRef2 = objectRef;
                    xVar2 = xVar;
                    r6 = r8;
                    jVar = new fn0.j(getContext());
                    if (objectRef2.element != null) {
                        fn0.c.a(jVar, longRef2.element, new C0172a(r6, objectRef2, null));
                    }
                    jVar.c(xVar2.f(), new b(objectRef2, r6, null));
                    this.r = r6;
                    this.s = xVar2;
                    this.o = objectRef2;
                    this.p = null;
                    this.q = 2;
                    r10 = r6;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                longRef = (Ref.LongRef) this.p;
                objectRef = (Ref.ObjectRef) this.o;
                xVar = (ym0.x) this.s;
                j jVar3 = (j) this.r;
                ResultKt.throwOnFailure(obj);
                r9 = jVar3;
                objectRef.element = null;
                r8 = r9;
                r8 = r7;
                r8 = r7;
                longRef2 = longRef;
                objectRef2 = objectRef;
                xVar2 = xVar;
                r6 = r8;
                jVar = new fn0.j(getContext());
                if (objectRef2.element != null) {
                    fn0.c.a(jVar, longRef2.element, new C0172a(r6, objectRef2, null));
                }
                jVar.c(xVar2.f(), new b(objectRef2, r6, null));
                this.r = r6;
                this.s = xVar2;
                this.o = objectRef2;
                this.p = null;
                this.q = 2;
                r10 = r6;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.o;
                xVar2 = (ym0.x) this.s;
                j jVar4 = (j) this.r;
                ResultKt.throwOnFailure(obj);
                r10 = jVar4;
            }
            r7 = r10;
            xVar = xVar2;
            objectRef = objectRef2;
            if (objectRef.element != kotlin.u.c) {
                return Unit.INSTANCE;
            }
            longRef = new Ref.LongRef();
            obj2 = objectRef.element;
            if (obj2 != null) {
                Function1<T, Long> function2 = this.t;
                e0Var = kotlin.u.a;
                if (obj2 == e0Var) {
                    r8 = r7;
                    obj2 = null;
                }
                r8 = r7;
                jLongValue = ((Number) function2.invoke(obj2)).longValue();
                longRef.element = jLongValue;
                if (jLongValue < 0) {
                    throw new IllegalArgumentException("Debounce timeout should not be negative");
                }
                if (jLongValue != 0) {
                    r8 = r7;
                    r8 = r7;
                    longRef2 = longRef;
                    objectRef2 = objectRef;
                    xVar2 = xVar;
                    r6 = r8;
                    jVar = new fn0.j(getContext());
                    if (objectRef2.element != null) {
                        fn0.c.a(jVar, longRef2.element, new C0172a(r6, objectRef2, null));
                    }
                    jVar.c(xVar2.f(), new b(objectRef2, r6, null));
                    this.r = r6;
                    this.s = xVar2;
                    this.o = objectRef2;
                    this.p = null;
                    this.q = 2;
                    r10 = r6;
                } else {
                    obj3 = objectRef.element;
                    if (obj3 == e0Var) {
                        r8 = r7;
                        obj3 = null;
                    }
                    r8 = r7;
                    this.r = r7;
                    this.s = xVar;
                    this.o = objectRef;
                    this.p = longRef;
                    this.q = 1;
                    Object objEmit2 = r7.emit(obj3, this);
                    r9 = r7;
                }
            } else {
                r8 = r7;
                r8 = r7;
                longRef2 = longRef;
                objectRef2 = objectRef;
                xVar2 = xVar;
                r6 = r8;
                jVar = new fn0.j(getContext());
                if (objectRef2.element != null) {
                    fn0.c.a(jVar, longRef2.element, new C0172a(r6, objectRef2, null));
                }
                jVar.c(xVar2.f(), new b(objectRef2, r6, null));
                this.r = r6;
                this.s = xVar2;
                this.o = objectRef2;
                this.p = null;
                this.q = 2;
                r10 = r6;
            }
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lym0/v;", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", i = {0, 1, 2}, l = {307, 309, 310}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    static final class b extends SuspendLambda implements Function2<ym0.v<? super Unit>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ long q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.q, continuation);
            bVar.p = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f A[PHI: r1
  0x003f: PHI (r1v3 ym0.v) = (r1v2 ym0.v), (r1v4 ym0.v), (r1v6 ym0.v) binds: [B:13:0x003c, B:19:0x005a, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:18:0x0050 A[PHI: r1
  0x0050: PHI (r1v4 ym0.v) = (r1v3 ym0.v), (r1v8 ym0.v) binds: [B:16:0x004d, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:15:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.o
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2a
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L22
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.p
                ym0.v r1 = (ym0.v) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L50
            L22:
                java.lang.Object r1 = r7.p
                ym0.v r1 = (ym0.v) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3f
            L2a:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.p
                r1 = r8
                ym0.v r1 = (ym0.v) r1
                long r5 = r7.q
                r7.p = r1
                r7.o = r4
                java.lang.Object r8 = kotlinx.coroutines.z0.b(r5, r7)
                if (r8 != r0) goto L3f
                goto L5c
            L3f:
                ym0.y r8 = r1.q()
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                r7.p = r1
                r7.o = r3
                java.lang.Object r8 = r8.p(r4, r7)
                if (r8 != r0) goto L50
                goto L5c
            L50:
                long r4 = r7.q
                r7.p = r1
                r7.o = r2
                java.lang.Object r8 = kotlinx.coroutines.z0.b(r4, r7)
                if (r8 != r0) goto L3f
            L5c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: zm0.q.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ym0.v<? super Unit> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lzm0/j;", "downstream", "", "<anonymous>", "(Lkotlinx/coroutines/p0;Lzm0/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {412}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
    @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n54#2,5:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n*L\n278#1:408,5\n*E\n"})
    static final class c<T> extends SuspendLambda implements Function3<kotlinx.coroutines.p0, j<? super T>, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        int q;
        private /* synthetic */ Object r;
        /* synthetic */ Object s;
        final /* synthetic */ long t;
        final /* synthetic */ i<T> u;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lym0/k;", "", "result", "", "<anonymous>", "(Lym0/k;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n1009#2,2:408\n1026#2:410\n1027#2:412\n1#3:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n*L\n281#1:408,2\n282#1:410\n282#1:412\n*E\n"})
        static final class a extends SuspendLambda implements Function2<ym0.k<? extends Object>, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ Ref.ObjectRef<Object> q;
            final /* synthetic */ ym0.x<Unit> r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.ObjectRef<Object> objectRef, ym0.x<Unit> xVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = objectRef;
                this.r = xVar;
            }

            public final Object a(Object obj, Continuation<? super Unit> continuation) {
                return create(ym0.k.b(obj), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.q, this.r, continuation);
                aVar.p = obj;
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((ym0.k) obj).getHolder(), (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object holder = ((ym0.k) this.p).getHolder();
                Ref.ObjectRef<Object> objectRef = this.q;
                boolean z = holder instanceof ym0.k.c;
                if (!z) {
                    objectRef.element = holder;
                }
                ym0.x<Unit> xVar = this.r;
                if (z) {
                    Throwable thE = ym0.k.e(holder);
                    if (thE != null) {
                        throw thE;
                    }
                    xVar.cancel(new kotlin.l());
                    objectRef.element = kotlin.u.c;
                }
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n14#2:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2\n*L\n293#1:408\n*E\n"})
        static final class b extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ Ref.ObjectRef<Object> p;
            final /* synthetic */ j<T> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.ObjectRef<Object> objectRef, j<? super T> jVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.p = objectRef;
                this.q = jVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef<Object> objectRef = this.p;
                    Object obj2 = objectRef.element;
                    if (obj2 == null) {
                        return Unit.INSTANCE;
                    }
                    objectRef.element = null;
                    j<T> jVar = this.q;
                    if (obj2 == kotlin.u.a) {
                        obj2 = null;
                    }
                    this.o = 1;
                    if (jVar.emit((T) obj2, (Continuation<? super Unit>) this) == coroutine_suspended) {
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
        }

        /* JADX INFO: renamed from: zm0.q$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lym0/v;", "", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", f = "Delay.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
        static final class C0175c extends SuspendLambda implements Function2<ym0.v<? super Object>, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ i<T> q;

            /* JADX INFO: renamed from: zm0.q$c$c$a */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class a<T> implements j {
                final /* synthetic */ ym0.v<Object> a;

                /* JADX INFO: renamed from: zm0.q$c$c$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", f = "Delay.kt", i = {}, l = {273}, m = "emit", n = {}, s = {})
                static final class C0176a extends ContinuationImpl {
                    /* synthetic */ Object o;
                    final /* synthetic */ a<T> p;
                    int q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0176a(a<? super T> aVar, Continuation<? super C0176a> continuation) {
                        super(continuation);
                        this.p = aVar;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.o = obj;
                        this.q |= Integer.MIN_VALUE;
                        return this.p.emit(null, this);
                    }
                }

                a(ym0.v<Object> vVar) {
                    this.a = vVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // zm0.j
                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    C0176a c0176a;
                    if (continuation instanceof C0176a) {
                        c0176a = (C0176a) continuation;
                        int i = c0176a.q;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0176a.q = i - Integer.MIN_VALUE;
                        } else {
                            c0176a = new C0176a(this, continuation);
                        }
                    } else {
                        c0176a = new C0176a(this, continuation);
                    }
                    Object obj = c0176a.o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0176a.q;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ym0.v<Object> vVar = this.a;
                        if (t == null) {
                            t = (T) kotlin.u.a;
                        }
                        c0176a.q = 1;
                        if (vVar.p(t, c0176a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0175c(i<? extends T> iVar, Continuation<? super C0175c> continuation) {
                super(2, continuation);
                this.q = iVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0175c c0175c = new C0175c(this.q, continuation);
                c0175c.p = obj;
                return c0175c;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ym0.v vVar = (ym0.v) this.p;
                    i<T> iVar = this.q;
                    a aVar = new a(vVar);
                    this.o = 1;
                    if (iVar.collect(aVar, this) == coroutine_suspended) {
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

            public final Object invoke(ym0.v<Object> vVar, Continuation<? super Unit> continuation) {
                return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(long j, i<? extends T> iVar, Continuation<? super c> continuation) {
            super(3, continuation);
            this.t = j;
            this.u = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.p0 p0Var, j<? super T> jVar, Continuation<? super Unit> continuation) {
            c cVar = new c(this.t, this.u, continuation);
            cVar.r = p0Var;
            cVar.s = jVar;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ym0.x xVar;
            ym0.x<Unit> xVarF;
            Ref.ObjectRef objectRef;
            j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.q;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.r;
                j jVar2 = (j) this.s;
                ym0.x xVarG = ym0.t.g(p0Var, null, -1, new C0175c(this.u, null), 1, null);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                xVar = xVarG;
                xVarF = k.F(p0Var, this.t);
                objectRef = objectRef2;
                jVar = jVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xVarF = (ym0.x) this.p;
                objectRef = (Ref.ObjectRef) this.o;
                xVar = (ym0.x) this.s;
                jVar = (j) this.r;
                ResultKt.throwOnFailure(obj);
            }
            while (objectRef.element != kotlin.u.c) {
                fn0.j jVar3 = new fn0.j(getContext());
                jVar3.c(xVar.f(), new a(objectRef, xVarF, null));
                jVar3.c(xVarF.k(), new b(objectRef, jVar, null));
                this.r = jVar;
                this.s = xVar;
                this.o = objectRef;
                this.p = xVarF;
                this.q = 1;
                if (jVar3.o(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> i<T> b(@NotNull i<? extends T> iVar, final long j) {
        if (j >= 0) {
            return j == 0 ? iVar : d(iVar, new Function1() { // from class: zm0.p
                public final Object invoke(Object obj) {
                    return Long.valueOf(q.c(j, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c(long j, Object obj) {
        return j;
    }

    private static final <T> i<T> d(i<? extends T> iVar, Function1<? super T, Long> function1) {
        return kotlin.p.b(new a(function1, iVar, null));
    }

    @NotNull
    public static final ym0.x<Unit> e(@NotNull kotlinx.coroutines.p0 p0Var, long j) {
        return ym0.t.g(p0Var, null, 0, new b(j, null), 1, null);
    }

    @NotNull
    public static final <T> i<T> f(@NotNull i<? extends T> iVar, long j) {
        if (j > 0) {
            return kotlin.p.b(new c(j, iVar, null));
        }
        throw new IllegalArgumentException("Sample period should be positive");
    }
}
