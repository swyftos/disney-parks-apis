package androidx.view;

import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.g;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\r\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/u;", "Landroidx/lifecycle/u$b;", f.KEY_TRACK_STATE, "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/e0;", "b", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class z0 {

    /* JADX INFO: renamed from: androidx.lifecycle.z0$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ u q;
        final /* synthetic */ u.b r;
        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> s;

        /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a, reason: from Kotlin metadata and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {161}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n351#2,11:161\n1#3:172\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n96#1:161,11\n*E\n"})
        static final class C0025a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            Object o;
            Object p;
            Object q;
            Object r;
            Object s;
            Object t;
            int u;
            final /* synthetic */ u v;
            final /* synthetic */ u.b w;
            final /* synthetic */ kotlinx.coroutines.p0 x;
            final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> y;

            /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a$a */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class a implements b0 {
                final /* synthetic */ u.a a;
                final /* synthetic */ Ref.ObjectRef<f2> b;
                final /* synthetic */ kotlinx.coroutines.p0 c;
                final /* synthetic */ u.a d;
                final /* synthetic */ n<Unit> e;
                final /* synthetic */ wo0.a f;
                final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> g;

                /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a$a$a, reason: from Kotlin metadata and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {166, 110}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"}, v = 1)
                @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,160:1\n116#2,11:161\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n110#1:161,11\n*E\n"})
                static final class C0026a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                    Object o;
                    Object p;
                    int q;
                    final /* synthetic */ wo0.a r;
                    final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> s;

                    /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a$a$a$a, reason: from Kotlin metadata and collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                    static final class C0027a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                        int o;
                        private /* synthetic */ Object p;
                        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> q;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0027a(Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0027a> continuation) {
                            super(2, continuation);
                            this.q = function2;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0027a c0027a = new C0027a(this.q, continuation);
                            c0027a.p = obj;
                            return c0027a;
                        }

                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.o;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
                                Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2 = this.q;
                                this.o = 1;
                                if (function2.invoke(p0Var, this) == coroutine_suspended) {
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

                        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0026a(wo0.a aVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0026a> continuation) {
                        super(2, continuation);
                        this.r = aVar;
                        this.s = function2;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0026a(this.r, this.s, continuation);
                    }

                    public final Object invokeSuspend(Object obj) throws Throwable {
                        wo0.a aVar;
                        Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2;
                        Throwable th2;
                        wo0.a aVar2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.q;
                        try {
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                aVar = this.r;
                                function2 = this.s;
                                this.o = aVar;
                                this.p = function2;
                                this.q = 1;
                                if (aVar.q((Object) null, this) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                aVar2 = (wo0.a) this.o;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    Unit unit = Unit.INSTANCE;
                                    aVar2.E((Object) null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    aVar2.E((Object) null);
                                    throw th2;
                                }
                            }
                            function2 = (Function2) this.p;
                            wo0.a aVar3 = (wo0.a) this.o;
                            ResultKt.throwOnFailure(obj);
                            aVar = aVar3;
                            C0027a c0027a = new C0027a(function2, null);
                            this.o = aVar;
                            this.p = null;
                            this.q = 2;
                            if (q0.g(c0027a, this) != coroutine_suspended) {
                                aVar2 = aVar;
                                Unit unit2 = Unit.INSTANCE;
                                aVar2.E((Object) null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th4) {
                            wo0.a aVar4 = aVar;
                            th2 = th4;
                            aVar2 = aVar4;
                            aVar2.E((Object) null);
                            throw th2;
                        }
                    }

                    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                a(u.a aVar, Ref.ObjectRef<f2> objectRef, kotlinx.coroutines.p0 p0Var, u.a aVar2, n<? super Unit> nVar, wo0.a aVar3, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
                    this.a = aVar;
                    this.b = objectRef;
                    this.c = p0Var;
                    this.d = aVar2;
                    this.e = nVar;
                    this.f = aVar3;
                    this.g = function2;
                }

                @Override // androidx.view.b0
                public final void onStateChanged(e0 e0Var, u.a aVar) {
                    Intrinsics.checkNotNullParameter(e0Var, "<unused var>");
                    Intrinsics.checkNotNullParameter(aVar, "event");
                    if (aVar == this.a) {
                        this.b.element = i.d(this.c, (CoroutineContext) null, (r0) null, new C0026a(this.f, this.g, null), 3, (Object) null);
                        return;
                    }
                    if (aVar == this.d) {
                        f2 f2Var = (f2) this.b.element;
                        if (f2Var != null) {
                            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.b.element = null;
                    }
                    if (aVar == u.a.ON_DESTROY) {
                        n<Unit> nVar = this.e;
                        Result.Companion companion = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0025a(u uVar, u.b bVar, kotlinx.coroutines.p0 p0Var, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0025a> continuation) {
                super(2, continuation);
                this.v = uVar;
                this.w = bVar;
                this.x = p0Var;
                this.y = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0025a(this.v, this.w, this.x, this.y, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
            /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef objectRef;
                Throwable th2;
                Ref.ObjectRef objectRef2;
                f2 f2Var;
                b0 b0Var;
                f2 f2Var2;
                b0 b0Var2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.u;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.p;
                    objectRef2 = (Ref.ObjectRef) this.o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        f2Var2 = (f2) objectRef2.element;
                        if (f2Var2 != null) {
                            f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                        }
                        b0Var2 = (b0) objectRef.element;
                        if (b0Var2 != null) {
                            this.v.d(b0Var2);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        f2Var = (f2) objectRef2.element;
                        if (f2Var != null) {
                            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        }
                        b0Var = (b0) objectRef.element;
                        if (b0Var != null) {
                            throw th2;
                        }
                        this.v.d(b0Var);
                        throw th2;
                    }
                }
                ResultKt.throwOnFailure(obj);
                if (this.v.getState() == u.b.DESTROYED) {
                    return Unit.INSTANCE;
                }
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef = new Ref.ObjectRef();
                try {
                    u.b bVar = this.w;
                    u uVar = this.v;
                    kotlinx.coroutines.p0 p0Var = this.x;
                    Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2 = this.y;
                    this.o = objectRef3;
                    this.p = objectRef;
                    this.q = bVar;
                    this.r = uVar;
                    this.s = p0Var;
                    this.t = function2;
                    this.u = 1;
                    p pVar = new p(IntrinsicsKt.intercepted(this), 1);
                    pVar.C();
                    u.a.Companion companion = u.a.INSTANCE;
                    a aVar = new a(companion.d(bVar), objectRef3, p0Var, companion.a(bVar), pVar, g.b(false, 1, (Object) null), function2);
                    objectRef.element = aVar;
                    Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    uVar.a(aVar);
                    Object objU = pVar.u();
                    if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (objU == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef3;
                    f2Var2 = (f2) objectRef2.element;
                    if (f2Var2 != null) {
                        f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                    }
                    b0Var2 = (b0) objectRef.element;
                    if (b0Var2 != null) {
                        this.v.d(b0Var2);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th2 = th4;
                    objectRef2 = objectRef3;
                    f2Var = (f2) objectRef2.element;
                    if (f2Var != null) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                    }
                    b0Var = (b0) objectRef.element;
                    if (b0Var != null) {
                        throw th2;
                    }
                    this.v.d(b0Var);
                    throw th2;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(u uVar, u.b bVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.q = uVar;
            this.r = bVar;
            this.s = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p0 p0Var = new p0(this.q, this.r, this.s, continuation);
            p0Var.p = obj;
            return p0Var;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
                p2 immediate = g1.c().getImmediate();
                C0025a c0025a = new C0025a(this.q, this.r, p0Var, this.s, null);
                this.o = 1;
                if (i.g(immediate, c0025a, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final Object a(@NotNull u uVar, @NotNull u.b bVar, @NotNull Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objG;
        if (bVar != u.b.INITIALIZED) {
            return (uVar.getState() != u.b.DESTROYED && (objG = q0.g(new p0(uVar, bVar, function2, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objG : Unit.INSTANCE;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    @Nullable
    public static final Object b(@NotNull e0 e0Var, @NotNull u.b bVar, @NotNull Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objA = a(e0Var.getLifecycle(), bVar, function2, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
