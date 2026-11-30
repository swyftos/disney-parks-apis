package org.chromium.base;

import android.os.StrictMode;
import java.io.Closeable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class t implements Closeable {
    public static t a() {
        if (ll0.a.j) {
            return new t();
        }
        TraceEvent traceEventO = TraceEvent.O("StrictModeContext.allowAllVmPolicies");
        try {
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            a aVar = new a(vmPolicy);
            if (traceEventO != null) {
                traceEventO.close();
            }
            return aVar;
        } catch (Throwable th) {
            if (traceEventO != null) {
                try {
                    traceEventO.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static t b() {
        if (ll0.a.j) {
            return new t();
        }
        TraceEvent traceEventO = TraceEvent.O("StrictModeContext.allowDiskReads");
        try {
            a aVar = new a(StrictMode.allowThreadDiskReads());
            if (traceEventO != null) {
                traceEventO.close();
            }
            return aVar;
        } catch (Throwable th) {
            if (traceEventO != null) {
                try {
                    traceEventO.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static t f() {
        if (ll0.a.j) {
            return new t();
        }
        TraceEvent traceEventO = TraceEvent.O("StrictModeContext.allowDiskWrites");
        try {
            a aVar = new a(StrictMode.allowThreadDiskWrites());
            if (traceEventO != null) {
                traceEventO.close();
            }
            return aVar;
        } catch (Throwable th) {
            if (traceEventO != null) {
                try {
                    traceEventO.close();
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

    private static class a extends t {
        private final StrictMode.ThreadPolicy a;
        private final StrictMode.VmPolicy b;

        @Override // org.chromium.base.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            StrictMode.ThreadPolicy threadPolicy = this.a;
            if (threadPolicy != null) {
                StrictMode.setThreadPolicy(threadPolicy);
            }
            StrictMode.VmPolicy vmPolicy = this.b;
            if (vmPolicy != null) {
                StrictMode.setVmPolicy(vmPolicy);
            }
            TraceEvent.A("StrictModeContext", hashCode());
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
