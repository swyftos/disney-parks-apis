package bn0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineContext;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.v0;
import kotlinx.coroutines.y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\rj\u0002`\u000eH\u0017¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eH\u0096\u0001¢\u0006\u0004\b \u0010!J,\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\n\u0010\u0015\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010.\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00103\u001a\u00060/j\u0002`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u000b\u00105\u001a\u0002048\u0002X\u0082\u0004¨\u00067"}, d2 = {"Lbn0/l;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/y0;", "dispatcher", "", "parallelism", "", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "<init>", "(Lkotlinx/coroutines/l0;ILjava/lang/String;)V", "", "j0", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "d0", "()Ljava/lang/Runnable;", "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "dispatchYield", "toString", "()Ljava/lang/String;", "", "timeMillis", "Lkotlinx/coroutines/n;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/n;)V", "Lkotlinx/coroutines/i1;", "invokeOnTimeout", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/i1;", "g", "Lkotlinx/coroutines/l0;", "h", "I", "i", "Ljava/lang/String;", "Lbn0/q;", "j", "Lbn0/q;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "k", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,154:1\n62#1,18:155\n62#1,18:173\n29#2:191\n29#2:193\n16#3:192\n16#3:194\n*S KotlinDebug\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n*L\n44#1:155,18\n51#1:173,18\n85#1:191\n98#1:193\n85#1:192\n98#1:194\n*E\n"})
public final class l extends kotlinx.coroutines.l0 implements y0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(l.class, "runningWorkers$volatile");
    private final /* synthetic */ y0 f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final kotlinx.coroutines.l0 dispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final q<Runnable> queue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lbn0/l$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lbn0/l;Ljava/lang/Runnable;)V", "", "run", "()V", "a", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher$Worker\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,154:1\n29#2:155\n16#3:156\n*S KotlinDebug\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher$Worker\n*L\n139#1:155\n139#1:156\n*E\n"})
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th) {
                    CoroutineContext.a(EmptyCoroutineContext.INSTANCE, th);
                }
                try {
                    Runnable runnableD0 = l.this.d0();
                    if (runnableD0 == null) {
                        return;
                    }
                    this.currentTask = runnableD0;
                    i++;
                    if (i >= 16 && j.d(l.this.dispatcher, l.this)) {
                        j.c(l.this.dispatcher, l.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = l.this.workerAllocationLock;
                    l lVar = l.this;
                    synchronized (obj) {
                        l.Y().decrementAndGet(lVar);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(@NotNull kotlinx.coroutines.l0 l0Var, int i, @Nullable String str) {
        y0 y0Var = l0Var instanceof y0 ? (y0) l0Var : null;
        this.f = y0Var == null ? v0.a() : y0Var;
        this.dispatcher = l0Var;
        this.parallelism = i;
        this.name = str;
        this.queue = new q<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater Y() {
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable d0() {
        while (true) {
            Runnable runnableE = this.queue.e();
            if (runnableE != null) {
                return runnableE;
            }
            synchronized (this.workerAllocationLock) {
                l.decrementAndGet(this);
                if (this.queue.c() == 0) {
                    return null;
                }
                l.incrementAndGet(this);
            }
        }
    }

    private final boolean j0() {
        synchronized (this.workerAllocationLock) {
            if (l.get(this) >= this.parallelism) {
                return false;
            }
            l.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.l0
    public void dispatch(@NotNull kotlin.coroutines.CoroutineContext context, @NotNull Runnable block) {
        Runnable runnableD0;
        this.queue.a(block);
        if (l.get(this) >= this.parallelism || !j0() || (runnableD0 = d0()) == null) {
            return;
        }
        try {
            j.c(this.dispatcher, this, new a(runnableD0));
        } catch (Throwable th) {
            l.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.l0
    public void dispatchYield(@NotNull kotlin.coroutines.CoroutineContext context, @NotNull Runnable block) {
        Runnable runnableD0;
        this.queue.a(block);
        if (l.get(this) >= this.parallelism || !j0() || (runnableD0 = d0()) == null) {
            return;
        }
        try {
            this.dispatcher.dispatchYield(this, new a(runnableD0));
        } catch (Throwable th) {
            l.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.y0
    @NotNull
    public i1 invokeOnTimeout(long timeMillis, @NotNull Runnable block, @NotNull kotlin.coroutines.CoroutineContext context) {
        return this.f.invokeOnTimeout(timeMillis, block, context);
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    public kotlinx.coroutines.l0 limitedParallelism(int parallelism, @Nullable String name) {
        m.a(parallelism);
        return parallelism >= this.parallelism ? m.b(this, name) : super.limitedParallelism(parallelism, name);
    }

    @Override // kotlinx.coroutines.y0
    public void scheduleResumeAfterDelay(long timeMillis, @NotNull kotlinx.coroutines.n<? super Unit> continuation) {
        this.f.scheduleResumeAfterDelay(timeMillis, continuation);
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getCom.disney.wdpro.dash.dao.f0.NAME_PROPERTY java.lang.String() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }
}
