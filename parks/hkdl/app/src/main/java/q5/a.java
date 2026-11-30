package q5;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.p001lifecycle.e0;
import androidx.p001lifecycle.u;
import androidx.p001lifecycle.z0;
import com.baidu.location.LocationConst;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import p008k1.f2;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/lifecycle/u$b;", "minActiveState", "Lkotlin/coroutines/CoroutineContext;", "context", "Lk1/n3;", "a", "(Lkotlinx/coroutines/flow/StateFlow;Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "Lln0/i;", "initialValue", "c", "(Lln0/i;Ljava/lang/Object;Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "Landroidx/lifecycle/u;", "lifecycle", "b", "(Lln0/i;Ljava/lang/Object;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,187:1\n75#2:188\n75#2:189\n1282#3,6:190\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n*L\n59#1:188\n135#1:189\n176#1:190,6\n*E\n"})
public final class a {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: q5.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lk1/f2;", "", "<anonymous>", "(Lk1/f2;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0269a<T> extends SuspendLambda implements Function2<f2<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f21170j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f21171k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ u f21172l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ u.b f21173m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f21174n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ ln0.i<T> f21175o;

        /* JADX INFO: renamed from: q5.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", i = {}, l = {179, 181}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0270a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f21176j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f21177k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ ln0.i<T> f21178l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ f2<T> f21179m;

            /* JADX INFO: renamed from: q5.a$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0271a<T> implements ln0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ f2<T> f21180a;

                C0271a(f2<T> f2Var) {
                    this.f21180a = f2Var;
                }

                public final Object emit(T t6, Continuation<? super Unit> continuation) {
                    this.f21180a.setValue(t6);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: q5.a$a$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f21181j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ ln0.i<T> f21182k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ f2<T> f21183l;

                /* JADX INFO: renamed from: q5.a$a$a$b$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C0272a<T> implements ln0.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ f2<T> f21184a;

                    C0272a(f2<T> f2Var) {
                        this.f21184a = f2Var;
                    }

                    public final Object emit(T t6, Continuation<? super Unit> continuation) {
                        this.f21184a.setValue(t6);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(ln0.i<? extends T> iVar, f2<T> f2Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f21182k = iVar;
                    this.f21183l = f2Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f21182k, this.f21183l, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f21181j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<T> iVar = this.f21182k;
                        C0272a c0272a = new C0272a(this.f21183l);
                        this.f21181j = 1;
                        if (iVar.collect(c0272a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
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
            C0270a(CoroutineContext coroutineContext, ln0.i<? extends T> iVar, f2<T> f2Var, Continuation<? super C0270a> continuation) {
                super(2, continuation);
                this.f21177k = coroutineContext;
                this.f21178l = iVar;
                this.f21179m = f2Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0270a(this.f21177k, this.f21178l, this.f21179m, continuation);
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
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f21176j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(this.f21177k, EmptyCoroutineContext.INSTANCE)) {
                        ln0.i<T> iVar = this.f21178l;
                        C0271a c0271a = new C0271a(this.f21179m);
                        this.f21176j = 1;
                    } else {
                        CoroutineContext coroutineContext = this.f21177k;
                        b bVar = new b(this.f21178l, this.f21179m, null);
                        this.f21176j = 2;
                    }
                } else {
                    if (i6 != 1 && i6 != 2) {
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
        C0269a(u uVar, u.b bVar, CoroutineContext coroutineContext, ln0.i<? extends T> iVar, Continuation<? super C0269a> continuation) {
            super(2, continuation);
            this.f21172l = uVar;
            this.f21173m = bVar;
            this.f21174n = coroutineContext;
            this.f21175o = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f2<T> f2Var, Continuation<? super Unit> continuation) {
            return create(f2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0269a c0269a = new C0269a(this.f21172l, this.f21173m, this.f21174n, this.f21175o, continuation);
            c0269a.f21171k = obj;
            return c0269a;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f21170j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2Var = (f2) this.f21171k;
                u uVar = this.f21172l;
                u.b bVar = this.f21173m;
                C0270a c0270a = new C0270a(this.f21174n, this.f21175o, f2Var, null);
                this.f21170j = 1;
                if (z0.a(uVar, bVar, c0270a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> n3<T> a(StateFlow<? extends T> stateFlow, e0 e0Var, u.b bVar, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            e0Var = (e0) composer.p(p.c());
        }
        if ((i7 & 2) != 0) {
            bVar = u.b.STARTED;
        }
        u.b bVar2 = bVar;
        if ((i7 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(743249048, i6, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:62)");
        }
        int i8 = i6 << 3;
        n3<T> n3VarB = b(stateFlow, stateFlow.getValue(), e0Var.getLifecycle(), bVar2, coroutineContext2, composer, (i6 & 14) | (i8 & 7168) | (i8 & 57344), 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarB;
    }

    public static final <T> n3<T> b(ln0.i<? extends T> iVar, T t6, u uVar, u.b bVar, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        if ((i7 & 4) != 0) {
            bVar = u.b.STARTED;
        }
        u.b bVar2 = bVar;
        if ((i7 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1977777920, i6, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:174)");
        }
        Object[] objArr = {iVar, uVar, bVar2, coroutineContext2};
        boolean zR = composer.R(uVar) | ((((i6 & 7168) ^ 3072) > 2048 && composer.z(bVar2.ordinal())) || (i6 & 3072) == 2048) | composer.R(coroutineContext2) | composer.R(iVar);
        Object objO = composer.O();
        if (zR || objO == Composer.INSTANCE.a()) {
            C0269a c0269a = new C0269a(uVar, bVar2, coroutineContext2, iVar, null);
            composer.I(c0269a);
            objO = c0269a;
        }
        n3<T> n3VarM = d0.m(t6, objArr, (Function2) objO, composer, (i6 >> 3) & 14);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarM;
    }

    public static final <T> n3<T> c(ln0.i<? extends T> iVar, T t6, e0 e0Var, u.b bVar, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            e0Var = (e0) composer.p(p.c());
        }
        if ((i7 & 4) != 0) {
            bVar = u.b.STARTED;
        }
        u.b bVar2 = bVar;
        if ((i7 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1485997211, i6, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:138)");
        }
        n3<T> n3VarB = b(iVar, t6, e0Var.getLifecycle(), bVar2, coroutineContext2, composer, (i6 & 14) | (((i6 >> 3) & 8) << 3) | (i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i6 & 7168) | (57344 & i6), 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarB;
    }
}
