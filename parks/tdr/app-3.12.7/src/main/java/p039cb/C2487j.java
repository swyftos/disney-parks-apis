package p039cb;

import Ca.i;
import Ca.j;
import Xa.InterfaceC2046e0;
import Xa.InterfaceC2063n;
import Xa.K;
import Xa.S;
import Xa.V;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.DispatchException;
import p144kotlin.Metadata;
import p337za.G;

/* JADX INFO: renamed from: cb.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J,\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\n\u0010\u0015\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00102\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004¨\u00066"}, d2 = {"Lcb/j;", "LXa/K;", "LXa/V;", "dispatcher", "", "parallelism", "", "name", "<init>", "(LXa/K;ILjava/lang/String;)V", "", "d1", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "c1", "()Ljava/lang/Runnable;", "X0", "(ILjava/lang/String;)LXa/K;", "LCa/i;", "context", "block", "Lza/G;", "V0", "(LCa/i;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "", "timeMillis", "LXa/n;", "continuation", "y0", "(JLXa/n;)V", "LXa/e0;", "m0", "(JLjava/lang/Runnable;LCa/i;)LXa/e0;", "c", "LXa/K;", "d", "I", "e", "Ljava/lang/String;", "Lcb/o;", "f", "Lcb/o;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "g", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2487j extends K implements V {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f23284h = AtomicIntegerFieldUpdater.newUpdater(C2487j.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ V f23285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final K dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o<Runnable> queue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: cb.j$a */
    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcb/j$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lcb/j;Ljava/lang/Runnable;)V", "Lza/G;", "run", "()V", "a", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() throws DispatchException {
            int i10 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th) {
                    kotlinx.coroutines.a.a(j.f1408a, th);
                }
                Runnable runnableC1 = C2487j.this.c1();
                if (runnableC1 == null) {
                    return;
                }
                this.currentTask = runnableC1;
                i10++;
                if (i10 >= 16 && C2485h.d(C2487j.this.dispatcher, C2487j.this)) {
                    C2485h.c(C2487j.this.dispatcher, C2487j.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2487j(K k10, int i10, String str) {
        V v10 = k10 instanceof V ? (V) k10 : null;
        this.f23285b = v10 == null ? S.a() : v10;
        this.dispatcher = k10;
        this.parallelism = i10;
        this.name = str;
        this.queue = new o<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable c1() {
        while (true) {
            Runnable runnableE = this.queue.e();
            if (runnableE != null) {
                return runnableE;
            }
            synchronized (this.workerAllocationLock) {
                f23284h.decrementAndGet(this);
                if (this.queue.c() == 0) {
                    return null;
                }
                f23284h.incrementAndGet(this);
            }
        }
    }

    private final boolean d1() {
        synchronized (this.workerAllocationLock) {
            if (f23284h.get(this) >= this.parallelism) {
                return false;
            }
            f23284h.incrementAndGet(this);
            return true;
        }
    }

    @Override // Xa.K
    public void V0(i context, Runnable block) throws DispatchException {
        Runnable runnableC1;
        this.queue.a(block);
        if (f23284h.get(this) >= this.parallelism || !d1() || (runnableC1 = c1()) == null) {
            return;
        }
        C2485h.c(this.dispatcher, this, new a(runnableC1));
    }

    @Override // Xa.K
    public K X0(int parallelism, String name) {
        C2488k.a(parallelism);
        return parallelism >= this.parallelism ? C2488k.b(this, name) : super.X0(parallelism, name);
    }

    @Override // Xa.V
    public InterfaceC2046e0 m0(long timeMillis, Runnable block, i context) {
        return this.f23285b.m0(timeMillis, block, context);
    }

    @Override // Xa.K
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }

    @Override // Xa.V
    public void y0(long timeMillis, InterfaceC2063n<? super G> continuation) {
        this.f23285b.y0(timeMillis, continuation);
    }
}
