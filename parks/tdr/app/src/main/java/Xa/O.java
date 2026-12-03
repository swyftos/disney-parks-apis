package Xa;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u0005R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\rR\u0014\u00100\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\rR\u0014\u00102\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\n¨\u00063"}, d2 = {"LXa/O;", "LXa/h0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "Lza/G;", "J1", "Ljava/lang/Thread;", "F1", "()Ljava/lang/Thread;", "", "I1", "()Z", "E1", "task", "q1", "(Ljava/lang/Runnable;)V", "", "now", "LXa/h0$c;", "delayedTask", "l1", "(JLXa/h0$c;)V", "shutdown", "timeMillis", "block", "LCa/i;", "context", "LXa/c0;", "j0", "(JLjava/lang/Runnable;LCa/i;)LXa/c0;", "run", "", "toString", "()Ljava/lang/String;", "i", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "G1", "isShutDown", "H1", "isShutdownRequested", "k1", "thread", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class O extends AbstractC0539h0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final O h;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final long KEEP_ALIVE_NANOS;

    static {
        Long l;
        O o = new O();
        h = o;
        AbstractC0537g0.e1(o, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l.longValue());
    }

    private O() {
    }

    private final synchronized void E1() {
        if (H1()) {
            debugStatus = 3;
            y1();
            C1346t.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread F1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(h.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean G1() {
        return debugStatus == 4;
    }

    private final boolean H1() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean I1() {
        if (H1()) {
            return false;
        }
        debugStatus = 1;
        C1346t.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void J1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // Xa.AbstractC0539h0, Xa.T
    public InterfaceC0529c0 j0(long timeMillis, Runnable block, Ca.i context) {
        return B1(timeMillis, block);
    }

    @Override // Xa.AbstractC0541i0
    /* JADX INFO: renamed from: k1 */
    protected Thread getThread() {
        Thread thread = _thread;
        return thread == null ? F1() : thread;
    }

    @Override // Xa.AbstractC0541i0
    protected void l1(long now, AbstractC0539h0.c delayedTask) {
        J1();
    }

    @Override // Xa.AbstractC0539h0
    public void q1(Runnable task) {
        if (G1()) {
            J1();
        }
        super.q1(task);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zW1;
        S0.a.d(this);
        C0528c.a();
        try {
            if (!I1()) {
                if (zW1) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jH1 = h1();
                if (jH1 == Long.MAX_VALUE) {
                    C0528c.a();
                    long jNanoTime = System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        if (zW1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jH1 = Pa.f.f(jH1, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jH1 > 0) {
                    if (H1()) {
                        if (zW1) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        C0528c.a();
                        LockSupport.parkNanos(this, jH1);
                    }
                }
            }
        } finally {
            _thread = null;
            E1();
            C0528c.a();
            if (!w1()) {
                getThread();
            }
        }
    }

    @Override // Xa.AbstractC0539h0, Xa.AbstractC0537g0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // Xa.I
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "DefaultExecutor";
    }
}
