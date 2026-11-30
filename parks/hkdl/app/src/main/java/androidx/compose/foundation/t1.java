package androidx.compose.foundation;

import com.baidu.location.BDLocation;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0012\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0002\b\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001a\u0010\u0003R(\u0010\u001f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001bj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/foundation/t1;", "", "<init>", "()V", "Landroidx/compose/foundation/t1$a;", "mutator", "", "h", "(Landroidx/compose/foundation/t1$a;)V", "R", "Landroidx/compose/foundation/r1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "f", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "()Z", "i", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lrn0/a;", "b", "Lrn0/a;", "mutex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final rn0.a mutex = rn0.g.b(false, 1, (Object) null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/t1$a;", "", "Landroidx/compose/foundation/r1;", "priority", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Landroidx/compose/foundation/r1;Lkotlinx/coroutines/f2;)V", "other", "", "a", "(Landroidx/compose/foundation/t1$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/r1;", "getPriority", "()Landroidx/compose/foundation/r1;", "Lkotlinx/coroutines/f2;", "getJob", "()Lkotlinx/coroutines/f2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final r1 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final kotlinx.coroutines.f2 job;

        public a(r1 r1Var, kotlinx.coroutines.f2 f2Var) {
            this.priority = r1Var;
            this.job = f2Var;
        }

        public final boolean a(a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void b() {
            this.job.cancel(new s1());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {211, 127}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,206:1\n116#2,10:207\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutate$2\n*L\n125#1:207,10\n*E\n"})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f4157j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f4158k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f4159l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f4160m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private /* synthetic */ Object f4161n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ r1 f4162o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ t1 f4163p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f4164q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(r1 r1Var, t1 t1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4162o = r1Var;
            this.f4163p = t1Var;
            this.f4164q = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f4162o, this.f4163p, this.f4164q, continuation);
            bVar.f4161n = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, rn0.a] */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            rn0.a aVar2;
            t1 t1Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            a aVar3;
            t1 t1Var2;
            rn0.a aVar4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = this.f4160m;
            try {
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4161n;
                        r1 r1Var = this.f4162o;
                        kotlinx.coroutines.f2 f2Var = p0Var.getCoroutineContext().get(kotlinx.coroutines.f2.x0);
                        Intrinsics.checkNotNull(f2Var);
                        aVar = new a(r1Var, f2Var);
                        this.f4163p.h(aVar);
                        aVar2 = this.f4163p.mutex;
                        Function1<Continuation<? super R>, Object> function2 = this.f4164q;
                        t1Var = this.f4163p;
                        this.f4161n = aVar;
                        this.f4157j = aVar2;
                        this.f4158k = function2;
                        this.f4159l = t1Var;
                        this.f4160m = 1;
                        if (aVar2.i((Object) null, this) != coroutine_suspended) {
                            function1 = function2;
                        }
                        return coroutine_suspended;
                    }
                    if (r6 != 1) {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t1Var2 = (t1) this.f4158k;
                        aVar4 = (rn0.a) this.f4157j;
                        aVar3 = (a) this.f4161n;
                        try {
                            ResultKt.throwOnFailure(obj);
                            androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                            aVar4.k((Object) null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                            throw th;
                        }
                    }
                    t1 t1Var3 = (t1) this.f4159l;
                    function1 = (Function1) this.f4158k;
                    rn0.a aVar5 = (rn0.a) this.f4157j;
                    a aVar6 = (a) this.f4161n;
                    ResultKt.throwOnFailure(obj);
                    t1Var = t1Var3;
                    aVar = aVar6;
                    aVar2 = aVar5;
                    this.f4161n = aVar;
                    this.f4157j = aVar2;
                    this.f4158k = t1Var;
                    this.f4159l = null;
                    this.f4160m = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        rn0.a aVar7 = aVar2;
                        obj = objInvoke;
                        aVar3 = aVar;
                        aVar4 = aVar7;
                        t1Var2 = t1Var;
                        androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                        aVar4.k((Object) null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    t1Var2 = t1Var;
                    androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r6.k((Object) null);
                throw th4;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {211, BDLocation.TypeServerError}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,206:1\n116#2,10:207\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n*L\n165#1:207,10\n*E\n"})
    static final class c<R> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f4165j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f4166k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f4167l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f4168m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f4169n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private /* synthetic */ Object f4170o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ r1 f4171p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ t1 f4172q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f4173r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ T f4174s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(r1 r1Var, t1 t1Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t6, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4171p = r1Var;
            this.f4172q = t1Var;
            this.f4173r = function2;
            this.f4174s = t6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f4171p, this.f4172q, this.f4173r, this.f4174s, continuation);
            cVar.f4170o = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, rn0.a] */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            rn0.a aVar2;
            Function2 function2;
            t1 t1Var;
            Object obj2;
            Throwable th;
            a aVar3;
            t1 t1Var2;
            rn0.a aVar4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = this.f4169n;
            try {
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4170o;
                        r1 r1Var = this.f4171p;
                        kotlinx.coroutines.f2 f2Var = p0Var.getCoroutineContext().get(kotlinx.coroutines.f2.x0);
                        Intrinsics.checkNotNull(f2Var);
                        aVar = new a(r1Var, f2Var);
                        this.f4172q.h(aVar);
                        aVar2 = this.f4172q.mutex;
                        function2 = this.f4173r;
                        Object obj3 = this.f4174s;
                        t1Var = this.f4172q;
                        this.f4170o = aVar;
                        this.f4165j = aVar2;
                        this.f4166k = function2;
                        this.f4167l = obj3;
                        this.f4168m = t1Var;
                        this.f4169n = 1;
                        if (aVar2.i((Object) null, this) != coroutine_suspended) {
                            obj2 = obj3;
                        }
                        return coroutine_suspended;
                    }
                    if (r6 != 1) {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t1Var2 = (t1) this.f4166k;
                        aVar4 = (rn0.a) this.f4165j;
                        aVar3 = (a) this.f4170o;
                        try {
                            ResultKt.throwOnFailure(obj);
                            androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                            aVar4.k((Object) null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                            throw th;
                        }
                    }
                    t1 t1Var3 = (t1) this.f4168m;
                    obj2 = this.f4167l;
                    function2 = (Function2) this.f4166k;
                    rn0.a aVar5 = (rn0.a) this.f4165j;
                    a aVar6 = (a) this.f4170o;
                    ResultKt.throwOnFailure(obj);
                    t1Var = t1Var3;
                    aVar = aVar6;
                    aVar2 = aVar5;
                    this.f4170o = aVar;
                    this.f4165j = aVar2;
                    this.f4166k = t1Var;
                    this.f4167l = null;
                    this.f4168m = null;
                    this.f4169n = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != coroutine_suspended) {
                        rn0.a aVar7 = aVar2;
                        obj = objInvoke;
                        aVar3 = aVar;
                        aVar4 = aVar7;
                        t1Var2 = t1Var;
                        androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                        aVar4.k((Object) null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    t1Var2 = t1Var;
                    androidx.camera.view.i.a(t1Var2.currentMutator, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r6.k((Object) null);
                throw th4;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ Object e(t1 t1Var, r1 r1Var, Function1 function1, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            r1Var = r1.Default;
        }
        return t1Var.d(r1Var, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(a mutator) {
        a aVar;
        do {
            aVar = this.currentMutator.get();
            if (aVar != null && !mutator.a(aVar)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!androidx.camera.view.i.a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.b();
        }
    }

    public final <R> Object d(r1 r1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return kotlinx.coroutines.q0.g(new b(r1Var, this, function1, null), continuation);
    }

    public final <T, R> Object f(T t6, r1 r1Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        return kotlinx.coroutines.q0.g(new c(r1Var, this, function2, t6, null), continuation);
    }

    @PublishedApi
    public final boolean g() {
        return rn0.a.a.b(this.mutex, (Object) null, 1, (Object) null);
    }

    @PublishedApi
    public final void i() {
        rn0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
    }
}
