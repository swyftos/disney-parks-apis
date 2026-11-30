package org.chromium.net.impl;

import android.annotation.SuppressLint;
import internal.org.jni_zero.CalledByNative;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class CronetUploadDataStream extends org.chromium.net.i0 {
    private static final String o = "CronetUploadDataStream";
    private final Executor a;
    private final e2 b;
    private final CronetUrlRequest c;
    private long d;
    private long e;
    private long f;
    private ByteBuffer i;
    private long k;
    private boolean m;
    private Runnable n;
    private final AtomicInteger g = new AtomicInteger();
    private final Runnable h = new a();
    private final Object j = new Object();
    private int l = 3;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (CronetUploadDataStream.this.j) {
                try {
                    if (CronetUploadDataStream.this.k == 0) {
                        return;
                    }
                    CronetUploadDataStream.this.q(3);
                    if (CronetUploadDataStream.this.i == null) {
                        throw new IllegalStateException("Unexpected readData call. Buffer is null");
                    }
                    CronetUploadDataStream.this.l = 0;
                    try {
                        CronetUploadDataStream.this.p();
                        e2 e2Var = CronetUploadDataStream.this.b;
                        CronetUploadDataStream cronetUploadDataStream = CronetUploadDataStream.this;
                        e2Var.c(cronetUploadDataStream, cronetUploadDataStream.i);
                        CronetUploadDataStream.this.g.incrementAndGet();
                    } catch (Exception e) {
                        CronetUploadDataStream.this.v(e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (CronetUploadDataStream.this.j) {
                try {
                    if (CronetUploadDataStream.this.k == 0) {
                        return;
                    }
                    CronetUploadDataStream.this.q(3);
                    CronetUploadDataStream.this.l = 1;
                    try {
                        CronetUploadDataStream.this.p();
                        CronetUploadDataStream.this.b.m(CronetUploadDataStream.this);
                    } catch (Exception e) {
                        CronetUploadDataStream.this.v(e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CronetUploadDataStream.this.p();
                CronetUploadDataStream.this.b.close();
            } catch (Exception e) {
                org.chromium.base.m.e(CronetUploadDataStream.o, "Exception thrown when closing", e);
            }
        }
    }

    interface d {
        void a(long j);

        void b(long j, int i, boolean z);

        void c(long j);

        long d(CronetUploadDataStream cronetUploadDataStream, long j, long j2);
    }

    public CronetUploadDataStream(org.chromium.net.h0 h0Var, Executor executor, CronetUrlRequest cronetUrlRequest) {
        this.a = executor;
        this.b = new e2(h0Var);
        this.c = cronetUrlRequest;
    }

    public static /* synthetic */ void d(String str, Runnable runnable) {
        jo0.c cVarB = jo0.c.b("CronetUploadDataStream#postTaskToExecutor " + str + " running callback");
        try {
            runnable.run();
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.c.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(int i) {
        if (this.l == i) {
            return;
        }
        throw new IllegalStateException("Expected " + i + ", but was " + this.l);
    }

    private void r() {
        synchronized (this.j) {
            try {
                if (this.l == 0) {
                    this.m = true;
                    return;
                }
                if (this.k == 0) {
                    return;
                }
                y0.e().a(this.k);
                this.k = 0L;
                Runnable runnable = this.n;
                if (runnable != null) {
                    runnable.run();
                }
                w(new c(), "destroyAdapter");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void s() {
        synchronized (this.j) {
            try {
                if (this.l == 0) {
                    throw new IllegalStateException("Method should not be called when read has not completed.");
                }
                if (this.m) {
                    r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Throwable th) {
        boolean z;
        synchronized (this.j) {
            int i = this.l;
            if (i == 3) {
                throw new IllegalStateException("There is no read or rewind or length check in progress.", th);
            }
            z = i == 2;
            this.l = 3;
            this.i = null;
            s();
        }
        if (z) {
            try {
                this.b.close();
            } catch (Exception e) {
                org.chromium.base.m.e(o, "Failure closing data provider", e);
            }
        }
        this.c.H(th);
    }

    @Override // org.chromium.net.i0
    @SuppressLint({"DefaultLocale"})
    public void a(boolean z) {
        jo0.c cVarB = jo0.c.b("CronetUploadDataStream#onReadSucceeded");
        try {
            synchronized (this.j) {
                try {
                    q(0);
                    if (this.f != this.i.limit()) {
                        throw new IllegalStateException("ByteBuffer limit changed");
                    }
                    if (z && this.d >= 0) {
                        throw new IllegalArgumentException("Non-chunked upload can't have last chunk");
                    }
                    int iPosition = this.i.position();
                    if (iPosition == 0 && !z) {
                        v(new IllegalStateException("Bytes read can't be zero except for last chunk!"));
                        if (cVarB != null) {
                            cVarB.close();
                            return;
                        }
                        return;
                    }
                    long j = this.e - ((long) iPosition);
                    this.e = j;
                    if (j < 0 && this.d >= 0) {
                        throw new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", Long.valueOf(this.d - this.e), Long.valueOf(this.d)));
                    }
                    this.i.position(0);
                    this.i = null;
                    this.l = 3;
                    s();
                    if (this.k == 0) {
                        if (cVarB != null) {
                            cVarB.close();
                        }
                    } else {
                        y0.e().b(this.k, iPosition, z);
                        if (cVarB != null) {
                            cVarB.close();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x001a */
    @Override // org.chromium.net.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.Exception r4) {
        /*
            r3 = this;
            java.lang.String r0 = "CronetUploadDataStream#onRewindError"
            jo0.c r0 = jo0.c.b(r0)
            java.lang.Object r1 = r3.j     // Catch: java.lang.Throwable -> L1a
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L1a
            r2 = 1
            r3.q(r2)     // Catch: java.lang.Throwable -> L17
            r3.v(r4)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L16
            r0.close()
        L16:
            return
        L17:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r3     // Catch: java.lang.Throwable -> L1a
        L1a:
            r3 = move-exception
            if (r0 == 0) goto L25
            r0.close()     // Catch: java.lang.Throwable -> L21
            goto L25
        L21:
            r4 = move-exception
            r3.addSuppressed(r4)
        L25:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.net.impl.CronetUploadDataStream.b(java.lang.Exception):void");
    }

    @Override // org.chromium.net.i0
    public void c() {
        jo0.c cVarB = jo0.c.b("CronetUploadDataStream#onRewindSucceeded");
        try {
            synchronized (this.j) {
                q(1);
                this.l = 3;
                this.e = this.d;
                if (this.k == 0) {
                    if (cVarB != null) {
                        cVarB.close();
                    }
                } else {
                    y0.e().c(this.k);
                    if (cVarB != null) {
                        cVarB.close();
                    }
                }
            }
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    void o(long j) {
        jo0.c cVarB = jo0.c.b("CronetUploadDataStream#attachNativeAdapterToRequest");
        try {
            synchronized (this.j) {
                this.k = y0.e().d(this, j, this.d);
            }
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th) {
            if (cVarB == null) {
                throw th;
            }
            try {
                cVarB.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @CalledByNative
    void onUploadDataStreamDestroyed() {
        r();
    }

    @CalledByNative
    void readData(ByteBuffer byteBuffer) {
        this.i = byteBuffer;
        this.f = byteBuffer.limit();
        w(this.h, "readData");
    }

    @CalledByNative
    void rewind() {
        w(new b(), "rewind");
    }

    int t() {
        return this.g.get();
    }

    void u() {
        jo0.c cVarB = jo0.c.b("CronetUploadDataStream#initializeWithRequest");
        try {
            synchronized (this.j) {
                this.l = 2;
            }
            try {
                this.c.v();
                long jB = this.b.b();
                this.d = jB;
                this.e = jB;
            } catch (Throwable th) {
                v(th);
            }
            synchronized (this.j) {
                this.l = 3;
            }
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th2) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    void w(final Runnable runnable, final String str) {
        jo0.c cVarB = jo0.c.b("CronetUploadDataStream#postTaskToExecutor " + str);
        try {
            this.a.execute(new Runnable() { // from class: org.chromium.net.impl.x0
                @Override // java.lang.Runnable
                public final void run() {
                    CronetUploadDataStream.d(str, runnable);
                }
            });
        } catch (Throwable th) {
            try {
                this.c.H(th);
            } catch (Throwable th2) {
                if (cVarB != null) {
                    try {
                        cVarB.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
        if (cVarB != null) {
            cVarB.close();
        }
    }
}
