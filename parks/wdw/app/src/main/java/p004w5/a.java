package p004w5;

import androidx.view.e0;
import androidx.view.u;
import androidx.view.z0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import n1.j4;
import n1.m;
import n1.u2;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/lifecycle/u$b;", "minActiveState", "Lkotlin/coroutines/CoroutineContext;", "context", "Ln1/v4;", "a", "(Lkotlinx/coroutines/flow/StateFlow;Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Lkotlin/coroutines/CoroutineContext;Ln1/m;II)Ln1/v4;", "Lpo0/i;", "initialValue", "c", "(Lpo0/i;Ljava/lang/Object;Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Lkotlin/coroutines/CoroutineContext;Ln1/m;II)Ln1/v4;", "Landroidx/lifecycle/u;", "lifecycle", "b", "(Lpo0/i;Ljava/lang/Object;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lkotlin/coroutines/CoroutineContext;Ln1/m;II)Ln1/v4;", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,187:1\n75#2:188\n75#2:189\n1282#3,6:190\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n*L\n59#1:188\n135#1:189\n176#1:190,6\n*E\n"})
public final class a {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: w5.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Ln1/u2;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ln1/u2;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0327a<T> extends SuspendLambda implements Function2<u2<T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ u q;
        final /* synthetic */ u.b r;
        final /* synthetic */ CoroutineContext s;
        final /* synthetic */ i<T> t;

        /* JADX INFO: renamed from: w5.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", i = {}, l = {179, 181}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0328a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ CoroutineContext p;
            final /* synthetic */ i<T> q;
            final /* synthetic */ u2<T> r;

            /* JADX INFO: renamed from: w5.a$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0329a<T> implements j {
                final /* synthetic */ u2<T> a;

                C0329a(u2<T> u2Var) {
                    this.a = u2Var;
                }

                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    this.a.setValue(t);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: w5.a$a$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int o;
                final /* synthetic */ i<T> p;
                final /* synthetic */ u2<T> q;

                /* JADX INFO: renamed from: w5.a$a$a$b$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C0330a<T> implements j {
                    final /* synthetic */ u2<T> a;

                    C0330a(u2<T> u2Var) {
                        this.a = u2Var;
                    }

                    public final Object emit(T t, Continuation<? super Unit> continuation) {
                        this.a.setValue(t);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(i<? extends T> iVar, u2<T> u2Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.p = iVar;
                    this.q = u2Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.p, this.q, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        i<T> iVar = this.p;
                        C0330a c0330a = new C0330a(this.q);
                        this.o = 1;
                        if (iVar.collect(c0330a, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0328a(CoroutineContext coroutineContext, i<? extends T> iVar, u2<T> u2Var, Continuation<? super C0328a> continuation) {
                super(2, continuation);
                this.p = coroutineContext;
                this.q = iVar;
                this.r = u2Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0328a(this.p, this.q, this.r, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7.collect(r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
            
                if (kotlinx.coroutines.i.g(r7, r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
            
                return r0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.o
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L17:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L4f
                L1b:
                    kotlin.ResultKt.throwOnFailure(r7)
                    kotlin.coroutines.CoroutineContext r7 = r6.p
                    kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                    boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
                    if (r7 == 0) goto L3a
                    po0.i<T> r7 = r6.q
                    w5.a$a$a$a r1 = new w5.a$a$a$a
                    n1.u2<T> r2 = r6.r
                    r1.<init>(r2)
                    r6.o = r3
                    java.lang.Object r6 = r7.collect(r1, r6)
                    if (r6 != r0) goto L4f
                    goto L4e
                L3a:
                    kotlin.coroutines.CoroutineContext r7 = r6.p
                    w5.a$a$a$b r1 = new w5.a$a$a$b
                    po0.i<T> r3 = r6.q
                    n1.u2<T> r4 = r6.r
                    r5 = 0
                    r1.<init>(r3, r4, r5)
                    r6.o = r2
                    java.lang.Object r6 = kotlinx.coroutines.i.g(r7, r1, r6)
                    if (r6 != r0) goto L4f
                L4e:
                    return r0
                L4f:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p004w5.a.C0327a.C0328a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0327a(u uVar, u.b bVar, CoroutineContext coroutineContext, i<? extends T> iVar, Continuation<? super C0327a> continuation) {
            super(2, continuation);
            this.q = uVar;
            this.r = bVar;
            this.s = coroutineContext;
            this.t = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u2<T> u2Var, Continuation<? super Unit> continuation) {
            return create(u2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0327a c0327a = new C0327a(this.q, this.r, this.s, this.t, continuation);
            c0327a.p = obj;
            return c0327a;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                u2 u2Var = (u2) this.p;
                u uVar = this.q;
                u.b bVar = this.r;
                C0328a c0328a = new C0328a(this.s, this.t, u2Var, null);
                this.o = 1;
                if (z0.a(uVar, bVar, c0328a, this) == coroutine_suspended) {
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

    @NotNull
    public static final <T> v4<T> a(@NotNull StateFlow<? extends T> stateFlow, @Nullable e0 e0Var, @Nullable u.b bVar, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i, int i2) {
        if ((i2 & 1) != 0) {
            e0Var = (e0) mVar.l(w2.c());
        }
        if ((i2 & 2) != 0) {
            bVar = u.b.STARTED;
        }
        u.b bVar2 = bVar;
        if ((i2 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (w.P()) {
            w.Y(743249048, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:62)");
        }
        int i3 = i << 3;
        v4<T> v4VarB = b(stateFlow, stateFlow.getValue(), e0Var.getLifecycle(), bVar2, coroutineContext2, mVar, (i & 14) | (i3 & 7168) | (i3 & 57344), 0);
        if (w.P()) {
            w.X();
        }
        return v4VarB;
    }

    @NotNull
    public static final <T> v4<T> b(@NotNull i<? extends T> iVar, T t, @NotNull u uVar, @Nullable u.b bVar, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i, int i2) {
        if ((i2 & 4) != 0) {
            bVar = u.b.STARTED;
        }
        u.b bVar2 = bVar;
        if ((i2 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (w.P()) {
            w.Y(1977777920, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:174)");
        }
        Object[] objArr = {iVar, uVar, bVar2, coroutineContext2};
        boolean zP = mVar.P(uVar) | ((((i & 7168) ^ 3072) > 2048 && mVar.w(bVar2.ordinal())) || (i & 3072) == 2048) | mVar.P(coroutineContext2) | mVar.P(iVar);
        Object objN = mVar.N();
        if (zP || objN == m.a.a()) {
            C0327a c0327a = new C0327a(uVar, bVar2, coroutineContext2, iVar, null);
            mVar.G(c0327a);
            objN = c0327a;
        }
        v4<T> v4VarM = j4.m(t, objArr, (Function2) objN, mVar, (i >> 3) & 14);
        if (w.P()) {
            w.X();
        }
        return v4VarM;
    }

    @NotNull
    public static final <T> v4<T> c(@NotNull i<? extends T> iVar, T t, @Nullable e0 e0Var, @Nullable u.b bVar, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i, int i2) {
        if ((i2 & 2) != 0) {
            e0Var = (e0) mVar.l(w2.c());
        }
        if ((i2 & 4) != 0) {
            bVar = u.b.STARTED;
        }
        u.b bVar2 = bVar;
        if ((i2 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (w.P()) {
            w.Y(-1485997211, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:138)");
        }
        v4<T> v4VarB = b(iVar, t, e0Var.getLifecycle(), bVar2, coroutineContext2, mVar, (i & 14) | (((i >> 3) & 8) << 3) | (i & 112) | (i & 7168) | (57344 & i), 0);
        if (w.P()) {
            w.X();
        }
        return v4VarB;
    }
}
