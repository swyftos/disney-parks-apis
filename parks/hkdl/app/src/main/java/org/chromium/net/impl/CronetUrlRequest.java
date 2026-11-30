package org.chromium.net.impl;

import android.os.Process;
import internal.org.jni_zero.CalledByNative;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.apache.tika.metadata.HttpHeaders;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CronetUrlRequest extends org.chromium.net.k {
    private final long A;
    private final t0 B;
    private final CronetUploadDataStream C;
    private w1 D;
    private int E;
    private org.chromium.net.f F;
    private CronetMetrics G;
    private boolean H;
    private boolean I;
    private int J;
    private int K;
    private boolean L;
    private i M;
    private Runnable N;
    private final boolean a;
    private long b;
    private boolean c;
    private boolean d;
    private boolean e;
    private final Object f = new Object();
    private final CronetUrlRequestContext g;
    private final Executor h;
    private final List<String> i;
    private final f2 j;
    private final String k;
    private final int l;
    private final int m;
    private final String n;
    private final List<Map.Entry<String, String>> o;
    private final Collection<Object> p;
    private final boolean q;
    private final boolean r;
    private final boolean s;
    private final int t;
    private final boolean u;
    private final int v;
    private final d2 w;
    private final byte[] x;
    private final ByteBuffer y;
    private final String z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.C.u();
            synchronized (CronetUrlRequest.this.f) {
                try {
                    if (CronetUrlRequest.this.B()) {
                        return;
                    }
                    CronetUrlRequest.this.C.o(CronetUrlRequest.this.b);
                    CronetUrlRequest.this.K();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ w1 a;
        final /* synthetic */ String b;
        final /* synthetic */ CronetUrlRequest c;

        b(CronetUrlRequest cronetUrlRequest, w1 w1Var, String str) {
            this.a = w1Var;
            this.b = str;
            this.c = cronetUrlRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.v();
            synchronized (this.c.f) {
                try {
                    if (this.c.B()) {
                        return;
                    }
                    this.c.d = true;
                    try {
                        this.c.j.d(this.c, this.a, this.b);
                    } catch (Exception e) {
                        this.c.G(e);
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
            CronetUrlRequest.this.v();
            synchronized (CronetUrlRequest.this.f) {
                try {
                    if (CronetUrlRequest.this.B()) {
                        return;
                    }
                    CronetUrlRequest.this.e = true;
                    try {
                        f2 f2Var = CronetUrlRequest.this.j;
                        CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                        f2Var.e(cronetUrlRequest, cronetUrlRequest.D);
                    } catch (Exception e) {
                        CronetUrlRequest.this.G(e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (CronetUrlRequest.this.f) {
                try {
                    if (CronetUrlRequest.this.B()) {
                        return;
                    }
                    CronetUrlRequest.this.z(0);
                    try {
                        f2 f2Var = CronetUrlRequest.this.j;
                        CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                        f2Var.f(cronetUrlRequest, cronetUrlRequest.D);
                    } catch (Exception e) {
                        CronetUrlRequest.this.F("onSucceeded", e);
                    }
                    CronetUrlRequest.this.E();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f2 f2Var = CronetUrlRequest.this.j;
                CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                f2Var.a(cronetUrlRequest, cronetUrlRequest.D);
            } catch (Exception e) {
                CronetUrlRequest.this.F("onCanceled", e);
            }
            CronetUrlRequest.this.E();
        }
    }

    class f implements Runnable {
        final /* synthetic */ VersionSafeCallbacks$UrlRequestStatusListener a;
        final /* synthetic */ int b;
        final /* synthetic */ CronetUrlRequest c;

        f(CronetUrlRequest cronetUrlRequest, VersionSafeCallbacks$UrlRequestStatusListener versionSafeCallbacks$UrlRequestStatusListener, int i) {
            this.a = versionSafeCallbacks$UrlRequestStatusListener;
            this.b = i;
            this.c = cronetUrlRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(v1.a(this.b));
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            go0.c cVarA = go0.c.a("CronetUrlRequest#onNativeAdapterDestroyed running callback");
            try {
                try {
                    f2 f2Var = CronetUrlRequest.this.j;
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    f2Var.b(cronetUrlRequest, cronetUrlRequest.D, CronetUrlRequest.this.F);
                } catch (Exception e) {
                    CronetUrlRequest.this.F("onFailed", e);
                }
                CronetUrlRequest.this.E();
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
    }

    interface h {
        void a(long j);

        boolean b(long j, ByteBuffer byteBuffer, int i, int i2);

        boolean c(long j, String str);

        long d(CronetUrlRequest cronetUrlRequest, long j, String str, int i, boolean z, boolean z2, boolean z3, int i2, boolean z4, int i3, int i4, byte[] bArr, ByteBuffer byteBuffer, int i5, int i6, String str2, long j2);

        boolean e(long j, String str, String str2);

        void f(long j);

        void g(long j, boolean z);
    }

    private final class i implements Runnable {
        ByteBuffer a;

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.v();
            ByteBuffer byteBuffer = this.a;
            this.a = null;
            try {
                synchronized (CronetUrlRequest.this.f) {
                    try {
                        if (CronetUrlRequest.this.B()) {
                            return;
                        }
                        CronetUrlRequest.this.e = true;
                        f2 f2Var = CronetUrlRequest.this.j;
                        CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                        f2Var.c(cronetUrlRequest, cronetUrlRequest.D, byteBuffer);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                CronetUrlRequest.this.G(e);
            }
        }

        private i() {
        }
    }

    CronetUrlRequest(CronetUrlRequestContext cronetUrlRequestContext, String str, int i2, org.chromium.net.j0.b bVar, Executor executor, Collection<Object> collection, boolean z, boolean z2, boolean z3, boolean z4, int i3, boolean z5, int i4, org.chromium.net.f0.a aVar, int i5, long j, String str2, ArrayList<Map.Entry<String, String>> arrayList, org.chromium.net.h0 h0Var, Executor executor2, byte[] bArr, ByteBuffer byteBuffer, String str3) {
        ArrayList arrayList2 = new ArrayList();
        this.i = arrayList2;
        Objects.requireNonNull(str, "URL is required");
        Objects.requireNonNull(bVar, "Listener is required");
        Objects.requireNonNull(executor, "Executor is required");
        Objects.requireNonNull(str3, "Dictionary ID is expect to be an empty string if not specified");
        this.a = z3;
        this.g = cronetUrlRequestContext;
        this.B = cronetUrlRequestContext.q();
        this.k = str;
        arrayList2.add(str);
        this.l = y(i2);
        this.j = new f2(bVar);
        this.h = executor;
        this.p = collection;
        this.q = z;
        this.r = z2;
        this.s = z4;
        this.t = i3;
        this.u = z5;
        this.v = i4;
        this.w = aVar != null ? new d2(aVar) : null;
        this.x = bArr;
        this.y = byteBuffer;
        this.z = str3;
        this.m = x(i5);
        this.A = j;
        this.n = str2;
        this.o = Collections.unmodifiableList(new ArrayList(arrayList));
        this.C = h0Var != null ? new CronetUploadDataStream(h0Var, executor2, this) : null;
    }

    private void A(org.chromium.net.f fVar) {
        synchronized (this.f) {
            try {
                if (B()) {
                    return;
                }
                this.F = fVar;
                z(1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B() {
        return this.c && this.b == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        this.g.x();
    }

    private int D(int i2) {
        switch (i2) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            default:
                org.chromium.base.n.b(CronetUrlRequestContext.w, "Unknown error code: " + i2);
                return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        s1 s1Var = new s1(new Runnable() { // from class: org.chromium.net.impl.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C();
            }
        });
        try {
            if (this.G == null) {
                throw new IllegalStateException("The metrics should have been initialized.");
            }
            try {
                this.B.e(this.g.r(), u());
            } catch (RuntimeException e2) {
                org.chromium.base.n.e(CronetUrlRequestContext.w, "Error while trying to log CronetTrafficInfo: ", e2);
            }
            this.g.C(new t1(this.k, this.p, this.G, this.E, this.D, this.F), s1Var, this.w);
            s1Var.a();
        } catch (Throwable th) {
            s1Var.a();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(String str, Exception exc) {
        this.L = true;
        org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception in " + str + " method", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Exception exc) {
        this.K++;
        z zVar = new z("Exception received from UrlRequest.Callback", exc);
        org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception in CalledByNative method", exc);
        A(zVar);
    }

    private void I(final Runnable runnable, final String str) {
        go0.c cVarA = go0.c.a("CronetUrlRequest#postTaskToExecutor " + str);
        try {
            try {
                this.h.execute(new Runnable() { // from class: org.chromium.net.impl.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CronetUrlRequest.e(str, runnable);
                    }
                });
            } catch (RejectedExecutionException e2) {
                org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception posting task to executor", e2);
                A(new h0("Exception posting task to executor", e2));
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

    private w1 J(int i2, String str, String[] strArr, boolean z, String str2, String str3, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < strArr.length; i3 += 2) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(strArr[i3], strArr[i3 + 1]));
        }
        return new w1(new ArrayList(this.i), i2, str, arrayList, z, str2, str3, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        h1.h().a(this.b);
    }

    public static /* synthetic */ void e(String str, Runnable runnable) {
        go0.c cVarA = go0.c.a("CronetUrlRequest#postTaskToExecutor " + str + " running callback");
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

    @CalledByNative
    private void onCanceled() {
        if (this.G == null) {
            this.G = CronetMetrics.a();
        }
        I(new e(), "onCanceled");
    }

    @CalledByNative
    private void onError(int i2, int i3, int i4, int i5, String str, long j) {
        w1 w1Var = this.D;
        if (w1Var != null) {
            w1Var.j(j);
        }
        if (i2 == 10 || i4 != 0) {
            A(new r1("Exception in CronetUrlRequest: " + str, i2, i3, i4, i5));
            return;
        }
        A(new n1("Exception in CronetUrlRequest: " + str, D(i2), i3));
    }

    @CalledByNative
    private void onMetricsCollected(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z, long j14, long j15, boolean z2, boolean z3) {
        if (this.G != null) {
            throw new IllegalStateException("Metrics collection should only happen once.");
        }
        this.G = new CronetMetrics(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, z, j14, j15);
        this.H = z2;
        this.I = z3;
    }

    @CalledByNative
    private void onNativeAdapterDestroyed() {
        go0.c cVarA = go0.c.a("CronetUrlRequest#onNativeAdapterDestroyed");
        try {
            synchronized (this.f) {
                try {
                    Runnable runnable = this.N;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (this.F == null) {
                        if (cVarA != null) {
                            cVarA.close();
                            return;
                        }
                        return;
                    }
                    if (this.G == null) {
                        this.G = CronetMetrics.a();
                    }
                    g gVar = new g();
                    go0.c cVarA2 = go0.c.a("CronetUrlRequest#onNativeAdapterDestroyed scheduling callback");
                    try {
                        try {
                            this.h.execute(gVar);
                        } catch (RejectedExecutionException e2) {
                            org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception posting task to executor", e2);
                        }
                        if (cVarA2 != null) {
                            cVarA2.close();
                        }
                        if (cVarA != null) {
                            cVarA.close();
                        }
                    } catch (Throwable th) {
                        if (cVarA2 != null) {
                            try {
                                cVarA2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    @CalledByNative
    private void onReadCompleted(ByteBuffer byteBuffer, int i2, int i3, int i4, long j) {
        this.D.j(j);
        if (byteBuffer.position() != i3 || byteBuffer.limit() != i4) {
            A(new h0("ByteBuffer modified externally during read", null));
            return;
        }
        if (this.M == null) {
            this.M = new i();
        }
        byteBuffer.position(i3 + i2);
        i iVar = this.M;
        iVar.a = byteBuffer;
        I(iVar, "onReadCompleted");
    }

    @CalledByNative
    private void onRedirectReceived(String str, int i2, String str2, String[] strArr, boolean z, String str3, String str4, long j) {
        w1 w1VarJ = J(i2, str2, strArr, z, str3, str4, j);
        this.i.add(str);
        I(new b(this, w1VarJ, str), "onRedirectReceived");
    }

    @CalledByNative
    private void onResponseStarted(int i2, String str, String[] strArr, boolean z, String str2, String str3, long j) {
        this.D = J(i2, str, strArr, z, str2, str3, j);
        I(new c(), "onResponseStarted");
    }

    @CalledByNative
    private void onStatus(VersionSafeCallbacks$UrlRequestStatusListener versionSafeCallbacks$UrlRequestStatusListener, int i2) {
        I(new f(this, versionSafeCallbacks$UrlRequestStatusListener, i2), "onStatus");
    }

    @CalledByNative
    private void onSucceeded(long j) {
        this.D.j(j);
        I(new d(), "onSucceeded");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    private t0.e u() {
        Map<String, List<String>> mapA;
        String strE;
        boolean zK;
        int i2;
        long jA;
        long jMax;
        long jB;
        long jMax2;
        t0.e.a aVar;
        int iB;
        int iC;
        int iA;
        CronetUploadDataStream cronetUploadDataStream;
        int iT;
        w1 w1Var = this.D;
        if (w1Var != null) {
            mapA = w1Var.a();
            strE = this.D.e();
            int iC2 = this.D.c();
            zK = this.D.k();
            i2 = iC2;
        } else {
            mapA = Collections.EMPTY_MAP;
            strE = "";
            zK = false;
            i2 = 0;
        }
        String str = strE;
        long jLongValue = this.G.l().longValue();
        if (zK && jLongValue == 0) {
            jMax = 0;
            jA = 0;
        } else {
            jA = w0.a(this.o);
            jMax = Math.max(0L, jLongValue - jA);
        }
        long jLongValue2 = this.G.g().longValue();
        if (zK && jLongValue2 == 0) {
            jMax2 = 0;
            jB = 0;
        } else {
            jB = w0.b(mapA);
            jMax2 = Math.max(0L, jLongValue2 - jB);
        }
        Duration durationOfSeconds = (this.G.i() == null || this.G.j() == null) ? Duration.ofSeconds(0L) : Duration.ofMillis(this.G.j().getTime() - this.G.i().getTime());
        Duration durationOfSeconds2 = (this.G.i() == null || this.G.h() == null) ? Duration.ofSeconds(0L) : Duration.ofMillis(this.G.h().getTime() - this.G.i().getTime());
        t0.e.a aVar2 = t0.e.a.UNKNOWN;
        org.chromium.net.f fVar = this.F;
        if (!(fVar instanceof n1)) {
            if (fVar instanceof r1) {
                r1 r1Var = (r1) fVar;
                iB = r1Var.b();
                iC = r1Var.c();
                iA = r1Var.a();
                aVar = t0.e.a.NETWORK;
            } else {
                if (fVar != null) {
                    aVar2 = t0.e.a.OTHER;
                }
                aVar = aVar2;
                iB = 0;
            }
            long j = jMax;
            boolean z = this.H;
            boolean z2 = this.I;
            Duration duration = durationOfSeconds;
            t0.e.b bVarC = w0.c(this.E);
            int i3 = this.K;
            int i4 = this.J;
            cronetUploadDataStream = this.C;
            if (cronetUploadDataStream == null) {
                iT = 0;
            } else {
                iT = cronetUploadDataStream.t();
            }
            return new t0.e(jA, j, jB, jMax2, i2, duration, durationOfSeconds2, str, z, z2, bVarC, i3, i4, iT, false, this.L, Process.myUid(), iB, iC, iA, aVar, this.G.m(), ImplVersion.getCronetVersion(), l1.M(), CronetMetrics.d(this.G.f(), this.G.e(), -1L), CronetMetrics.d(this.G.o(), this.G.n(), -1L), CronetMetrics.d(this.G.c(), this.G.b(), -1L), CronetMetrics.d(this.G.i(), this.G.k(), -1L));
        }
        iB = ((n1) fVar).a();
        aVar = t0.e.a.NETWORK;
        iC = 0;
        iA = 0;
        long j2 = jMax;
        boolean z3 = this.H;
        boolean z4 = this.I;
        Duration duration2 = durationOfSeconds;
        t0.e.b bVarC2 = w0.c(this.E);
        int i5 = this.K;
        int i6 = this.J;
        cronetUploadDataStream = this.C;
        if (cronetUploadDataStream == null) {
            iT = 0;
        } else {
            iT = cronetUploadDataStream.t();
        }
        return new t0.e(jA, j2, jB, jMax2, i2, duration2, durationOfSeconds2, str, z3, z4, bVarC2, i5, i6, iT, false, this.L, Process.myUid(), iB, iC, iA, aVar, this.G.m(), ImplVersion.getCronetVersion(), l1.M(), CronetMetrics.d(this.G.f(), this.G.e(), -1L), CronetMetrics.d(this.G.o(), this.G.n(), -1L), CronetMetrics.d(this.G.c(), this.G.b(), -1L), CronetMetrics.d(this.G.i(), this.G.k(), -1L));
    }

    private void w() {
        synchronized (this.f) {
            try {
                if (this.c || B()) {
                    throw new IllegalStateException("Request is already started.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static int x(int i2) {
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                return 0;
            }
        }
        return i3;
    }

    private static int y(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 4 ? 4 : 5;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(int i2) {
        this.E = i2;
        if (this.b == 0) {
            return;
        }
        this.g.w();
        h1.h().g(this.b, i2 == 2);
        this.b = 0L;
    }

    void H(Throwable th) {
        z zVar = new z("Exception received from UploadDataProvider", th);
        org.chromium.base.n.e(CronetUrlRequestContext.w, "Exception in upload method", th);
        A(zVar);
    }

    @Override // org.chromium.net.j0
    public void a() {
        go0.c cVarA = go0.c.a("CronetUrlRequest#cancel");
        try {
            synchronized (this.f) {
                if (!B() && this.c) {
                    z(2);
                    if (cVarA != null) {
                        cVarA.close();
                        return;
                    }
                    return;
                }
                if (cVarA != null) {
                    cVarA.close();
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

    @Override // org.chromium.net.j0
    public void b() {
        go0.c cVarA = go0.c.a("CronetUrlRequest#followRedirect");
        try {
            synchronized (this.f) {
                if (!this.d) {
                    throw new IllegalStateException("No redirect to follow.");
                }
                this.d = false;
                if (B()) {
                    if (cVarA != null) {
                        cVarA.close();
                    }
                } else {
                    h1.h().f(this.b);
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

    @Override // org.chromium.net.j0
    public void c(ByteBuffer byteBuffer) {
        go0.c cVarA = go0.c.a("CronetUrlRequest#read");
        try {
            p1.b(byteBuffer);
            p1.a(byteBuffer);
            synchronized (this.f) {
                if (!this.e) {
                    throw new IllegalStateException("Unexpected read attempt.");
                }
                this.e = false;
                if (B()) {
                    if (cVarA != null) {
                        cVarA.close();
                    }
                } else {
                    if (!h1.h().b(this.b, byteBuffer, byteBuffer.position(), byteBuffer.limit())) {
                        this.e = true;
                        throw new IllegalArgumentException("Unable to call native read");
                    }
                    this.J++;
                    if (cVarA != null) {
                        cVarA.close();
                    }
                }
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

    /* JADX WARN: Code restructure failed: missing block: B:146:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0112, code lost:
    
        if (r1 == null) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0114, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0117, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0126, code lost:
    
        if (r1 == null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0128, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012b, code lost:
    
        return;
     */
    @Override // org.chromium.net.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() throws Throwable {
        int i2;
        go0.c cVarA = go0.c.a("CronetUrlRequest#start");
        try {
            try {
                synchronized (this.f) {
                    try {
                        w();
                        try {
                            h hVarH = h1.h();
                            long jS = this.g.s();
                            try {
                                String str = this.k;
                                try {
                                    int i3 = this.l;
                                    try {
                                        boolean z = this.q;
                                        try {
                                            boolean z2 = this.r;
                                            try {
                                                boolean z3 = this.s;
                                                try {
                                                    int i4 = this.t;
                                                    try {
                                                        boolean z4 = this.u;
                                                        try {
                                                            int i5 = this.v;
                                                            try {
                                                                int i6 = this.m;
                                                                byte[] bArr = this.x;
                                                                ByteBuffer byteBuffer = this.y;
                                                                int iPosition = byteBuffer != null ? byteBuffer.position() : 0;
                                                                ByteBuffer byteBuffer2 = this.y;
                                                                try {
                                                                    i2 = 1;
                                                                    try {
                                                                        this.b = hVarH.d(this, jS, str, i3, z, z2, z3, i4, z4, i5, i6, bArr, byteBuffer, iPosition, byteBuffer2 != null ? byteBuffer2.limit() : 0, this.z, this.A);
                                                                        this.g.y();
                                                                        if (!h1.h().c(this.b, this.n)) {
                                                                            throw new IllegalArgumentException("Invalid http method " + this.n);
                                                                        }
                                                                        boolean z5 = false;
                                                                        for (Map.Entry<String, String> entry : this.o) {
                                                                            if (entry.getKey().equalsIgnoreCase(HttpHeaders.CONTENT_TYPE) && !entry.getValue().isEmpty()) {
                                                                                z5 = true;
                                                                            }
                                                                            if (!h1.h().e(this.b, entry.getKey(), entry.getValue())) {
                                                                                throw new IllegalArgumentException("Invalid header with headername: " + entry.getKey());
                                                                            }
                                                                        }
                                                                        CronetUploadDataStream cronetUploadDataStream = this.C;
                                                                        if (cronetUploadDataStream == null) {
                                                                            this.c = true;
                                                                            K();
                                                                        } else {
                                                                            if (!z5) {
                                                                                throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
                                                                            }
                                                                            this.c = true;
                                                                            cronetUploadDataStream.w(new a(), "CronetUrlRequest#start");
                                                                        }
                                                                    } catch (RuntimeException e2) {
                                                                        e = e2;
                                                                        z(i2);
                                                                        this.g.x();
                                                                        throw e;
                                                                    }
                                                                } catch (RuntimeException e3) {
                                                                    e = e3;
                                                                    i2 = 1;
                                                                    z(i2);
                                                                    this.g.x();
                                                                    throw e;
                                                                }
                                                            } catch (RuntimeException e4) {
                                                                e = e4;
                                                            }
                                                        } catch (RuntimeException e5) {
                                                            e = e5;
                                                            i2 = 1;
                                                        }
                                                    } catch (RuntimeException e6) {
                                                        e = e6;
                                                        i2 = 1;
                                                    }
                                                } catch (RuntimeException e7) {
                                                    e = e7;
                                                    i2 = 1;
                                                }
                                            } catch (RuntimeException e8) {
                                                e = e8;
                                                i2 = 1;
                                            }
                                        } catch (RuntimeException e9) {
                                            e = e9;
                                            i2 = 1;
                                        }
                                    } catch (RuntimeException e10) {
                                        e = e10;
                                        i2 = 1;
                                    }
                                } catch (RuntimeException e11) {
                                    e = e11;
                                    i2 = 1;
                                }
                            } catch (RuntimeException e12) {
                                e = e12;
                                i2 = 1;
                            }
                        } catch (RuntimeException e13) {
                            e = e13;
                            i2 = 1;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                throw th;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                if (cVarA == 0) {
                    throw th4;
                }
                try {
                    cVarA.close();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    void v() {
        if (!this.a && this.g.v(Thread.currentThread())) {
            throw new org.chromium.net.n();
        }
    }
}
