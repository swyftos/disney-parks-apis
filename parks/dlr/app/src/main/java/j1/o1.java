package j1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lj1/o1;", "", "<init>", "()V", "Lj1/o1$a;", "mutator", "", "f", "(Lj1/o1$a;)V", "R", "Landroidx/compose/foundation/r1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "e", "(Lkotlin/jvm/functions/Function0;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material3/internal/InternalAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lgn0/a;", "b", "Lgn0/a;", "mutex", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final gn0.a mutex = gn0.g.b(false, 1, (Object) null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lj1/o1$a;", "", "Landroidx/compose/foundation/r1;", "priority", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Landroidx/compose/foundation/r1;Lkotlinx/coroutines/f2;)V", "other", "", "a", "(Lj1/o1$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/r1;", "getPriority", "()Landroidx/compose/foundation/r1;", "Lkotlinx/coroutines/f2;", "getJob", "()Lkotlinx/coroutines/f2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final androidx.compose.foundation.r1 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final kotlinx.coroutines.f2 job;

        public a(@NotNull androidx.compose.foundation.r1 r1Var, @NotNull kotlinx.coroutines.f2 f2Var) {
            this.priority = r1Var;
            this.job = f2Var;
        }

        public final boolean a(@NotNull a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void b() {
            kotlinx.coroutines.f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {179, 103}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/material3/internal/InternalMutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,174:1\n116#2,10:175\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/material3/internal/InternalMutatorMutex$mutate$2\n*L\n101#1:175,10\n*E\n"})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f16680o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f16681p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f16682q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f16683r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f16684s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.r1 f16685t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ o1 f16686u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f16687v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.r1 r1Var, o1 o1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16685t = r1Var;
            this.f16686u = o1Var;
            this.f16687v = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f16685t, this.f16686u, this.f16687v, continuation);
            bVar.f16684s = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gn0.a, int] */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            gn0.a aVar2;
            o1 o1Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            a aVar3;
            o1 o1Var2;
            gn0.a aVar4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = this.f16683r;
            try {
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f16684s;
                        androidx.compose.foundation.r1 r1Var = this.f16685t;
                        kotlinx.coroutines.f2 f2Var = p0Var.getCoroutineContext().get(kotlinx.coroutines.f2.f0);
                        Intrinsics.checkNotNull(f2Var);
                        aVar = new a(r1Var, f2Var);
                        this.f16686u.f(aVar);
                        aVar2 = this.f16686u.mutex;
                        Function1<Continuation<? super R>, Object> function2 = this.f16687v;
                        o1Var = this.f16686u;
                        this.f16684s = aVar;
                        this.f16680o = aVar2;
                        this.f16681p = function2;
                        this.f16682q = o1Var;
                        this.f16683r = 1;
                        if (aVar2.q((Object) null, this) != coroutine_suspended) {
                            function1 = function2;
                        }
                        return coroutine_suspended;
                    }
                    if (r6 != 1) {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o1Var2 = (o1) this.f16681p;
                        aVar4 = (gn0.a) this.f16680o;
                        aVar3 = (a) this.f16684s;
                        try {
                            ResultKt.throwOnFailure(obj);
                            a0.d1.a(o1Var2.currentMutator, aVar3, null);
                            aVar4.u((Object) null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            a0.d1.a(o1Var2.currentMutator, aVar3, null);
                            throw th;
                        }
                    }
                    o1 o1Var3 = (o1) this.f16682q;
                    function1 = (Function1) this.f16681p;
                    gn0.a aVar5 = (gn0.a) this.f16680o;
                    a aVar6 = (a) this.f16684s;
                    ResultKt.throwOnFailure(obj);
                    o1Var = o1Var3;
                    aVar = aVar6;
                    aVar2 = aVar5;
                    this.f16684s = aVar;
                    this.f16680o = aVar2;
                    this.f16681p = o1Var;
                    this.f16682q = null;
                    this.f16683r = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        gn0.a aVar7 = aVar2;
                        obj = objInvoke;
                        aVar3 = aVar;
                        aVar4 = aVar7;
                        o1Var2 = o1Var;
                        a0.d1.a(o1Var2.currentMutator, aVar3, null);
                        aVar4.u((Object) null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    o1Var2 = o1Var;
                    a0.d1.a(o1Var2.currentMutator, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r6.u((Object) null);
                throw th4;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a mutator) {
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
    public final <R> Object d(@NotNull androidx.compose.foundation.r1 r1Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return kotlinx.coroutines.q0.g(new b(r1Var, this, function1, null), continuation);
    }

    public final boolean e(@NotNull Function0<Unit> block) {
        boolean zB = gn0.a.a.b(this.mutex, (Object) null, 1, (Object) null);
        if (!zB) {
            return zB;
        }
        try {
            block.invoke();
            return zB;
        } finally {
            gn0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        }
    }
}
