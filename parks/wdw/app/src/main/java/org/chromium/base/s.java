package org.chromium.base;

import android.os.StrictMode;
import java.io.Closeable;

/* JADX INFO: loaded from: classes10.dex */
public class s implements Closeable {
    public static s b() {
        if (sm0.a.j) {
            return new s();
        }
        TraceEvent traceEventB0 = TraceEvent.b0("StrictModeContext.allowAllVmPolicies");
        try {
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            a aVar = new a(vmPolicy);
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
            return aVar;
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static s n() {
        if (sm0.a.j) {
            return new s();
        }
        TraceEvent traceEventB0 = TraceEvent.b0("StrictModeContext.allowDiskReads");
        try {
            a aVar = new a(StrictMode.allowThreadDiskReads());
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
            return aVar;
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static s q() {
        if (sm0.a.j) {
            return new s();
        }
        TraceEvent traceEventB0 = TraceEvent.b0("StrictModeContext.allowDiskWrites");
        try {
            a aVar = new a(StrictMode.allowThreadDiskWrites());
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
            return aVar;
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    private static class a extends s {
        private final StrictMode.ThreadPolicy a;
        private final StrictMode.VmPolicy b;

        @Override // org.chromium.base.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            StrictMode.ThreadPolicy threadPolicy = this.a;
            if (threadPolicy != null) {
                StrictMode.setThreadPolicy(threadPolicy);
            }
            StrictMode.VmPolicy vmPolicy = this.b;
            if (vmPolicy != null) {
                StrictMode.setVmPolicy(vmPolicy);
            }
            TraceEvent.Q("StrictModeContext", hashCode());
        }

        private a(StrictMode.ThreadPolicy threadPolicy, StrictMode.VmPolicy vmPolicy) {
            this.a = threadPolicy;
            this.b = vmPolicy;
        }

        private a(StrictMode.ThreadPolicy threadPolicy) {
            this(threadPolicy, (StrictMode.VmPolicy) null);
        }

        private a(StrictMode.VmPolicy vmPolicy) {
            this((StrictMode.ThreadPolicy) null, vmPolicy);
        }
    }
}
