package ae;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 $*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004&(+/B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u000f\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000eJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010!\u001a\u00020\fH\u0014¢\u0006\u0004\b!\u0010\u000eJ\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u000bJ\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R%\u00107\u001a\f02R\b\u0012\u0004\u0012\u00028\u00000\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u0010;\u001a\b\u0012\u0002\b\u0003\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010BR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010B¨\u0006C"}, d2 = {"Lae/j;", "T", "", "", "name", "Lae/j$c;", "workHandler", "<init>", "(Ljava/lang/String;Lae/j$c;)V", "", "r", "()V", "", "n", "()Z", "s", "()Ljava/lang/Object;", "q", "j", "l", "()Ljava/lang/String;", "Ljava/lang/Runnable;", "initialJob", "v", "(Ljava/lang/Runnable;)V", "finalJob", "u", "item", "o", "(Ljava/lang/Object;)Z", "x", "p", "t", "i", "w", "Lae/j$b;", "k", "()Lae/j$b;", "a", "Ljava/lang/String;", "b", "Lae/j$c;", "Ljava/util/concurrent/ExecutorService;", "c", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/Queue;", "d", "Ljava/util/Queue;", "workQueue", "Lae/j$d;", "e", "Lkotlin/Lazy;", "m", "()Lae/j$d;", "workProcessor", "Ljava/util/concurrent/Future;", "f", "Ljava/util/concurrent/Future;", "workProcessorFuture", "g", "Lae/j$b;", "state", "h", "Ljava/lang/Object;", "activenessMutex", "Ljava/lang/Runnable;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class j<T> {

    @NotNull
    private static final a k = new a(null);
    public static final int l = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final c<T> workHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private ExecutorService executorService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Queue<T> workQueue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Lazy workProcessor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private Future<?> workProcessorFuture;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private volatile b state;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Object activenessMutex;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private volatile Runnable initialJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private volatile Runnable finalJob;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lae/j$a;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lae/j$b;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "ACTIVE", "PAUSED", "SHUTDOWN", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum b {
        NOT_STARTED,
        ACTIVE,
        PAUSED,
        SHUTDOWN
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lae/j$c;", "W", "", "item", "", "a", "(Ljava/lang/Object;)Z", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface c<W> {
        boolean a(W item);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0081\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lae/j$d;", "Ljava/lang/Runnable;", "<init>", "(Lae/j;)V", "", "run", "()V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            while (true) {
                if (Thread.interrupted() || ((j) j.this).state != b.ACTIVE || !j.this.i() || !j.this.n()) {
                    z = true;
                    break;
                }
                try {
                    Object objQ = j.this.q();
                    if (objQ != null) {
                        if (!((j) j.this).workHandler.a(objQ)) {
                            z = false;
                            break;
                        }
                        j.this.s();
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                    t.f("MobileCore", j.this.l(), "Exception encountered while processing item. " + e, new Object[0]);
                }
            }
            Object obj = ((j) j.this).activenessMutex;
            j<T> jVar = j.this;
            synchronized (obj) {
                try {
                    ((j) jVar).workProcessorFuture = null;
                    if (z && ((j) jVar).state == b.ACTIVE && jVar.n()) {
                        t.e("MobileCore", jVar.l(), "Auto resuming work processor.", new Object[0]);
                        jVar.t();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\f0\u0001R\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lae/j$d;", "Lae/j;", "f", "()Lae/j$d;"}, k = 3, mv = {1, 5, 1})
    static final class e extends Lambda implements Function0<j<T>.d> {
        final /* synthetic */ j<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(j<T> jVar) {
            super(0);
            this.l = jVar;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final j<T>.d invoke() {
            return this.l.new d();
        }
    }

    public j(@NotNull String str, @NotNull c<T> cVar) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(cVar, "workHandler");
        this.name = str;
        this.workHandler = cVar;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.executorService = executorServiceNewSingleThreadExecutor;
        this.workQueue = new ConcurrentLinkedQueue();
        this.workProcessor = LazyKt.lazy(new e(this));
        this.state = b.NOT_STARTED;
        this.activenessMutex = new Object();
    }

    private final void j() {
        Runnable runnable = this.finalJob;
        if (runnable == null) {
            return;
        }
        this.executorService.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String l() {
        return "SerialWorkDispatcher-" + this.name;
    }

    private final j<T>.d m() {
        return (d) this.workProcessor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n() {
        return this.workQueue.peek() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T q() {
        return this.workQueue.peek();
    }

    private final void r() {
        Runnable runnable = this.initialJob;
        if (runnable == null) {
            return;
        }
        this.executorService.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T s() {
        return this.workQueue.poll();
    }

    protected boolean i() {
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final b getState() {
        return this.state;
    }

    public final boolean o(T item) {
        synchronized (this.activenessMutex) {
            if (this.state == b.SHUTDOWN) {
                return false;
            }
            this.workQueue.offer(item);
            if (this.state == b.ACTIVE) {
                t();
            }
            return true;
        }
    }

    public final boolean p() {
        synchronized (this.activenessMutex) {
            if (this.state == b.SHUTDOWN) {
                throw new IllegalStateException("Cannot pause SerialWorkDispatcher (" + this.name + "). Already shutdown.");
            }
            if (this.state == b.ACTIVE) {
                this.state = b.PAUSED;
                return true;
            }
            t.a("MobileCore", l(), "SerialWorkDispatcher (" + this.name + ") is not active.", new Object[0]);
            return false;
        }
    }

    public final boolean t() {
        synchronized (this.activenessMutex) {
            if (this.state == b.SHUTDOWN) {
                throw new IllegalStateException("Cannot resume SerialWorkDispatcher (" + this.name + "). Already shutdown.");
            }
            if (this.state == b.NOT_STARTED) {
                t.a("MobileCore", l(), "SerialWorkDispatcher (" + this.name + ") has not started.", new Object[0]);
                return false;
            }
            this.state = b.ACTIVE;
            Future<?> future = this.workProcessorFuture;
            if ((future != null && !future.isDone()) || !i()) {
                return true;
            }
            this.workProcessorFuture = this.executorService.submit(m());
            return true;
        }
    }

    public final void u(@NotNull Runnable finalJob) {
        Intrinsics.checkNotNullParameter(finalJob, "finalJob");
        this.finalJob = finalJob;
    }

    public final void v(@NotNull Runnable initialJob) {
        Intrinsics.checkNotNullParameter(initialJob, "initialJob");
        this.initialJob = initialJob;
    }

    public final void w() {
        synchronized (this.activenessMutex) {
            try {
                b bVar = this.state;
                b bVar2 = b.SHUTDOWN;
                if (bVar == bVar2) {
                    return;
                }
                this.state = bVar2;
                Future<?> future = this.workProcessorFuture;
                if (future != null) {
                    future.cancel(true);
                }
                this.workProcessorFuture = null;
                this.workQueue.clear();
                Unit unit = Unit.INSTANCE;
                j();
                this.executorService.shutdown();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean x() {
        synchronized (this.activenessMutex) {
            if (this.state == b.SHUTDOWN) {
                throw new IllegalStateException("Cannot start SerialWorkDispatcher (" + this.name + "). Already shutdown.");
            }
            if (this.state == b.NOT_STARTED) {
                this.state = b.ACTIVE;
                r();
                t();
                return true;
            }
            t.a("MobileCore", l(), "SerialWorkDispatcher (" + this.name + ") has already started.", new Object[0]);
            return false;
        }
    }
}
