package org.chromium.net.impl;

import android.os.ConditionVariable;
import android.os.SystemClock;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import internal.org.jni_zero.CalledByNative;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.impl.proto.RequestContextConfigOptions;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class CronetUrlRequestContext extends f0 {
    static final String w = "CronetUrlRequestContext";
    private static final HashSet<String> x = new HashSet<>();
    private final Object a;
    private final ConditionVariable b;
    private final AtomicInteger c;
    private final AtomicInteger d;
    private long e;
    private Thread f;
    private final boolean g;
    private final Object h;
    private final Object i;
    private int j;
    private int k;
    private int l;
    private int m;
    private final org.chromium.base.p<b2> n;
    private final org.chromium.base.p<c2> o;
    private final Map<org.chromium.net.f0.a, d2> p;
    private final ConditionVariable q;
    private final String r;
    private long s;
    private final long t;
    private final t0 u;
    private List<g2> v;

    class a implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ CronetUrlRequestContext b;

        a(CronetUrlRequestContext cronetUrlRequestContext, e eVar) {
            this.a = eVar;
            this.b = cronetUrlRequestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.b.a) {
                try {
                    go0.c cVarA = go0.c.a("CronetUrlRequestContext#CronetUrlRequestContext initializing request context");
                    try {
                        g1.f().d(this.b.e, this.b);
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
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            e eVar = this.a;
            if (eVar != null) {
                eVar.c();
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ b2 a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ CronetUrlRequestContext e;

        b(CronetUrlRequestContext cronetUrlRequestContext, b2 b2Var, int i, long j, int i2) {
            this.a = b2Var;
            this.b = i;
            this.c = j;
            this.d = i2;
            this.e = cronetUrlRequestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c, this.d);
        }
    }

    class c implements Runnable {
        final /* synthetic */ c2 a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ CronetUrlRequestContext e;

        c(CronetUrlRequestContext cronetUrlRequestContext, c2 c2Var, int i, long j, int i2) {
            this.a = c2Var;
            this.b = i;
            this.c = j;
            this.d = i2;
            this.e = cronetUrlRequestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c, this.d);
        }
    }

    class d implements Runnable {
        final /* synthetic */ d2 a;
        final /* synthetic */ org.chromium.net.f0 b;
        final /* synthetic */ CronetUrlRequestContext c;

        d(CronetUrlRequestContext cronetUrlRequestContext, d2 d2Var, org.chromium.net.f0 f0Var) {
            this.a = d2Var;
            this.b = f0Var;
            this.c = cronetUrlRequestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    private static final class e {
        private final t0 a;
        private final long b;
        private final t0.c c;

        public e(t0 t0Var, long j, long j2) {
            t0.c cVar = new t0.c();
            this.c = cVar;
            this.a = t0Var;
            cVar.a = j;
            cVar.f = l1.M();
            cVar.e = ImplVersion.getCronetVersion();
            this.b = j2;
        }

        private int a() {
            return (int) (SystemClock.uptimeMillis() - this.b);
        }

        private void b() {
            t0.c cVar = this.c;
            if (cVar.b < 0 || cVar.c < 0) {
                return;
            }
            this.a.d(cVar);
        }

        public void c() {
            int iA = a();
            synchronized (this.c) {
                this.c.c = iA;
                b();
            }
        }

        public void d() {
            int iA = a();
            synchronized (this.c) {
                this.c.b = iA;
                b();
            }
        }
    }

    interface f {
        long a(long j);

        long b(byte[] bArr);

        void c(long j, String str, byte[][] bArr, boolean z, long j2);

        void d(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void e(long j, String str, int i, int i2);
    }

    public CronetUrlRequestContext(g0 g0Var, long j) {
        Object obj = new Object();
        this.a = obj;
        this.b = new ConditionVariable(false);
        this.c = new AtomicInteger(0);
        this.d = new AtomicInteger(0);
        this.h = new Object();
        this.i = new Object();
        this.j = 0;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        org.chromium.base.p<b2> pVar = new org.chromium.base.p<>();
        this.n = pVar;
        org.chromium.base.p<c2> pVar2 = new org.chromium.base.p<>();
        this.o = pVar2;
        this.p = new HashMap();
        this.q = new ConditionVariable();
        this.s = -1L;
        go0.c cVarA = go0.c.a("CronetUrlRequestContext#CronetUrlRequestContext");
        try {
            pVar.n();
            pVar2.n();
            this.g = g0Var.B();
            boolean zB = CronetLibraryLoader.b(g0Var.q(), g0Var);
            if (g0Var.x() == 1) {
                String strJ = g0Var.J();
                this.r = strJ;
                HashSet<String> hashSet = x;
                synchronized (hashSet) {
                    try {
                        if (!hashSet.add(strJ)) {
                            throw new IllegalStateException("Disk cache storage path already in use");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                this.r = null;
            }
            g0Var.t();
            synchronized (obj) {
                try {
                    go0.c cVarA2 = go0.c.a("CronetUrlRequestContext#CronetUrlRequestContext creating adapter");
                    try {
                        this.e = g1.f().a(o(g0Var));
                        if (cVarA2 != null) {
                            cVarA2.close();
                        }
                        if (this.e == 0) {
                            throw new NullPointerException("Context Adapter creation failed.");
                        }
                    } catch (Throwable th2) {
                        if (cVarA2 == null) {
                            throw th2;
                        }
                        try {
                            cVarA2.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            t0.d dVarM = l1.M();
            t0 t0VarA = u0.a(g0Var.q(), dVarM);
            this.u = t0VarA;
            this.t = t0VarA.a();
            t0.a aVarK = g0Var.K();
            try {
                t0VarA.c(r(), aVarK, m(), dVarM);
            } catch (RuntimeException e2) {
                org.chromium.base.n.k(w, "Error while trying to log CronetEngine creation: ", e2);
            }
            e eVar = zB ? new e(this.u, aVarK.a(), j) : null;
            CronetLibraryLoader.h(new a(this, eVar));
            if (eVar != null) {
                eVar.d();
            }
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th5) {
            if (cVarA == null) {
                throw th5;
            }
            try {
                cVarA.close();
                throw th5;
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
                throw th5;
            }
        }
    }

    private static void A(Executor executor, final Runnable runnable, final s1 s1Var, final String str) {
        go0.c cVarA = go0.c.a("CronetUrlRequestContext#postObservationTaskToExecutor " + str);
        if (s1Var != null) {
            try {
                s1Var.b();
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
        try {
            executor.execute(new Runnable() { // from class: org.chromium.net.impl.e1
                @Override // java.lang.Runnable
                public final void run() {
                    CronetUrlRequestContext.g(str, runnable, s1Var);
                }
            });
        } catch (RejectedExecutionException e2) {
            if (s1Var != null) {
                s1Var.a();
            }
            org.chromium.base.n.e(w, "Exception posting task to executor", e2);
        }
        if (cVarA != null) {
            cVarA.close();
        }
    }

    private static void B(Executor executor, final Runnable runnable, final String str) {
        executor.execute(new Runnable() { // from class: org.chromium.net.impl.f1
            @Override // java.lang.Runnable
            public final void run() {
                CronetUrlRequestContext.j(str, runnable);
            }
        });
    }

    public static /* synthetic */ void g(String str, Runnable runnable, s1 s1Var) {
        go0.c cVarA = go0.c.a("CronetUrlRequestContext#postObservationTaskToExecutor " + str + " running callback");
        try {
            try {
                try {
                    runnable.run();
                    if (s1Var != null) {
                        s1Var.a();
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
            } catch (Exception e2) {
                org.chromium.base.n.e(w, "Exception thrown from observation task", e2);
                if (s1Var != null) {
                }
            }
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th3) {
            if (s1Var != null) {
                s1Var.a();
            }
            throw th3;
        }
    }

    public static /* synthetic */ void i(CompletionOnceCallback completionOnceCallback, g2 g2Var, ArrayList arrayList, int i) {
        try {
            try {
                completionOnceCallback.a(g2Var.c(Collections.unmodifiableList(arrayList), i) ? 0 : -100);
                completionOnceCallback.close();
            } catch (Throwable th) {
                completionOnceCallback.a(-100);
                throw th;
            }
        } catch (Throwable th2) {
            if (completionOnceCallback != null) {
                try {
                    completionOnceCallback.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @CalledByNative
    private void initNetworkThread() {
        this.f = Thread.currentThread();
        this.b.open();
    }

    public static /* synthetic */ void j(String str, Runnable runnable) {
        go0.c cVarA = go0.c.a("CronetUrlRequestContext#postTaskToExecutor " + str + " running callback");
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

    private t0.f m() {
        return new t0.f(t().split(Constants.SEPARATOR)[1].split("@")[0]);
    }

    private void n() throws IllegalStateException {
        if (!u()) {
            throw new IllegalStateException("Engine is shut down.");
        }
    }

    public static long o(g0 g0Var) {
        long jB = g1.f().b(p(g0Var).toByteArray());
        if (jB == 0) {
            throw new IllegalArgumentException("Experimental options parsing failed.");
        }
        for (g0.c cVar : g0Var.G()) {
            g1.f().e(jB, cVar.a, cVar.b, cVar.c);
        }
        for (g0.b bVar : g0Var.E()) {
            g1.f().c(jB, bVar.a, bVar.b, bVar.c, bVar.d.getTime());
        }
        return jB;
    }

    @CalledByNative
    private void onBeforeTunnelRequest(int i, final ProxyCallbackRequestImpl proxyCallbackRequestImpl) {
        go0.c cVarA = go0.c.a("CronetUrlRequestContext#onBeforeTunnelRequest");
        try {
            final g2 g2Var = this.v.get(i);
            B(g2Var.a(), new Runnable() { // from class: org.chromium.net.impl.c1
                @Override // java.lang.Runnable
                public final void run() {
                    g2Var.b(proxyCallbackRequestImpl);
                }
            }, "onBeforeTunnelRequest");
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
    private void onEffectiveConnectionTypeChanged(int i) {
        synchronized (this.h) {
            this.j = i;
        }
    }

    @CalledByNative
    private void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3) {
        synchronized (this.h) {
            this.k = i;
            this.l = i2;
            this.m = i3;
        }
    }

    @CalledByNative
    private void onRttObservation(int i, long j, int i2) {
        synchronized (this.h) {
            try {
                for (b2 b2Var : this.n) {
                    CronetUrlRequestContext cronetUrlRequestContext = this;
                    int i3 = i;
                    long j2 = j;
                    int i4 = i2;
                    z(b2Var.a(), new b(cronetUrlRequestContext, b2Var, i3, j2, i4), "onRttObservation");
                    this = cronetUrlRequestContext;
                    i = i3;
                    j = j2;
                    i2 = i4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @CalledByNative
    private void onThroughputObservation(int i, long j, int i2) {
        synchronized (this.h) {
            try {
                for (c2 c2Var : this.o) {
                    CronetUrlRequestContext cronetUrlRequestContext = this;
                    int i3 = i;
                    long j2 = j;
                    int i4 = i2;
                    z(c2Var.a(), new c(cronetUrlRequestContext, c2Var, i3, j2, i4), "onThroughputObservation");
                    this = cronetUrlRequestContext;
                    i = i3;
                    j = j2;
                    i2 = i4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @CalledByNative
    private void onTunnelHeadersReceived(int i, String[] strArr, final int i2, final CompletionOnceCallback completionOnceCallback) {
        go0.c cVarA = go0.c.a("CronetUrlRequestContext#onTunnelHeadersReceived");
        try {
            final ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < strArr.length; i3 += 2) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(strArr[i3], strArr[i3 + 1]));
            }
            final g2 g2Var = this.v.get(i);
            B(g2Var.a(), new Runnable() { // from class: org.chromium.net.impl.d1
                @Override // java.lang.Runnable
                public final void run() {
                    CronetUrlRequestContext.i(completionOnceCallback, g2Var, arrayList, i2);
                }
            }, "onTunnelHeadersReceived");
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

    private static RequestContextConfigOptions p(g0 g0Var) {
        Map<String, org.chromium.net.httpflags.c.b> mapB = k1.a(org.chromium.base.g.d(), l1.M()).b();
        org.chromium.net.httpflags.c.b bVar = mapB.get("Cronet_override_network_thread_priority");
        org.chromium.net.httpflags.c.b bVar2 = mapB.get("Cronet_always_enable_brotli");
        RequestContextConfigOptions.b bVarE = RequestContextConfigOptions.q().H(g0Var.F()).y(g0Var.v()).t((bVar2 != null ? bVar2.d() : false) || g0Var.h()).v(g0Var.i()).C(g0Var.x()).z(g0Var.w()).D(g0Var.A()).w(g0Var.B()).u(g0Var.D()).E(bVar != null ? (int) bVar.g() : 0);
        g0Var.t();
        if (g0Var.u() != null) {
            bVarE.J(g0Var.u());
        }
        if (g0Var.J() != null) {
            bVarE.I(g0Var.J());
        }
        if (g0Var.r() != null) {
            bVarE.G(g0Var.r());
        }
        if (g0Var.p() != null) {
            bVarE.x(g0Var.p());
        }
        return (RequestContextConfigOptions) bVarE.g();
    }

    private boolean u() {
        return this.e != 0;
    }

    private static void z(Executor executor, Runnable runnable, String str) {
        A(executor, runnable, null, str);
    }

    void C(org.chromium.net.f0 f0Var, s1 s1Var, d2 d2Var) {
        ArrayList<d2> arrayList = new ArrayList();
        synchronized (this.i) {
            arrayList.addAll(this.p.values());
        }
        if (d2Var != null) {
            arrayList.add(d2Var);
        }
        for (d2 d2Var2 : arrayList) {
            A(d2Var2.a(), new d(this, d2Var2, f0Var), s1Var, "reportRequestFinished");
        }
    }

    @Override // org.chromium.net.e
    public URLStreamHandlerFactory a() {
        return new lo0.k(this);
    }

    @Override // org.chromium.net.i, org.chromium.net.e
    public /* bridge */ /* synthetic */ org.chromium.net.j0.a b(String str, org.chromium.net.j0.b bVar, Executor executor) {
        return super.b(str, bVar, executor);
    }

    @Override // org.chromium.net.e
    public URLConnection c(URL url) {
        return e(url, Proxy.NO_PROXY);
    }

    @Override // org.chromium.net.i
    public URLConnection e(URL url, Proxy proxy) {
        if (proxy.type() != Proxy.Type.DIRECT) {
            throw new UnsupportedOperationException();
        }
        String protocol = url.getProtocol();
        if (Constants.HTTP_SCHEME.equals(protocol) || Constants.HTTPS_SCHEME.equals(protocol)) {
            return new lo0.g(url, this);
        }
        throw new UnsupportedOperationException("Unexpected protocol:" + protocol);
    }

    @Override // org.chromium.net.impl.f0
    public org.chromium.net.k f(String str, org.chromium.net.j0.b bVar, Executor executor, int i, Collection<Object> collection, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5, int i3, org.chromium.net.f0.a aVar, int i4, long j, String str2, ArrayList<Map.Entry<String, String>> arrayList, org.chromium.net.h0 h0Var, Executor executor2, byte[] bArr, ByteBuffer byteBuffer, String str3) throws Throwable {
        long j2 = j == -1 ? this.s : j;
        synchronized (this.a) {
            try {
                try {
                    n();
                    return new CronetUrlRequest(this, str, i, bVar, executor, collection, z, z2, z3, z4, i2, z5, i3, aVar, i4, j2, str2, arrayList, h0Var, executor2, bArr, byteBuffer, str3);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    t0 q() {
        return this.u;
    }

    long r() {
        return this.t;
    }

    public long s() {
        long j;
        synchronized (this.a) {
            n();
            j = this.e;
        }
        return j;
    }

    @CalledByNative
    public void stopNetLogCompleted() {
        this.q.open();
    }

    public String t() {
        return "Cronet/" + ImplVersion.getCronetVersionWithLastChange();
    }

    public boolean v(Thread thread) {
        return thread == this.f;
    }

    void w() {
        this.c.decrementAndGet();
    }

    void x() {
        this.d.decrementAndGet();
    }

    void y() {
        this.d.incrementAndGet();
        this.c.incrementAndGet();
    }
}
