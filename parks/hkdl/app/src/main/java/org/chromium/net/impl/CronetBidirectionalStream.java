package org.chromium.net.impl;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import internal.org.jni_zero.CalledByNative;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class CronetBidirectionalStream extends org.chromium.net.h {
    private Runnable a;
    private final CronetUrlRequestContext b;
    private final Executor c;
    private final String d;
    private final String e;
    private final Collection<Object> f;
    private s1 g;
    private org.chromium.net.f h;
    private int i;
    private boolean j;
    private final Object k;
    private final ArrayList<ByteBuffer> l;
    private final ArrayDeque<ByteBuffer> m;
    private boolean n;
    private boolean o;
    private CronetMetrics p;
    private boolean q;
    private boolean r;
    private long s;
    private int t;
    private int u;
    private w1 v;
    private Runnable w;

    class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ CronetBidirectionalStream b;

        a(CronetBidirectionalStream cronetBidirectionalStream, boolean z) {
            this.a = z;
            this.b = cronetBidirectionalStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.b.k) {
                try {
                    if (this.b.x()) {
                        return;
                    }
                    this.b.o = this.a;
                    this.b.t = 2;
                    if (CronetBidirectionalStream.r(this.b.e) || !this.b.o) {
                        this.b.u = 8;
                    } else {
                        this.b.u = 10;
                    }
                    try {
                        CronetBidirectionalStream.d(this.b);
                        throw null;
                    } catch (Exception e) {
                        this.b.C(e);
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
            synchronized (CronetBidirectionalStream.this.k) {
                try {
                    if (CronetBidirectionalStream.this.x()) {
                        return;
                    }
                    CronetBidirectionalStream.this.t = 2;
                    try {
                        CronetBidirectionalStream.d(CronetBidirectionalStream.this);
                        w1 unused = CronetBidirectionalStream.this.v;
                        throw null;
                    } catch (Exception e) {
                        CronetBidirectionalStream.this.C(e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class c implements Runnable {
        final /* synthetic */ org.chromium.net.k0.a a;
        final /* synthetic */ CronetBidirectionalStream b;

        c(CronetBidirectionalStream cronetBidirectionalStream, org.chromium.net.k0.a aVar) {
            this.a = aVar;
            this.b = cronetBidirectionalStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.b.k) {
                try {
                    if (this.b.x()) {
                        return;
                    }
                    try {
                        CronetBidirectionalStream.d(this.b);
                        w1 unused = this.b.v;
                        throw null;
                    } catch (Exception e) {
                        this.b.C(e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class d implements Runnable {
        final /* synthetic */ org.chromium.net.f a;
        final /* synthetic */ CronetBidirectionalStream b;

        d(CronetBidirectionalStream cronetBidirectionalStream, org.chromium.net.f fVar) {
            this.a = fVar;
            this.b = cronetBidirectionalStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.t(this.a);
        }
    }

    interface e {
        void a(long j);

        boolean b(long j, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, boolean z);
    }

    private final class f implements Runnable {
        private ByteBuffer a;
        private final boolean b;

        f(ByteBuffer byteBuffer, boolean z) {
            this.a = byteBuffer;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a = null;
                synchronized (CronetBidirectionalStream.this.k) {
                    try {
                        if (CronetBidirectionalStream.this.x()) {
                            return;
                        }
                        if (this.b) {
                            CronetBidirectionalStream.this.u = 10;
                            int unused = CronetBidirectionalStream.this.t;
                        }
                        CronetBidirectionalStream.d(CronetBidirectionalStream.this);
                        w1 unused2 = CronetBidirectionalStream.this.v;
                        throw null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                CronetBidirectionalStream.this.C(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        try {
            try {
                this.a.run();
            } catch (Exception e2) {
                B(v(), e2);
            }
        } finally {
            this.g.a();
        }
    }

    private void B(String str, Exception exc) {
        this.j = true;
        org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception in " + str + " method", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Exception exc) {
        this.i++;
        z zVar = new z("CalledByNative method has thrown an exception", exc);
        org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception in CalledByNative method", exc);
        t(zVar);
    }

    private void D(final Runnable runnable, final String str) {
        go0.c cVarA = go0.c.a("CronetBidirectionalStream#postTaskToExecutor " + str);
        try {
            try {
                this.c.execute(new Runnable() { // from class: org.chromium.net.impl.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CronetBidirectionalStream.b(str, runnable);
                    }
                });
            } finally {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            }
        } catch (RejectedExecutionException e2) {
            org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception posting task to executor", e2);
            synchronized (this.k) {
                this.u = 11;
                this.t = 11;
                q();
            }
        }
        if (cVarA != null) {
        }
    }

    private w1 E(int i, String str, String[] strArr, long j) {
        return new w1(Arrays.asList(this.d), i, "", w(strArr), false, str, null, j);
    }

    private void F() {
        int size = this.m.size();
        ByteBuffer[] byteBufferArr = new ByteBuffer[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i = 0; i < size; i++) {
            ByteBuffer byteBufferPoll = this.m.poll();
            byteBufferArr[i] = byteBufferPoll;
            iArr[i] = byteBufferPoll.position();
            iArr2[i] = byteBufferPoll.limit();
        }
        this.u = 9;
        this.o = true;
        e eVarC = e0.c();
        boolean z = false;
        long j = this.s;
        if (this.n && this.l.isEmpty()) {
            z = true;
        }
        if (eVarC.b(j, byteBufferArr, iArr, iArr2, z)) {
            return;
        }
        this.u = 8;
        throw new IllegalArgumentException("Unable to call native writev.");
    }

    private void G() {
        if (!y()) {
            throw new IllegalStateException(String.format("Expected the bidirectional stream to be in a terminal state! readState = %d, writeState = %d", Integer.valueOf(this.t), Integer.valueOf(this.u)));
        }
    }

    public static /* synthetic */ void b(String str, Runnable runnable) {
        go0.c cVarA = go0.c.a("CronetBidirectionalStream#postTaskToExecutor " + str + " running callback");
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

    static /* bridge */ /* synthetic */ z1 d(CronetBidirectionalStream cronetBidirectionalStream) {
        cronetBidirectionalStream.getClass();
        return null;
    }

    @CalledByNative
    private void onError(int i, int i2, int i3, int i4, String str, long j) {
        w1 w1Var = this.v;
        if (w1Var != null) {
            w1Var.j(j);
        }
        if (i == 10 || i3 != 0) {
            s(new r1("Exception in BidirectionalStream: " + str, i, i2, i3, i4));
            return;
        }
        s(new y("Exception in BidirectionalStream: " + str, i, i2));
    }

    @CalledByNative
    private void onNativeStreamAdapterDestroyed(CronetMetrics cronetMetrics, boolean z, boolean z2) {
        if (this.t == 0) {
            return;
        }
        G();
        if (this.a == null) {
            if (this.t != 11) {
                throw new IllegalStateException("Expected a terminal runnable, but found none.");
            }
            return;
        }
        this.p = cronetMetrics;
        if (cronetMetrics == null) {
            this.p = CronetMetrics.a();
        }
        this.q = z;
        this.r = z2;
        D(new Runnable() { // from class: org.chromium.net.impl.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.A();
            }
        }, String.format("executeTerminalCallback[%s]", v()));
        try {
            this.b.C(new t1(this.d, this.f, this.p, u(), this.v, this.h), this.g, null);
        } finally {
            this.g.a();
        }
    }

    @CalledByNative
    private void onReadCompleted(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        int i4;
        this.v.j(j);
        if (byteBuffer.position() != i2 || byteBuffer.limit() != i3) {
            s(new h0("ByteBuffer modified externally during read", null));
        } else if (i < 0 || (i4 = i2 + i) > i3) {
            s(new h0("Invalid number of bytes read", null));
        } else {
            byteBuffer.position(i4);
            throw null;
        }
    }

    @CalledByNative
    private void onResponseHeadersReceived(int i, String str, String[] strArr, long j) {
        try {
            this.v = E(i, str, strArr, j);
            D(new b(), "onResponseHeadersReceived");
        } catch (Exception unused) {
            s(new h0("Cannot prepare ResponseInfo", null));
        }
    }

    @CalledByNative
    private void onResponseTrailersReceived(String[] strArr) {
        D(new c(this, new w1.a(w(strArr))), "onResponseTrailersReceived");
    }

    @CalledByNative
    private void onStreamReady(boolean z) {
        D(new a(this, z), "onStreamReady");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    @CalledByNative
    private void onWritevCompleted(ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, boolean z) {
        boolean z2;
        synchronized (this.k) {
            try {
                if (x()) {
                    return;
                }
                this.u = 8;
                if (!this.m.isEmpty()) {
                    F();
                }
                for (int i = 0; i < byteBufferArr.length; i++) {
                    ByteBuffer byteBuffer = byteBufferArr[i];
                    if (byteBuffer.position() != iArr[i] || byteBuffer.limit() != iArr2[i]) {
                        s(new h0("ByteBuffer modified externally during write", null));
                        return;
                    }
                    byteBuffer.position(byteBuffer.limit());
                    if (z) {
                        z2 = true;
                        if (i != byteBufferArr.length - 1) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    D(new f(byteBuffer, z2), "onWritevCompleted");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void q() {
        go0.c cVarA = go0.c.a("CronetBidirectionalStream#destroyNativeStreamLocked");
        try {
            org.chromium.base.n.i(CronetUrlRequestContext.w, "destroyNativeStreamLocked " + toString());
            if (this.s == 0) {
                if (cVarA != null) {
                    cVarA.close();
                    return;
                }
                return;
            }
            e0.c().a(this.s);
            if (this.t != 0) {
                this.b.w();
            }
            this.s = 0L;
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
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
    public static boolean r(String str) {
        return (str.equals(HybridContentServer.WebRequestMethodType.GET) || str.equals(HybridContentServer.WebRequestMethodType.HEAD)) ? false : true;
    }

    private void s(org.chromium.net.f fVar) {
        D(new d(this, fVar), "failWithException");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(org.chromium.net.f fVar) {
        this.h = fVar;
        synchronized (this.k) {
            try {
                if (x()) {
                    return;
                }
                this.u = 6;
                this.t = 6;
                this.a = new Runnable() { // from class: org.chromium.net.impl.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.z();
                    }
                };
                q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int u() {
        G();
        int i = this.t;
        if (i == 5) {
            return 2;
        }
        if (i == 6) {
            return 1;
        }
        if (i == 7) {
            return 0;
        }
        if (i == 11) {
            return 1;
        }
        throw new IllegalStateException("Cronet bidirectional stream read state is " + this.t + " which is not a valid finished state!");
    }

    private String v() {
        G();
        int i = this.t;
        if (i == 5) {
            return "CANCELED";
        }
        if (i == 6) {
            return "ERROR";
        }
        if (i == 7) {
            return "SUCCESS";
        }
        if (i == 11) {
            return "ERROR_POSTING_TO_EXECUTOR";
        }
        throw new IllegalStateException(String.format("Unknown callback type to execute: %d", Integer.valueOf(this.t)));
    }

    private static ArrayList<Map.Entry<String, String>> w(String[] strArr) {
        ArrayList<Map.Entry<String, String>> arrayList = new ArrayList<>(strArr.length / 2);
        for (int i = 0; i < strArr.length; i += 2) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(strArr[i], strArr[i + 1]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean x() {
        return this.t != 0 && this.s == 0;
    }

    private boolean y() {
        int i = this.t;
        if (i != this.u) {
            return false;
        }
        return i == 5 || i == 6 || i == 7 || i == 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        throw null;
    }
}
