package Xa;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Xa.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@ABCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004¨\u0006D"}, d2 = {"LXa/j0;", "LXa/k0;", "LXa/V;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "t1", "(Ljava/lang/Runnable;)Z", "q1", "()Ljava/lang/Runnable;", "Lza/G;", "s1", "p1", "LXa/j0$c;", "E1", "(LXa/j0$c;)Z", "", "now", "delayedTask", "", "B1", "(JLXa/j0$c;)I", "y1", "shutdown", "timeMillis", "LXa/n;", "continuation", "y0", "(JLXa/n;)V", "block", "LXa/e0;", "C1", "(JLjava/lang/Runnable;)LXa/e0;", "i1", "()J", "LCa/i;", "context", "V0", "(LCa/i;Ljava/lang/Runnable;)V", "r1", "(Ljava/lang/Runnable;)V", "A1", "(JLXa/j0$c;)V", "z1", "value", "h", "()Z", "D1", "(Z)V", "isCompleted", "x1", "isEmpty", "d1", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "", "_queue", "LXa/j0$d;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "c", "a", "b", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC2056j0 extends AbstractC2058k0 implements V {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13420e = AtomicReferenceFieldUpdater.newUpdater(AbstractC2056j0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13421f = AtomicReferenceFieldUpdater.newUpdater(AbstractC2056j0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13422g = AtomicIntegerFieldUpdater.newUpdater(AbstractC2056j0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: Xa.j0$a */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LXa/j0$a;", "LXa/j0$c;", "", "nanoTime", "LXa/n;", "Lza/G;", "cont", "<init>", "(LXa/j0;JLXa/n;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "LXa/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2063n<p337za.G> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, InterfaceC2063n<? super p337za.G> interfaceC2063n) {
            super(j10);
            this.cont = interfaceC2063n;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.i(AbstractC2056j0.this, p337za.G.f62060a);
        }

        @Override // Xa.AbstractC2056j0.c
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: renamed from: Xa.j0$b */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LXa/j0$b;", "LXa/j0$c;", "", "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", "Lza/G;", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Runnable block;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.block = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // Xa.AbstractC2056j0.c
        public String toString() {
            return super.toString() + this.block;
        }
    }

    /* JADX INFO: renamed from: Xa.j0$c */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"LXa/j0$c;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "LXa/e0;", "Lcb/L;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", "k", "(LXa/j0$c;)I", "now", "", "m", "(J)Z", "LXa/j0$d;", "delayed", "LXa/j0;", "eventLoop", "l", "(JLXa/j0$d;LXa/j0;)I", "Lza/G;", "g", "()V", "", "toString", "()Ljava/lang/String;", "a", "J", "_heap", "Ljava/lang/Object;", "b", "I", "getIndex", "()I", "j", "(I)V", "index", "Lcb/K;", "value", "()Lcb/K;", "i", "(Lcb/K;)V", "heap", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC2046e0, p039cb.L {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int index = -1;

        public c(long j10) {
            this.nanoTime = j10;
        }

        @Override // p039cb.L
        public p039cb.K<?> a() {
            Object obj = this._heap;
            if (obj instanceof p039cb.K) {
                return (p039cb.K) obj;
            }
            return null;
        }

        @Override // Xa.InterfaceC2046e0
        public final void g() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C2062m0.f13431a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = C2062m0.f13431a;
                    p337za.G g10 = p337za.G.f62060a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p039cb.L
        public int getIndex() {
            return this.index;
        }

        @Override // p039cb.L
        public void i(p039cb.K<?> k10) {
            if (this._heap == C2062m0.f13431a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = k10;
        }

        @Override // p039cb.L
        public void j(int i10) {
            this.index = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(c other) {
            long j10 = this.nanoTime - other.nanoTime;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        public final int l(long now, d delayed, AbstractC2056j0 eventLoop) {
            synchronized (this) {
                if (this._heap == C2062m0.f13431a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        c cVarB = delayed.b();
                        if (eventLoop.h()) {
                            return 1;
                        }
                        if (cVarB == null) {
                            delayed.timeNow = now;
                        } else {
                            long j10 = cVarB.nanoTime;
                            if (j10 - now < 0) {
                                now = j10;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j11 = this.nanoTime;
                        long j12 = delayed.timeNow;
                        if (j11 - j12 < 0) {
                            this.nanoTime = j12;
                        }
                        delayed.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean m(long now) {
            return now - this.nanoTime >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: renamed from: Xa.j0$d */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LXa/j0$d;", "Lcb/K;", "LXa/j0$c;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends p039cb.K<c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public long timeNow;

        public d(long j10) {
            this.timeNow = j10;
        }
    }

    private final int B1(long now, c delayedTask) {
        if (h()) {
            return 1;
        }
        d dVar = (d) f13421f.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.b.a(f13421f, this, null, new d(now));
            Object obj = f13421f.get(this);
            C4448t.c(obj);
            dVar = (d) obj;
        }
        return delayedTask.l(now, dVar, this);
    }

    private final void D1(boolean z10) {
        f13422g.set(this, z10 ? 1 : 0);
    }

    private final boolean E1(c task) {
        d dVar = (d) f13421f.get(this);
        return (dVar != null ? dVar.f() : null) == task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        return f13422g.get(this) == 1;
    }

    private final void p1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13420e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f13420e, this, null, C2062m0.f13432b)) {
                    return;
                }
            } else if (obj instanceof p039cb.p) {
                ((p039cb.p) obj).d();
                return;
            } else {
                if (obj == C2062m0.f13432b) {
                    return;
                }
                p039cb.p pVar = new p039cb.p(8, true);
                C4448t.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f13420e, this, obj, pVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable q1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13420e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof p039cb.p) {
                C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p039cb.p pVar = (p039cb.p) obj;
                Object objM = pVar.m();
                if (objM != p039cb.p.f23301h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f13420e, this, obj, pVar.l());
            } else {
                if (obj == C2062m0.f13432b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f13420e, this, obj, null)) {
                    C4448t.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void s1() {
        c cVarI;
        d dVar = (d) f13421f.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        C2041c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarB = dVar.b();
                    cVarI = null;
                    if (cVarB != null) {
                        c cVar = cVarB;
                        cVarI = cVar.m(jNanoTime) ? t1(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (cVarI != null);
    }

    private final boolean t1(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13420e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (h()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f13420e, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof p039cb.p) {
                C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p039cb.p pVar = (p039cb.p) obj;
                int iA = pVar.a(task);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f13420e, this, obj, pVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == C2062m0.f13432b) {
                    return false;
                }
                p039cb.p pVar2 = new p039cb.p(8, true);
                C4448t.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar2.a((Runnable) obj);
                pVar2.a(task);
                if (androidx.concurrent.futures.b.a(f13420e, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    private final void y1() {
        c cVarJ;
        C2041c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f13421f.get(this);
            if (dVar == null || (cVarJ = dVar.j()) == null) {
                return;
            } else {
                m1(jNanoTime, cVarJ);
            }
        }
    }

    public final void A1(long now, c delayedTask) {
        int iB1 = B1(now, delayedTask);
        if (iB1 == 0) {
            if (E1(delayedTask)) {
                n1();
            }
        } else if (iB1 == 1) {
            m1(now, delayedTask);
        } else if (iB1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    protected final InterfaceC2046e0 C1(long timeMillis, Runnable block) {
        long jC = C2062m0.c(timeMillis);
        if (jC >= 4611686018427387903L) {
            return K0.f13370a;
        }
        C2041c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, block);
        A1(jNanoTime, bVar);
        return bVar;
    }

    @Override // Xa.K
    public final void V0(Ca.i context, Runnable block) {
        r1(block);
    }

    @Override // Xa.AbstractC2054i0
    protected long d1() {
        c cVarF;
        if (super.d1() == 0) {
            return 0L;
        }
        Object obj = f13420e.get(this);
        if (obj != null) {
            if (!(obj instanceof p039cb.p)) {
                return obj == C2062m0.f13432b ? Long.MAX_VALUE : 0L;
            }
            if (!((p039cb.p) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) f13421f.get(this);
        if (dVar == null || (cVarF = dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVarF.nanoTime;
        C2041c.a();
        return Pa.f.d(j10 - System.nanoTime(), 0L);
    }

    @Override // Xa.AbstractC2054i0
    public long i1() {
        if (j1()) {
            return 0L;
        }
        s1();
        Runnable runnableQ1 = q1();
        if (runnableQ1 == null) {
            return d1();
        }
        runnableQ1.run();
        return 0L;
    }

    public InterfaceC2046e0 m0(long j10, Runnable runnable, Ca.i iVar) {
        return V.a.a(this, j10, runnable, iVar);
    }

    public void r1(Runnable task) {
        s1();
        if (t1(task)) {
            n1();
        } else {
            Q.f13382h.r1(task);
        }
    }

    @Override // Xa.AbstractC2054i0
    public void shutdown() {
        U0.f13386a.c();
        D1(true);
        p1();
        while (i1() <= 0) {
        }
        y1();
    }

    protected boolean x1() {
        if (!h1()) {
            return false;
        }
        d dVar = (d) f13421f.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = f13420e.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof p039cb.p) {
            return ((p039cb.p) obj).j();
        }
        return obj == C2062m0.f13432b;
    }

    @Override // Xa.V
    public void y0(long timeMillis, InterfaceC2063n<? super p337za.G> continuation) {
        long jC = C2062m0.c(timeMillis);
        if (jC < 4611686018427387903L) {
            C2041c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, continuation);
            A1(jNanoTime, aVar);
            r.a(continuation, aVar);
        }
    }

    protected final void z1() {
        f13420e.set(this, null);
        f13421f.set(this, null);
    }
}
