package com.snap.camerakit.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x72 extends WeakReference {
    public static final boolean f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
    public static final RuntimeException g;
    public final ReferenceQueue a;
    public final ConcurrentHashMap b;
    public final String c;
    public final SoftReference d;
    public final AtomicBoolean e;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        g = runtimeException;
    }

    public x72(sh2 sh2Var, wn1 wn1Var, ReferenceQueue referenceQueue, ConcurrentHashMap concurrentHashMap) {
        super(sh2Var, referenceQueue);
        this.e = new AtomicBoolean();
        this.d = new SoftReference(f ? new RuntimeException("ManagedChannel allocation site") : g);
        this.c = wn1Var.toString();
        this.a = referenceQueue;
        this.b = concurrentHashMap;
        concurrentHashMap.put(this, this);
        b(referenceQueue);
    }

    public static void b(ReferenceQueue referenceQueue) {
        while (true) {
            x72 x72Var = (x72) referenceQueue.poll();
            if (x72Var == null) {
                return;
            }
            RuntimeException runtimeException = (RuntimeException) x72Var.d.get();
            x72Var.a();
            if (!x72Var.e.get()) {
                Level level = Level.SEVERE;
                Logger logger = sh2.e;
                if (logger.isLoggable(level)) {
                    LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                    logRecord.setLoggerName(logger.getName());
                    logRecord.setParameters(new Object[]{x72Var.c});
                    logRecord.setThrown(runtimeException);
                    logger.log(logRecord);
                }
            }
        }
    }

    public final void a() {
        super.clear();
        this.b.remove(this);
        this.d.clear();
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        a();
        b(this.a);
    }
}
