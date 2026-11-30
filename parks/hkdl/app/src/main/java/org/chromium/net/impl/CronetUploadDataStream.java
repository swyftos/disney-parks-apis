package org.chromium.net.impl;

import android.annotation.SuppressLint;
import internal.org.jni_zero.CalledByNative;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
                        e2Var.b(cronetUploadDataStream, cronetUploadDataStream.i);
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
                        CronetUploadDataStream.this.b.f(CronetUploadDataStream.this);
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
                org.chromium.base.n.e(CronetUploadDataStream.o, "Exception thrown when closing", e);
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
        go0.c cVarA = go0.c.a("CronetUploadDataStream#postTaskToExecutor " + str + " running callback");
        try {
            runnable.run();
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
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
                org.chromium.base.n.e(o, "Failure closing data provider", e);
            }
        }
        this.c.H(th);
    }

    @Override // org.chromium.net.i0
    @SuppressLint({"DefaultLocale"})
    public void a(boolean z) {
        go0.c cVarA = go0.c.a("CronetUploadDataStream#onReadSucceeded");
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
                        if (cVarA != null) {
                            cVarA.close();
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
                        if (cVarA != null) {
                            cVarA.close();
                        }
                    } else {
                        y0.e().b(this.k, iPosition, z);
                        if (cVarA != null) {
                            cVarA.close();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (cVarA != null) {
                try {
                    cVarA.close();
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
    */
    public void b(Exception exc) {
        go0.c cVarA = go0.c.a("CronetUploadDataStream#onRewindError");
        synchronized (this.j) {
            try {
                q(1);
                v(exc);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVarA != null) {
            cVarA.close();
        }
    }

    @Override // org.chromium.net.i0
    public void c() {
        go0.c cVarA = go0.c.a("CronetUploadDataStream#onRewindSucceeded");
        try {
            synchronized (this.j) {
                q(1);
                this.l = 3;
                this.e = this.d;
                if (this.k == 0) {
                    if (cVarA != null) {
                        cVarA.close();
                    }
                } else {
                    y0.e().c(this.k);
                    if (cVarA != null) {
                        cVarA.close();
                    }
                }
            }
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    void o(long j) {
        go0.c cVarA = go0.c.a("CronetUploadDataStream#attachNativeAdapterToRequest");
        try {
            synchronized (this.j) {
                this.k = y0.e().d(this, j, this.d);
            }
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA == null) {
                throw th;
            }
            try {
                cVarA.close();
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
        go0.c cVarA = go0.c.a("CronetUploadDataStream#initializeWithRequest");
        try {
            synchronized (this.j) {
                this.l = 2;
            }
            try {
                this.c.v();
                long jA = this.b.a();
                this.d = jA;
                this.e = jA;
            } catch (Throwable th) {
                v(th);
            }
            synchronized (this.j) {
                this.l = 3;
            }
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th2) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    void w(final Runnable runnable, final String str) {
        go0.c cVarA = go0.c.a("CronetUploadDataStream#postTaskToExecutor " + str);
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
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
        if (cVarA != null) {
            cVarA.close();
        }
    }
}
