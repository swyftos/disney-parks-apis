package zm0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001d\u0010\u001e\u001aR\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2-\u0010%\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u00010#0\u001f¢\u0006\u0002\b$¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"T", "Lzm0/i;", "Lkotlinx/coroutines/p0;", "scope", "Lzm0/n0;", "started", "", "replay", "Lzm0/h0;", "f", "(Lzm0/i;Lkotlinx/coroutines/p0;Lzm0/n0;I)Lzm0/h0;", "Lzm0/m0;", "c", "(Lzm0/i;I)Lzm0/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "upstream", "Lzm0/c0;", "shared", "initialValue", "Lkotlinx/coroutines/f2;", "d", "(Lkotlinx/coroutines/p0;Lkotlin/coroutines/CoroutineContext;Lzm0/i;Lzm0/c0;Lzm0/n0;Ljava/lang/Object;)Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/flow/StateFlow;", "h", "(Lzm0/i;Lkotlinx/coroutines/p0;Lzm0/n0;Ljava/lang/Object;)Lkotlinx/coroutines/flow/StateFlow;", "a", "(Lzm0/c0;)Lzm0/h0;", "Lzm0/d0;", "b", "(Lzm0/d0;)Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/Function2;", "Lzm0/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "e", "(Lzm0/h0;Lkotlin/jvm/functions/Function2;)Lzm0/h0;", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1#2:430\n*E\n"})
final /* synthetic */ class z {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {210, 214, 215, 221}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ n0 p;
        final /* synthetic */ i<T> q;
        final /* synthetic */ c0<T> r;
        final /* synthetic */ T s;

        /* JADX INFO: renamed from: zm0.z$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C0180a extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
            int o;
            /* synthetic */ int p;

            C0180a(Continuation<? super C0180a> continuation) {
                super(2, continuation);
            }

            public final Object a(int i, Continuation<? super Boolean> continuation) {
                return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0180a c0180a = new C0180a(continuation);
                c0180a.p = ((Number) obj).intValue();
                return c0180a;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Number) obj).intValue(), (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.p > 0);
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/l0;", "it", "", "<anonymous>", "(Lzm0/l0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<l0, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ i<T> q;
            final /* synthetic */ c0<T> r;
            final /* synthetic */ T s;

            /* JADX INFO: renamed from: zm0.z$a$b$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0181a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[l0.values().length];
                    try {
                        iArr[l0.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[l0.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[l0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(i<? extends T> iVar, c0<T> c0Var, T t, Continuation<? super b> continuation) {
                super(2, continuation);
                this.q = iVar;
                this.r = c0Var;
                this.s = t;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l0 l0Var, Continuation<? super Unit> continuation) {
                return create(l0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.q, this.r, this.s, continuation);
                bVar.p = obj;
                return bVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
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
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = C0181a.a[((l0) this.p).ordinal()];
                    if (i2 == 1) {
                        i<T> iVar = this.q;
                        j jVar = this.r;
                        this.o = 1;
                        if (iVar.collect(jVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i2 != 2) {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        T t = this.s;
                        if (t == j0.a) {
                            this.r.g();
                        } else {
                            Boxing.boxBoolean(this.r.h(t));
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(n0 n0Var, i<? extends T> iVar, c0<T> c0Var, T t, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = n0Var;
            this.q = iVar;
            this.r = c0Var;
            this.s = t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, this.s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (zm0.k.l(r8, r1, r7) == r0) goto L28;
         */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        i<T> iVar = this.q;
                        j jVar = this.r;
                        this.o = 3;
                    } else if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            n0 n0Var = this.p;
            n0.Companion aVar = n0.INSTANCE;
            if (n0Var != aVar.c()) {
                if (this.p == aVar.d()) {
                    StateFlow<Integer> stateFlowI = this.r.i();
                    C0180a c0180a = new C0180a(null);
                    this.o = 2;
                    if (k.C(stateFlowI, c0180a, this) != coroutine_suspended) {
                        i<T> iVar2 = this.q;
                        j jVar2 = this.r;
                        this.o = 3;
                    }
                } else {
                    i iVarT = k.t(this.p.a(this.r.i()));
                    b bVar = new b(this.q, this.r, this.s, null);
                    this.o = 4;
                }
                return coroutine_suspended;
            }
            i<T> iVar3 = this.q;
            j jVar3 = this.r;
            this.o = 1;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <T> h0<T> a(@NotNull c0<T> c0Var) {
        return new e0(c0Var, null);
    }

    @NotNull
    public static final <T> StateFlow<T> b(@NotNull d0<T> d0Var) {
        return new f0(d0Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private static final <T> m0<T> c(i<? extends T> iVar, int i) {
        kotlin.e eVar;
        i<T> iVarK;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, ym0.g.INSTANCE.a()) - i;
        if (!(iVar instanceof kotlin.e) || (iVarK = (eVar = (kotlin.e) iVar).k()) == null) {
            return new m0<>(iVar, iCoerceAtLeast, ym0.a.SUSPEND, EmptyCoroutineContext.INSTANCE);
        }
        int i2 = eVar.capacity;
        if (i2 != -3 && i2 != -2 && i2 != 0) {
            iCoerceAtLeast = i2;
        } else if (eVar.onBufferOverflow == ym0.a.SUSPEND) {
            if (i2 == 0) {
                iCoerceAtLeast = 0;
            }
        } else if (i == 0) {
            iCoerceAtLeast = 1;
        } else {
            iCoerceAtLeast = 0;
        }
        return new m0<>(iVarK, iCoerceAtLeast, eVar.onBufferOverflow, eVar.context);
    }

    private static final <T> f2 d(kotlinx.coroutines.p0 p0Var, CoroutineContext coroutineContext, i<? extends T> iVar, c0<T> c0Var, n0 n0Var, T t) {
        return kotlinx.coroutines.i.c(p0Var, coroutineContext, Intrinsics.areEqual(n0Var, n0.INSTANCE.c()) ? kotlinx.coroutines.r0.DEFAULT : kotlinx.coroutines.r0.UNDISPATCHED, new a(n0Var, iVar, c0Var, t, null));
    }

    @NotNull
    public static final <T> h0<T> e(@NotNull h0<? extends T> h0Var, @NotNull Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new v0(h0Var, function2);
    }

    @NotNull
    public static final <T> h0<T> f(@NotNull i<? extends T> iVar, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull n0 n0Var, int i) {
        m0 m0VarC = c(iVar, i);
        c0 c0VarA = j0.a(i, m0VarC.extraBufferCapacity, m0VarC.onBufferOverflow);
        return new e0(c0VarA, d(p0Var, m0VarC.context, m0VarC.upstream, c0VarA, n0Var, j0.a));
    }

    public static /* synthetic */ h0 g(i iVar, kotlinx.coroutines.p0 p0Var, n0 n0Var, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return k.c0(iVar, p0Var, n0Var, i);
    }

    @NotNull
    public static final <T> StateFlow<T> h(@NotNull i<? extends T> iVar, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull n0 n0Var, T t) {
        m0 m0VarC = c(iVar, 1);
        d0 d0VarA = s0.a(t);
        return new f0(d0VarA, d(p0Var, m0VarC.context, m0VarC.upstream, d0VarA, n0Var, t));
    }
}
