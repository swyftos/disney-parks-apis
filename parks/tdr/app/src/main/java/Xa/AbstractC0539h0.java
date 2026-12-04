package Xa;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Xa.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@ABCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004¨\u0006D"}, d2 = {"LXa/h0;", "LXa/i0;", "LXa/T;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "s1", "(Ljava/lang/Runnable;)Z", "p1", "()Ljava/lang/Runnable;", "Lza/G;", "r1", "o1", "LXa/h0$c;", "D1", "(LXa/h0$c;)Z", "", "now", "delayedTask", "", "A1", "(JLXa/h0$c;)I", "x1", "shutdown", "timeMillis", "LXa/l;", "continuation", "w0", "(JLXa/l;)V", "block", "LXa/c0;", "B1", "(JLjava/lang/Runnable;)LXa/c0;", "h1", "()J", "LCa/i;", "context", "U0", "(LCa/i;Ljava/lang/Runnable;)V", "q1", "(Ljava/lang/Runnable;)V", "z1", "(JLXa/h0$c;)V", "y1", "value", "b0", "()Z", "C1", "(Z)V", "isCompleted", "w1", "isEmpty", "c1", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "", "_queue", "LXa/h0$d;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "c", "a", "b", "d", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0539h0 extends AbstractC0541i0 implements T {
    private static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(AbstractC0539h0.class, Object.class, "_queue$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(AbstractC0539h0.class, Object.class, "_delayed$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(AbstractC0539h0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: Xa.h0$a */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LXa/h0$a;", "LXa/h0$c;", "", "nanoTime", "LXa/l;", "Lza/G;", "cont", "<init>", "(LXa/h0;JLXa/l;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "LXa/l;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final InterfaceC0546l<p079za.G> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j, InterfaceC0546l<? super p079za.G> interfaceC0546l) {
            super(j);
            this.cont = interfaceC0546l;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.d(AbstractC0539h0.this, p079za.G.a);
        }

        @Override // Xa.AbstractC0539h0.c
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: renamed from: Xa.h0$b */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LXa/h0$b;", "LXa/h0$c;", "", "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", "Lza/G;", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class b extends c {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Runnable block;

        public b(long j, Runnable runnable) {
            super(j);
            this.block = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // Xa.AbstractC0539h0.c
        public String toString() {
            return super.toString() + this.block;
        }
    }

    /* JADX INFO: renamed from: Xa.h0$c */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"LXa/h0$c;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "LXa/c0;", "Lcb/L;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", "k", "(LXa/h0$c;)I", "now", "", "m", "(J)Z", "LXa/h0$d;", "delayed", "LXa/h0;", "eventLoop", "l", "(JLXa/h0$d;LXa/h0;)I", "Lza/G;", "g", "()V", "", "toString", "()Ljava/lang/String;", "a", "J", "_heap", "Ljava/lang/Object;", "b", "I", "getIndex", "()I", "j", "(I)V", "index", "Lcb/K;", "value", "()Lcb/K;", "i", "(Lcb/K;)V", "heap", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC0529c0, p007cb.L {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int index = -1;

        public c(long j) {
            this.nanoTime = j;
        }

        @Override // p007cb.L
        public p007cb.K<?> a() {
            Object obj = this._heap;
            if (obj instanceof p007cb.K) {
                return (p007cb.K) obj;
            }
            return null;
        }

        @Override // Xa.InterfaceC0529c0
        public final void g() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C0545k0.a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = C0545k0.a;
                    p079za.G g = p079za.G.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p007cb.L
        public int getIndex() {
            return this.index;
        }

        @Override // p007cb.L
        public void i(p007cb.K<?> k) {
            if (this._heap == C0545k0.a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = k;
        }

        @Override // p007cb.L
        public void j(int i) {
            this.index = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(c other) {
            long j = this.nanoTime - other.nanoTime;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final int l(long now, d delayed, AbstractC0539h0 eventLoop) {
            synchronized (this) {
                if (this._heap == C0545k0.a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        c cVarB = delayed.b();
                        if (eventLoop.b0()) {
                            return 1;
                        }
                        if (cVarB == null) {
                            delayed.timeNow = now;
                        } else {
                            long j = cVarB.nanoTime;
                            if (j - now < 0) {
                                now = j;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j2 = this.nanoTime;
                        long j3 = delayed.timeNow;
                        if (j2 - j3 < 0) {
                            this.nanoTime = j3;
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

    /* JADX INFO: renamed from: Xa.h0$d */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LXa/h0$d;", "Lcb/K;", "LXa/h0$c;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends p007cb.K<c> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long timeNow;

        public d(long j) {
            this.timeNow = j;
        }
    }

    private final int A1(long now, c delayedTask) {
        if (b0()) {
            return 1;
        }
        d dVar = (d) f.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.b.a(f, this, (Object) null, new d(now));
            Object obj = f.get(this);
            C1346t.c(obj);
            dVar = (d) obj;
        }
        return delayedTask.l(now, dVar, this);
    }

    private final void C1(boolean z) {
        g.set(this, z ? 1 : 0);
    }

    private final boolean D1(c task) {
        d dVar = (d) f.get(this);
        return (dVar != null ? dVar.f() : null) == task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b0() {
        return g.get(this) == 1;
    }

    private final void o1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(e, this, (Object) null, C0545k0.b)) {
                    return;
                }
            } else if (obj instanceof p007cb.p) {
                ((p007cb.p) obj).d();
                return;
            } else {
                if (obj == C0545k0.b) {
                    return;
                }
                p007cb.p pVar = new p007cb.p(8, true);
                C1346t.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(e, this, obj, pVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable p1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof p007cb.p) {
                C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p007cb.p pVar = (p007cb.p) obj;
                Object objM = pVar.m();
                if (objM != p007cb.p.h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(e, this, obj, pVar.l());
            } else {
                if (obj == C0545k0.b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(e, this, obj, (Object) null)) {
                    C1346t.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void r1() {
        c cVarI;
        d dVar = (d) f.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        C0528c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarB = dVar.b();
                    cVarI = null;
                    if (cVarB != null) {
                        c cVar = cVarB;
                        cVarI = cVar.m(jNanoTime) ? s1(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (cVarI != null);
    }

    private final boolean s1(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (b0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(e, this, (Object) null, task)) {
                    return true;
                }
            } else if (obj instanceof p007cb.p) {
                C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p007cb.p pVar = (p007cb.p) obj;
                int iA = pVar.a(task);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(e, this, obj, pVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == C0545k0.b) {
                    return false;
                }
                p007cb.p pVar2 = new p007cb.p(8, true);
                C1346t.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar2.a((Runnable) obj);
                pVar2.a(task);
                if (androidx.concurrent.futures.b.a(e, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    private final void x1() {
        c cVarJ;
        C0528c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f.get(this);
            if (dVar == null || (cVarJ = dVar.j()) == null) {
                return;
            } else {
                l1(jNanoTime, cVarJ);
            }
        }
    }

    protected final InterfaceC0529c0 B1(long timeMillis, Runnable block) {
        long jC = C0545k0.c(timeMillis);
        if (jC >= 4611686018427387903L) {
            return I0.a;
        }
        C0528c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, block);
        z1(jNanoTime, bVar);
        return bVar;
    }

    @Override // Xa.I
    public final void U0(Ca.i context, Runnable block) {
        q1(block);
    }

    @Override // Xa.AbstractC0537g0
    protected long c1() {
        c cVarF;
        if (super.c1() == 0) {
            return 0L;
        }
        Object obj = e.get(this);
        if (obj != null) {
            if (!(obj instanceof p007cb.p)) {
                return obj == C0545k0.b ? Long.MAX_VALUE : 0L;
            }
            if (!((p007cb.p) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) f.get(this);
        if (dVar == null || (cVarF = dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j = cVarF.nanoTime;
        C0528c.a();
        return Pa.f.d(j - System.nanoTime(), 0L);
    }

    @Override // Xa.AbstractC0537g0
    public long h1() {
        if (i1()) {
            return 0L;
        }
        r1();
        Runnable runnableP1 = p1();
        if (runnableP1 == null) {
            return c1();
        }
        runnableP1.run();
        return 0L;
    }

    public InterfaceC0529c0 j0(long j, Runnable runnable, Ca.i iVar) {
        return T.a.a(this, j, runnable, iVar);
    }

    public void q1(Runnable task) {
        r1();
        if (s1(task)) {
            m1();
        } else {
            O.h.q1(task);
        }
    }

    @Override // Xa.AbstractC0537g0
    public void shutdown() {
        S0.a.c();
        C1(true);
        o1();
        while (h1() <= 0) {
        }
        x1();
    }

    @Override // Xa.T
    public void w0(long timeMillis, InterfaceC0546l<? super p079za.G> continuation) {
        long jC = C0545k0.c(timeMillis);
        if (jC < 4611686018427387903L) {
            C0528c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, continuation);
            z1(jNanoTime, aVar);
            C0554p.a(continuation, aVar);
        }
    }

    protected boolean w1() {
        if (!g1()) {
            return false;
        }
        d dVar = (d) f.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = e.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof p007cb.p) {
            return ((p007cb.p) obj).j();
        }
        return obj == C0545k0.b;
    }

    protected final void y1() {
        e.set(this, null);
        f.set(this, null);
    }

    public final void z1(long now, c delayedTask) {
        int iA1 = A1(now, delayedTask);
        if (iA1 == 0) {
            if (D1(delayedTask)) {
                m1();
            }
        } else if (iA1 == 1) {
            l1(now, delayedTask);
        } else if (iA1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }
}
