package androidx.p001lifecycle;

import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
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
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\r\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/u;", "Landroidx/lifecycle/u$b;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/e0;", "b", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class z0 {

    /* JADX INFO: renamed from: androidx.lifecycle.z0$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8597j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f8598k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ u f8599l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ u.b f8600m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8601n;

        /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a, reason: from Kotlin metadata and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {BDLocation.TypeNetWorkLocation}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n351#2,11:161\n1#3:172\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n96#1:161,11\n*E\n"})
        static final class C0115a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f8602j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f8603k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f8604l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f8605m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f8606n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f8607o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f8608p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ u f8609q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ u.b f8610r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.p0 f8611s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8612t;

            /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a$a */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class a implements b0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ u.a f8613a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.ObjectRef<f2> f8614b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.p0 f8615c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ u.a f8616d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ n<Unit> f8617e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ rn0.a f8618f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8619g;

                /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a$a$a, reason: from Kotlin metadata and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {166, 110}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"}, v = 1)
                @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,160:1\n116#2,11:161\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n110#1:161,11\n*E\n"})
                static final class C0116a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f8620j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    Object f8621k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    int f8622l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    final /* synthetic */ rn0.a f8623m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8624n;

                    /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a$a$a$a, reason: from Kotlin metadata and collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                    static final class C0117a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        int f8625j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        private /* synthetic */ Object f8626k;

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8627l;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0117a(Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0117a> continuation) {
                            super(2, continuation);
                            this.f8627l = function2;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0117a c0117a = new C0117a(this.f8627l, continuation);
                            c0117a.f8626k = obj;
                            return c0117a;
                        }

                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i6 = this.f8625j;
                            if (i6 == 0) {
                                ResultKt.throwOnFailure(obj);
                                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f8626k;
                                Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2 = this.f8627l;
                                this.f8625j = 1;
                                if (function2.invoke(p0Var, this) == coroutine_suspended) {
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

                        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0116a(rn0.a aVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0116a> continuation) {
                        super(2, continuation);
                        this.f8623m = aVar;
                        this.f8624n = function2;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0116a(this.f8623m, this.f8624n, continuation);
                    }

                    public final Object invokeSuspend(Object obj) throws Throwable {
                        rn0.a aVar;
                        Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2;
                        Throwable th;
                        rn0.a aVar2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f8622l;
                        try {
                            if (i6 == 0) {
                                ResultKt.throwOnFailure(obj);
                                aVar = this.f8623m;
                                function2 = this.f8624n;
                                this.f8620j = aVar;
                                this.f8621k = function2;
                                this.f8622l = 1;
                                if (aVar.i((Object) null, this) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                aVar2 = (rn0.a) this.f8620j;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    Unit unit = Unit.INSTANCE;
                                    aVar2.k((Object) null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th2) {
                                    th = th2;
                                    aVar2.k((Object) null);
                                    throw th;
                                }
                            }
                            function2 = (Function2) this.f8621k;
                            rn0.a aVar3 = (rn0.a) this.f8620j;
                            ResultKt.throwOnFailure(obj);
                            aVar = aVar3;
                            C0117a c0117a = new C0117a(function2, null);
                            this.f8620j = aVar;
                            this.f8621k = null;
                            this.f8622l = 2;
                            if (q0.g(c0117a, this) != coroutine_suspended) {
                                aVar2 = aVar;
                                Unit unit2 = Unit.INSTANCE;
                                aVar2.k((Object) null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th3) {
                            rn0.a aVar4 = aVar;
                            th = th3;
                            aVar2 = aVar4;
                            aVar2.k((Object) null);
                            throw th;
                        }
                    }

                    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                a(u.a aVar, Ref.ObjectRef<f2> objectRef, kotlinx.coroutines.p0 p0Var, u.a aVar2, n<? super Unit> nVar, rn0.a aVar3, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
                    this.f8613a = aVar;
                    this.f8614b = objectRef;
                    this.f8615c = p0Var;
                    this.f8616d = aVar2;
                    this.f8617e = nVar;
                    this.f8618f = aVar3;
                    this.f8619g = function2;
                }

                @Override // androidx.p001lifecycle.b0
                public final void onStateChanged(e0 e0Var, u.a aVar) {
                    Intrinsics.checkNotNullParameter(e0Var, "<unused var>");
                    Intrinsics.checkNotNullParameter(aVar, "event");
                    if (aVar == this.f8613a) {
                        this.f8614b.element = i.d(this.f8615c, (CoroutineContext) null, (r0) null, new C0116a(this.f8618f, this.f8619g, null), 3, (Object) null);
                        return;
                    }
                    if (aVar == this.f8616d) {
                        f2 f2Var = (f2) this.f8614b.element;
                        if (f2Var != null) {
                            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.f8614b.element = null;
                    }
                    if (aVar == u.a.ON_DESTROY) {
                        n<Unit> nVar = this.f8617e;
                        Result.Companion companion = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0115a(u uVar, u.b bVar, kotlinx.coroutines.p0 p0Var, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0115a> continuation) {
                super(2, continuation);
                this.f8609q = uVar;
                this.f8610r = bVar;
                this.f8611s = p0Var;
                this.f8612t = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0115a(this.f8609q, this.f8610r, this.f8611s, this.f8612t, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
            /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef objectRef;
                Throwable th;
                Ref.ObjectRef objectRef2;
                f2 f2Var;
                b0 b0Var;
                f2 f2Var2;
                b0 b0Var2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f8608p;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.f8603k;
                    objectRef2 = (Ref.ObjectRef) this.f8602j;
                    try {
                        ResultKt.throwOnFailure(obj);
                        f2Var2 = (f2) objectRef2.element;
                        if (f2Var2 != null) {
                            f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                        }
                        b0Var2 = (b0) objectRef.element;
                        if (b0Var2 != null) {
                            this.f8609q.d(b0Var2);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        f2Var = (f2) objectRef2.element;
                        if (f2Var != null) {
                            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                        }
                        b0Var = (b0) objectRef.element;
                        if (b0Var != null) {
                            throw th;
                        }
                        this.f8609q.d(b0Var);
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
                if (this.f8609q.getState() == u.b.DESTROYED) {
                    return Unit.INSTANCE;
                }
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef = new Ref.ObjectRef();
                try {
                    u.b bVar = this.f8610r;
                    u uVar = this.f8609q;
                    kotlinx.coroutines.p0 p0Var = this.f8611s;
                    Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2 = this.f8612t;
                    this.f8602j = objectRef3;
                    this.f8603k = objectRef;
                    this.f8604l = bVar;
                    this.f8605m = uVar;
                    this.f8606n = p0Var;
                    this.f8607o = function2;
                    this.f8608p = 1;
                    p pVar = new p(IntrinsicsKt.intercepted(this), 1);
                    pVar.D();
                    u.a.Companion companion = u.a.INSTANCE;
                    a aVar = new a(companion.d(bVar), objectRef3, p0Var, companion.a(bVar), pVar, g.b(false, 1, (Object) null), function2);
                    objectRef.element = aVar;
                    Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    uVar.a(aVar);
                    Object objV = pVar.v();
                    if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (objV == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef3;
                    f2Var2 = (f2) objectRef2.element;
                    if (f2Var2 != null) {
                        f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                    }
                    b0Var2 = (b0) objectRef.element;
                    if (b0Var2 != null) {
                        this.f8609q.d(b0Var2);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    objectRef2 = objectRef3;
                    f2Var = (f2) objectRef2.element;
                    if (f2Var != null) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                    }
                    b0Var = (b0) objectRef.element;
                    if (b0Var != null) {
                        throw th;
                    }
                    this.f8609q.d(b0Var);
                    throw th;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(u uVar, u.b bVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.f8599l = uVar;
            this.f8600m = bVar;
            this.f8601n = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p0 p0Var = new p0(this.f8599l, this.f8600m, this.f8601n, continuation);
            p0Var.f8598k = obj;
            return p0Var;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8597j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f8598k;
                p2 immediate = g1.c().getImmediate();
                C0115a c0115a = new C0115a(this.f8599l, this.f8600m, p0Var, this.f8601n, null);
                this.f8597j = 1;
                if (i.g(immediate, c0115a, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object a(u uVar, u.b bVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objG;
        if (bVar != u.b.INITIALIZED) {
            return (uVar.getState() != u.b.DESTROYED && (objG = q0.g(new p0(uVar, bVar, function2, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objG : Unit.INSTANCE;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    public static final Object b(e0 e0Var, u.b bVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objA = a(e0Var.getLifecycle(), bVar, function2, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
