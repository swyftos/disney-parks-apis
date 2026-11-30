package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0011\u0010*\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0011\u0010,\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\f¨\u0006-"}, d2 = {"Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/l0;", "<init>", "()V", "", "unconfined", "", "Q", "(Z)J", "v0", "()J", "z0", "()Z", "A0", "Lkotlinx/coroutines/d1;", "task", "", "W", "(Lkotlinx/coroutines/d1;)V", "d0", "(Z)V", "K", "", "parallelism", "", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/l0;", "shutdown", "f", "J", "useCount", "g", "Z", "shared", "Lkotlin/collections/ArrayDeque;", "h", "Lkotlin/collections/ArrayDeque;", "unconfinedQueue", "Y", "nextTime", "p0", "isUnconfinedLoopActive", "r0", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
public abstract class m1 extends l0 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long useCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean shared;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private ArrayDeque<d1<?>> unconfinedQueue;

    public static /* synthetic */ void P(m1 m1Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        m1Var.K(z);
    }

    private final long Q(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    public static /* synthetic */ void j0(m1 m1Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        m1Var.d0(z);
    }

    public boolean A0() {
        return false;
    }

    public final void K(boolean unconfined) {
        long jQ = this.useCount - Q(unconfined);
        this.useCount = jQ;
        if (jQ <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void W(@NotNull d1<?> task) {
        ArrayDeque<d1<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque<>();
            this.unconfinedQueue = arrayDeque;
        }
        arrayDeque.addLast(task);
    }

    protected long Y() {
        ArrayDeque<d1<?>> arrayDeque = this.unconfinedQueue;
        return (arrayDeque == null || arrayDeque.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void d0(boolean unconfined) {
        this.useCount += Q(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    public final l0 limitedParallelism(int parallelism, @Nullable String name) {
        bn0.m.a(parallelism);
        return bn0.m.b(this, name);
    }

    public final boolean p0() {
        return this.useCount >= Q(true);
    }

    public final boolean r0() {
        ArrayDeque<d1<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque != null) {
            return arrayDeque.isEmpty();
        }
        return true;
    }

    public void shutdown() {
    }

    public long v0() {
        return !z0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean z0() {
        d1 d1Var;
        ArrayDeque<d1<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null || (d1Var = (d1) arrayDeque.removeFirstOrNull()) == null) {
            return false;
        }
        d1Var.run();
        return true;
    }
}
