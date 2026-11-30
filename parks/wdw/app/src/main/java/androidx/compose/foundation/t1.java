package androidx.compose.foundation;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0012\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0002\b\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001a\u0010\u0003R(\u0010\u001f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001bj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/foundation/t1;", "", "<init>", "()V", "Landroidx/compose/foundation/t1$a;", "mutator", "", "h", "(Landroidx/compose/foundation/t1$a;)V", "R", "Landroidx/compose/foundation/r1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "f", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "()Z", "i", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lwo0/a;", "b", "Lwo0/a;", "mutex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final wo0.a mutex = wo0.g.b(false, 1, (Object) null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/t1$a;", "", "Landroidx/compose/foundation/r1;", "priority", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Landroidx/compose/foundation/r1;Lkotlinx/coroutines/f2;)V", "other", "", "a", "(Landroidx/compose/foundation/t1$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/r1;", "getPriority", "()Landroidx/compose/foundation/r1;", "Lkotlinx/coroutines/f2;", "getJob", "()Lkotlinx/coroutines/f2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final r1 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final kotlinx.coroutines.f2 job;

        public a(@NotNull r1 r1Var, @NotNull kotlinx.coroutines.f2 f2Var) {
            this.priority = r1Var;
            this.job = f2Var;
        }

        public final boolean a(@NotNull a other) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4356o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f4357p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f4358q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f4359r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f4360s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ r1 f4361t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ t1 f4362u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f4363v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(r1 r1Var, t1 t1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4361t = r1Var;
            this.f4362u = t1Var;
            this.f4363v = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f4361t, this.f4362u, this.f4363v, continuation);
            bVar.f4360s = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, wo0.a] */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            wo0.a aVar2;
            t1 t1Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            a aVar3;
            t1 t1Var2;
            wo0.a aVar4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = this.f4359r;
            try {
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4360s;
                        r1 r1Var = this.f4361t;
                        kotlinx.coroutines.f2 f2Var = p0Var.getCoroutineContext().get(kotlinx.coroutines.f2.f0);
                        Intrinsics.checkNotNull(f2Var);
                        aVar = new a(r1Var, f2Var);
                        this.f4362u.h(aVar);
                        aVar2 = this.f4362u.mutex;
                        Function1<Continuation<? super R>, Object> function2 = this.f4363v;
                        t1Var = this.f4362u;
                        this.f4360s = aVar;
                        this.f4356o = aVar2;
                        this.f4357p = function2;
                        this.f4358q = t1Var;
                        this.f4359r = 1;
                        if (aVar2.q((Object) null, this) != coroutine_suspended) {
                            function1 = function2;
                        }
                        return coroutine_suspended;
                    }
                    if (r6 != 1) {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t1Var2 = (t1) this.f4357p;
                        aVar4 = (wo0.a) this.f4356o;
                        aVar3 = (a) this.f4360s;
                        try {
                            ResultKt.throwOnFailure(obj);
                            a0.d1.a(t1Var2.currentMutator, aVar3, null);
                            aVar4.E((Object) null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            a0.d1.a(t1Var2.currentMutator, aVar3, null);
                            throw th;
                        }
                    }
                    t1 t1Var3 = (t1) this.f4358q;
                    function1 = (Function1) this.f4357p;
                    wo0.a aVar5 = (wo0.a) this.f4356o;
                    a aVar6 = (a) this.f4360s;
                    ResultKt.throwOnFailure(obj);
                    t1Var = t1Var3;
                    aVar = aVar6;
                    aVar2 = aVar5;
                    this.f4360s = aVar;
                    this.f4356o = aVar2;
                    this.f4357p = t1Var;
                    this.f4358q = null;
                    this.f4359r = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        wo0.a aVar7 = aVar2;
                        obj = objInvoke;
                        aVar3 = aVar;
                        aVar4 = aVar7;
                        t1Var2 = t1Var;
                        a0.d1.a(t1Var2.currentMutator, aVar3, null);
                        aVar4.E((Object) null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    t1Var2 = t1Var;
                    a0.d1.a(t1Var2.currentMutator, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r6.E((Object) null);
                throw th4;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {211, 167}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,206:1\n116#2,10:207\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n*L\n165#1:207,10\n*E\n"})
    static final class c<R> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4364o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f4365p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f4366q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f4367r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f4368s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f4369t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ r1 f4370u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ t1 f4371v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f4372w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ T f4373x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(r1 r1Var, t1 t1Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4370u = r1Var;
            this.f4371v = t1Var;
            this.f4372w = function2;
            this.f4373x = t5;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f4370u, this.f4371v, this.f4372w, this.f4373x, continuation);
            cVar.f4369t = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, wo0.a] */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            wo0.a aVar2;
            Function2 function2;
            t1 t1Var;
            Object obj2;
            Throwable th;
            a aVar3;
            t1 t1Var2;
            wo0.a aVar4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = this.f4368s;
            try {
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4369t;
                        r1 r1Var = this.f4370u;
                        kotlinx.coroutines.f2 f2Var = p0Var.getCoroutineContext().get(kotlinx.coroutines.f2.f0);
                        Intrinsics.checkNotNull(f2Var);
                        aVar = new a(r1Var, f2Var);
                        this.f4371v.h(aVar);
                        aVar2 = this.f4371v.mutex;
                        function2 = this.f4372w;
                        Object obj3 = this.f4373x;
                        t1Var = this.f4371v;
                        this.f4369t = aVar;
                        this.f4364o = aVar2;
                        this.f4365p = function2;
                        this.f4366q = obj3;
                        this.f4367r = t1Var;
                        this.f4368s = 1;
                        if (aVar2.q((Object) null, this) != coroutine_suspended) {
                            obj2 = obj3;
                        }
                        return coroutine_suspended;
                    }
                    if (r6 != 1) {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t1Var2 = (t1) this.f4365p;
                        aVar4 = (wo0.a) this.f4364o;
                        aVar3 = (a) this.f4369t;
                        try {
                            ResultKt.throwOnFailure(obj);
                            a0.d1.a(t1Var2.currentMutator, aVar3, null);
                            aVar4.E((Object) null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            a0.d1.a(t1Var2.currentMutator, aVar3, null);
                            throw th;
                        }
                    }
                    t1 t1Var3 = (t1) this.f4367r;
                    obj2 = this.f4366q;
                    function2 = (Function2) this.f4365p;
                    wo0.a aVar5 = (wo0.a) this.f4364o;
                    a aVar6 = (a) this.f4369t;
                    ResultKt.throwOnFailure(obj);
                    t1Var = t1Var3;
                    aVar = aVar6;
                    aVar2 = aVar5;
                    this.f4369t = aVar;
                    this.f4364o = aVar2;
                    this.f4365p = t1Var;
                    this.f4366q = null;
                    this.f4367r = null;
                    this.f4368s = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != coroutine_suspended) {
                        wo0.a aVar7 = aVar2;
                        obj = objInvoke;
                        aVar3 = aVar;
                        aVar4 = aVar7;
                        t1Var2 = t1Var;
                        a0.d1.a(t1Var2.currentMutator, aVar3, null);
                        aVar4.E((Object) null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    t1Var2 = t1Var;
                    a0.d1.a(t1Var2.currentMutator, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r6.E((Object) null);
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
        } while (!a0.d1.a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.b();
        }
    }

    @Nullable
    public final <R> Object d(@NotNull r1 r1Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return kotlinx.coroutines.q0.g(new b(r1Var, this, function1, null), continuation);
    }

    @Nullable
    public final <T, R> Object f(T t5, @NotNull r1 r1Var, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        return kotlinx.coroutines.q0.g(new c(r1Var, this, function2, t5, null), continuation);
    }

    @PublishedApi
    public final boolean g() {
        return wo0.a.a.b(this.mutex, (Object) null, 1, (Object) null);
    }

    @PublishedApi
    public final void i() {
        wo0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
    }
}
