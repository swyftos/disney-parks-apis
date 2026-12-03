package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0659k;
import p032kotlin.Metadata;
import p032kotlin.collections.C1313i;

/* JADX INFO: renamed from: Xa.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0011\u0010*\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0011\u0010,\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\f¨\u0006-"}, d2 = {"LXa/g0;", "LXa/I;", "<init>", "()V", "", "unconfined", "", "a1", "(Z)J", "h1", "()J", "i1", "()Z", "j1", "LXa/X;", "task", "Lza/G;", "b1", "(LXa/X;)V", "d1", "(Z)V", "Y0", "", "parallelism", "", "name", "W0", "(ILjava/lang/String;)LXa/I;", "shutdown", "b", "J", "useCount", "c", "Z", "shared", "Lkotlin/collections/i;", "d", "Lkotlin/collections/i;", "unconfinedQueue", "c1", "nextTime", "f1", "isUnconfinedLoopActive", "g1", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0537g0 extends I {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long useCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean shared;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private C1313i<X<?>> unconfinedQueue;

    public static /* synthetic */ void Z0(AbstractC0537g0 abstractC0537g0, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        abstractC0537g0.Y0(z);
    }

    private final long a1(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    public static /* synthetic */ void e1(AbstractC0537g0 abstractC0537g0, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        abstractC0537g0.d1(z);
    }

    @Override // Xa.I
    public final I W0(int parallelism, String name) {
        C0659k.a(parallelism);
        return C0659k.b(this, name);
    }

    public final void Y0(boolean unconfined) {
        long jA1 = this.useCount - a1(unconfined);
        this.useCount = jA1;
        if (jA1 <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void b1(X<?> task) {
        C1313i<X<?>> c1313i = this.unconfinedQueue;
        if (c1313i == null) {
            c1313i = new C1313i<>();
            this.unconfinedQueue = c1313i;
        }
        c1313i.addLast(task);
    }

    protected long c1() {
        C1313i<X<?>> c1313i = this.unconfinedQueue;
        return (c1313i == null || c1313i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void d1(boolean unconfined) {
        this.useCount += a1(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    public final boolean f1() {
        return this.useCount >= a1(true);
    }

    public final boolean g1() {
        C1313i<X<?>> c1313i = this.unconfinedQueue;
        if (c1313i != null) {
            return c1313i.isEmpty();
        }
        return true;
    }

    public long h1() {
        return !i1() ? Long.MAX_VALUE : 0L;
    }

    public final boolean i1() {
        X<?> x;
        C1313i<X<?>> c1313i = this.unconfinedQueue;
        if (c1313i == null || (x = c1313i.x()) == null) {
            return false;
        }
        x.run();
        return true;
    }

    public boolean j1() {
        return false;
    }

    public void shutdown() {
    }
}
