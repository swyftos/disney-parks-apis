package a0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0015\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"La0/e1;", "", "<init>", "()V", "La0/e1$a;", "mutator", "", "f", "(La0/e1$a;)V", "R", "La0/b1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(La0/b1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/animation/core/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lwo0/a;", "b", "Lwo0/a;", "mutex", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final wo0.a mutex = wo0.g.b(false, 1, (Object) null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"La0/e1$a;", "", "La0/b1;", "priority", "Lkotlinx/coroutines/f2;", "job", "<init>", "(La0/b1;Lkotlinx/coroutines/f2;)V", "other", "", "a", "(La0/e1$a;)Z", "", "b", "()V", "La0/b1;", "getPriority", "()La0/b1;", "Lkotlinx/coroutines/f2;", "getJob", "()Lkotlinx/coroutines/f2;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final b1 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final kotlinx.coroutines.f2 job;

        public a(@NotNull b1 b1Var, @NotNull kotlinx.coroutines.f2 f2Var) {
            this.priority = b1Var;
            this.job = f2Var;
        }

        public final boolean a(@NotNull a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void b() {
            this.job.cancel(new c1());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {177, 126}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,172:1\n116#2,10:173\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutate$2\n*L\n124#1:173,10\n*E\n"})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f116o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f117p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f118q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f119r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f120s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ b1 f121t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ e1 f122u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f123v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(b1 b1Var, e1 e1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f121t = b1Var;
            this.f122u = e1Var;
            this.f123v = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f121t, this.f122u, this.f123v, continuation);
            bVar.f120s = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, wo0.a] */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            wo0.a aVar2;
            e1 e1Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            a aVar3;
            e1 e1Var2;
            wo0.a aVar4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = this.f119r;
            try {
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f120s;
                        b1 b1Var = this.f121t;
                        kotlinx.coroutines.f2 f2Var = p0Var.getCoroutineContext().get(kotlinx.coroutines.f2.f0);
                        Intrinsics.checkNotNull(f2Var);
                        aVar = new a(b1Var, f2Var);
                        this.f122u.f(aVar);
                        aVar2 = this.f122u.mutex;
                        Function1<Continuation<? super R>, Object> function2 = this.f123v;
                        e1Var = this.f122u;
                        this.f120s = aVar;
                        this.f116o = aVar2;
                        this.f117p = function2;
                        this.f118q = e1Var;
                        this.f119r = 1;
                        if (aVar2.q((Object) null, this) != coroutine_suspended) {
                            function1 = function2;
                        }
                        return coroutine_suspended;
                    }
                    if (r6 != 1) {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        e1Var2 = (e1) this.f117p;
                        aVar4 = (wo0.a) this.f116o;
                        aVar3 = (a) this.f120s;
                        try {
                            ResultKt.throwOnFailure(obj);
                            d1.a(e1Var2.currentMutator, aVar3, null);
                            aVar4.E((Object) null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            d1.a(e1Var2.currentMutator, aVar3, null);
                            throw th;
                        }
                    }
                    e1 e1Var3 = (e1) this.f118q;
                    function1 = (Function1) this.f117p;
                    wo0.a aVar5 = (wo0.a) this.f116o;
                    a aVar6 = (a) this.f120s;
                    ResultKt.throwOnFailure(obj);
                    e1Var = e1Var3;
                    aVar = aVar6;
                    aVar2 = aVar5;
                    this.f120s = aVar;
                    this.f116o = aVar2;
                    this.f117p = e1Var;
                    this.f118q = null;
                    this.f119r = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        wo0.a aVar7 = aVar2;
                        obj = objInvoke;
                        aVar3 = aVar;
                        aVar4 = aVar7;
                        e1Var2 = e1Var;
                        d1.a(e1Var2.currentMutator, aVar3, null);
                        aVar4.E((Object) null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    e1Var2 = e1Var;
                    d1.a(e1Var2.currentMutator, aVar3, null);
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

    public static /* synthetic */ Object e(e1 e1Var, b1 b1Var, Function1 function1, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            b1Var = b1.Default;
        }
        return e1Var.d(b1Var, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a mutator) {
        a aVar;
        do {
            aVar = this.currentMutator.get();
            if (aVar != null && !mutator.a(aVar)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!d1.a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.b();
        }
    }

    @Nullable
    public final <R> Object d(@NotNull b1 b1Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return kotlinx.coroutines.q0.g(new b(b1Var, this, function1, null), continuation);
    }
}
