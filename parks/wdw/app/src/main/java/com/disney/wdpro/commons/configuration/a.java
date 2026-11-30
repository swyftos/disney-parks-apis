package com.disney.wdpro.commons.configuration;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import wo0.g;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\u000b\u001a\u00060\tj\u0002`\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commons/configuration/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "<init>", "()V", "", "c", "Lkotlin/Function0;", "onForeground", "onBackground", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "d", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/AutoCloseable;", "Landroidx/lifecycle/e0;", "owner", "onStart", "(Landroidx/lifecycle/e0;)V", "onStop", "Ljava/util/concurrent/atomic/AtomicBoolean;", "installed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicLong;", "idGenerator", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/commons/configuration/b;", "listeners", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lwo0/a;", "mutex", "Lwo0/a;", "", "value", "isInForeground", "Z", "()Z", "a", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppVisibilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager\n*L\n1#1,88:1\n69#1,8:89\n69#1,8:97\n*S KotlinDebug\n*F\n+ 1 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager\n*L\n60#1:89,8\n65#1:97,8\n*E\n"})
public final class a implements DefaultLifecycleObserver {
    private static volatile boolean isInForeground;

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    private static final AtomicBoolean installed = new AtomicBoolean(false);

    @NotNull
    private static final AtomicLong idGenerator = new AtomicLong(0);

    @NotNull
    private static final ConcurrentHashMap<Long, Callbacks> listeners = new ConcurrentHashMap<>();

    @NotNull
    private static final p0 scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.a()));

    @NotNull
    private static final wo0.a mutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: com.disney.wdpro.commons.configuration.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commons/configuration/a$a;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "id", "<init>", "(J)V", "", "close", "()V", "J", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class C0002a implements AutoCloseable {

        @NotNull
        private final AtomicBoolean closed = new AtomicBoolean(false);
        private final long id;

        public C0002a(long j) {
            this.id = j;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.closed.compareAndSet(false, true)) {
                a.listeners.remove(Long.valueOf(this.id));
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.configuration.AppVisibilityManager$onStart$$inlined$notifyAll$1", f = "AppVisibilityManager.kt", i = {0, 0, 0}, l = {94}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nAppVisibilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager$notifyAll$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager\n*L\n1#1,88:1\n116#2,8:89\n125#2,2:101\n216#3:97\n217#3:100\n1#4:98\n60#5:99\n*S KotlinDebug\n*F\n+ 1 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager$notifyAll$1\n*L\n70#1:89,8\n70#1:101,2\n71#1:97\n71#1:100\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public b(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            wo0.a aVar;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                wo0.a aVar2 = a.mutex;
                this.L$0 = p0Var;
                this.L$1 = aVar2;
                this.I$0 = 0;
                this.label = 1;
                if (aVar2.q((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (wo0.a) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Iterator it = a.listeners.entrySet().iterator();
                while (it.hasNext()) {
                    Callbacks callbacks = (Callbacks) ((Map.Entry) it.next()).getValue();
                    try {
                        Result.Companion companion = Result.Companion;
                        callbacks.b().invoke();
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
                Unit unit = Unit.INSTANCE;
                aVar.E((Object) null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                aVar.E((Object) null);
                throw th2;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.configuration.AppVisibilityManager$onStop$$inlined$notifyAll$1", f = "AppVisibilityManager.kt", i = {0, 0, 0}, l = {94}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nAppVisibilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager$notifyAll$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager\n*L\n1#1,88:1\n116#2,8:89\n125#2,2:101\n216#3:97\n217#3:100\n1#4:98\n65#5:99\n*S KotlinDebug\n*F\n+ 1 AppVisibilityManager.kt\ncom/disney/wdpro/commons/configuration/AppVisibilityManager$notifyAll$1\n*L\n70#1:89,8\n70#1:101,2\n71#1:97\n71#1:100\n*E\n"})
    public static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public c(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            wo0.a aVar;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                wo0.a aVar2 = a.mutex;
                this.L$0 = p0Var;
                this.L$1 = aVar2;
                this.I$0 = 0;
                this.label = 1;
                if (aVar2.q((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (wo0.a) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Iterator it = a.listeners.entrySet().iterator();
                while (it.hasNext()) {
                    Callbacks callbacks = (Callbacks) ((Map.Entry) it.next()).getValue();
                    try {
                        Result.Companion companion = Result.Companion;
                        callbacks.a().invoke();
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
                Unit unit = Unit.INSTANCE;
                aVar.E((Object) null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                aVar.E((Object) null);
                throw th2;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private a() {
    }

    public final void c() {
        if (installed.compareAndSet(false, true)) {
            u lifecycle = x0.i.a().getLifecycle();
            isInForeground = lifecycle.b().isAtLeast(u.b.STARTED);
            lifecycle.a(this);
        }
    }

    @NotNull
    public final AutoCloseable d(@NotNull Function0<Unit> onForeground, @NotNull Function0<Unit> onBackground) {
        Intrinsics.checkNotNullParameter(onForeground, "onForeground");
        Intrinsics.checkNotNullParameter(onBackground, "onBackground");
        c();
        long jIncrementAndGet = idGenerator.incrementAndGet();
        listeners.put(Long.valueOf(jIncrementAndGet), new Callbacks(onForeground, onBackground));
        if (isInForeground) {
            onForeground.invoke();
        }
        return new C0002a(jIncrementAndGet);
    }

    public /* bridge */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public /* bridge */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public void onStart(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        isInForeground = true;
        i.d(scope, (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
    }

    public void onStop(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        isInForeground = false;
        i.d(scope, (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
    }
}
