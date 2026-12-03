package p007cb;

import Ca.i;
import Ca.j;
import Xa.I;
import Xa.InterfaceC0529c0;
import Xa.InterfaceC0546l;
import Xa.P;
import Xa.T;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.DispatchException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: renamed from: cb.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J,\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\n\u0010\u0015\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00102\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004¨\u00066"}, d2 = {"Lcb/j;", "LXa/I;", "LXa/T;", "dispatcher", "", "parallelism", "", "name", "<init>", "(LXa/I;ILjava/lang/String;)V", "", "c1", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "b1", "()Ljava/lang/Runnable;", "W0", "(ILjava/lang/String;)LXa/I;", "LCa/i;", "context", "block", "Lza/G;", "U0", "(LCa/i;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "", "timeMillis", "LXa/l;", "continuation", "w0", "(JLXa/l;)V", "LXa/c0;", "j0", "(JLjava/lang/Runnable;LCa/i;)LXa/c0;", "c", "LXa/I;", "d", "I", "e", "Ljava/lang/String;", "Lcb/o;", "f", "Lcb/o;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "g", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0658j extends I implements T {
    private static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(C0658j.class, "runningWorkers$volatile");
    private final /* synthetic */ T b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final I dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final o<Runnable> queue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: cb.j$a */
    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcb/j$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lcb/j;Ljava/lang/Runnable;)V", "Lza/G;", "run", "()V", "a", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() throws DispatchException {
            int i = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th) {
                    kotlinx.coroutines.a.a(j.a, th);
                }
                Runnable runnableB1 = C0658j.this.b1();
                if (runnableB1 == null) {
                    return;
                }
                this.currentTask = runnableB1;
                i++;
                if (i >= 16 && C0656h.d(C0658j.this.dispatcher, C0658j.this)) {
                    C0656h.c(C0658j.this.dispatcher, C0658j.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0658j(I i, int i2, String str) {
        T t = i instanceof T ? (T) i : null;
        this.b = t == null ? P.a() : t;
        this.dispatcher = i;
        this.parallelism = i2;
        this.name = str;
        this.queue = new o<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable b1() {
        while (true) {
            Runnable runnableE = this.queue.e();
            if (runnableE != null) {
                return runnableE;
            }
            synchronized (this.workerAllocationLock) {
                h.decrementAndGet(this);
                if (this.queue.c() == 0) {
                    return null;
                }
                h.incrementAndGet(this);
            }
        }
    }

    private final boolean c1() {
        synchronized (this.workerAllocationLock) {
            if (h.get(this) >= this.parallelism) {
                return false;
            }
            h.incrementAndGet(this);
            return true;
        }
    }

    @Override // Xa.I
    public void U0(i context, Runnable block) throws DispatchException {
        Runnable runnableB1;
        this.queue.a(block);
        if (h.get(this) >= this.parallelism || !c1() || (runnableB1 = b1()) == null) {
            return;
        }
        C0656h.c(this.dispatcher, this, new a(runnableB1));
    }

    @Override // Xa.I
    public I W0(int parallelism, String name) {
        C0659k.a(parallelism);
        return parallelism >= this.parallelism ? C0659k.b(this, name) : super.W0(parallelism, name);
    }

    @Override // Xa.T
    public InterfaceC0529c0 j0(long timeMillis, Runnable block, i context) {
        return this.b.j0(timeMillis, block, context);
    }

    @Override // Xa.I
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }

    @Override // Xa.T
    public void w0(long timeMillis, InterfaceC0546l<? super G> continuation) {
        this.b.w0(timeMillis, continuation);
    }
}
