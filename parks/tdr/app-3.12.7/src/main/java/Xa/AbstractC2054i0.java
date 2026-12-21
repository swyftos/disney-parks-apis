package Xa;

import p039cb.C2488k;
import p144kotlin.Metadata;
import p144kotlin.collections.C4415i;

/* JADX INFO: renamed from: Xa.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0011\u0010*\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0011\u0010,\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\f¨\u0006-"}, d2 = {"LXa/i0;", "LXa/K;", "<init>", "()V", "", "unconfined", "", "b1", "(Z)J", "i1", "()J", "j1", "()Z", "k1", "LXa/Z;", "task", "Lza/G;", "c1", "(LXa/Z;)V", "e1", "(Z)V", "Z0", "", "parallelism", "", "name", "X0", "(ILjava/lang/String;)LXa/K;", "shutdown", "b", "J", "useCount", "c", "Z", "shared", "Lkotlin/collections/i;", "d", "Lkotlin/collections/i;", "unconfinedQueue", "d1", "nextTime", "g1", "isUnconfinedLoopActive", "h1", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC2054i0 extends K {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long useCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean shared;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C4415i<Z<?>> unconfinedQueue;

    public static /* synthetic */ void a1(AbstractC2054i0 abstractC2054i0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC2054i0.Z0(z10);
    }

    private final long b1(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    public static /* synthetic */ void f1(AbstractC2054i0 abstractC2054i0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC2054i0.e1(z10);
    }

    @Override // Xa.K
    public final K X0(int parallelism, String name) {
        C2488k.a(parallelism);
        return C2488k.b(this, name);
    }

    public final void Z0(boolean unconfined) {
        long jB1 = this.useCount - b1(unconfined);
        this.useCount = jB1;
        if (jB1 <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void c1(Z<?> task) {
        C4415i<Z<?>> c4415i = this.unconfinedQueue;
        if (c4415i == null) {
            c4415i = new C4415i<>();
            this.unconfinedQueue = c4415i;
        }
        c4415i.addLast(task);
    }

    protected long d1() {
        C4415i<Z<?>> c4415i = this.unconfinedQueue;
        return (c4415i == null || c4415i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void e1(boolean unconfined) {
        this.useCount += b1(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    public final boolean g1() {
        return this.useCount >= b1(true);
    }

    public final boolean h1() {
        C4415i<Z<?>> c4415i = this.unconfinedQueue;
        if (c4415i != null) {
            return c4415i.isEmpty();
        }
        return true;
    }

    public long i1() {
        return !j1() ? Long.MAX_VALUE : 0L;
    }

    public final boolean j1() {
        Z<?> zX;
        C4415i<Z<?>> c4415i = this.unconfinedQueue;
        if (c4415i == null || (zX = c4415i.x()) == null) {
            return false;
        }
        zX.run();
        return true;
    }

    public boolean k1() {
        return false;
    }

    public void shutdown() {
    }
}
