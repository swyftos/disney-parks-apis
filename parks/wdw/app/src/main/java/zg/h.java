package zg;

import android.util.Log;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
class h<R> implements zg.f.a, Runnable, Comparable<h<?>>, th.a.f {
    private xg.a A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile zg.f C;
    private volatile boolean D;
    private volatile boolean E;
    private boolean F;
    private final e d;
    private final x4.g<h<?>> e;
    private com.bumptech.glide.d h;
    private xg.f i;
    private com.bumptech.glide.g j;
    private n k;
    private int l;
    private int m;
    private j n;
    private xg.h o;
    private b<R> p;
    private int q;
    private EnumC0341h r;
    private g s;
    private long t;
    private boolean u;
    private Object v;
    private Thread w;
    private xg.f x;
    private xg.f y;
    private Object z;
    private final zg.g<R> a = new zg.g<>();
    private final List<Throwable> b = new ArrayList();
    private final th.c c = th.c.a();
    private final d<?> f = new d<>();
    private final f g = new f();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[xg.c.values().length];
            c = iArr;
            try {
                iArr[xg.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[xg.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0341h.values().length];
            b = iArr2;
            try {
                iArr2[EnumC0341h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[EnumC0341h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[EnumC0341h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[EnumC0341h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[EnumC0341h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b<R> {
        void a(h<?> hVar);

        void c(v<R> vVar, xg.a aVar, boolean z);

        void d(q qVar);
    }

    private final class c<Z> implements i.a<Z> {
        private final xg.a a;

        c(xg.a aVar) {
            this.a = aVar;
        }

        @Override // zg.i.a
        public v<Z> a(v<Z> vVar) {
            return h.this.y(this.a, vVar);
        }
    }

    private static class d<Z> {
        private xg.f a;
        private xg.k<Z> b;
        private u<Z> c;

        d() {
        }

        void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        void b(e eVar, xg.h hVar) {
            th.b.a("DecodeJob.encode");
            try {
                eVar.a().b(this.a, new zg.e(this.b, this.c, hVar));
            } finally {
                this.c.g();
                th.b.e();
            }
        }

        boolean c() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(xg.f fVar, xg.k<X> kVar, u<X> uVar) {
            this.a = fVar;
            this.b = kVar;
            this.c = uVar;
        }
    }

    interface e {
        bh.a a();
    }

    private static class f {
        private boolean a;
        private boolean b;
        private boolean c;

        f() {
        }

        private boolean a(boolean z) {
            return (this.c || z || this.b) && this.a;
        }

        synchronized boolean b() {
            this.b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.c = true;
            return a(false);
        }

        synchronized boolean d(boolean z) {
            this.a = true;
            return a(z);
        }

        synchronized void e() {
            this.b = false;
            this.a = false;
            this.c = false;
        }
    }

    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: zg.h$h, reason: collision with other inner class name */
    private enum EnumC0341h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, x4.g<h<?>> gVar) {
        this.d = eVar;
        this.e = gVar;
    }

    private void A() {
        this.g.e();
        this.f.a();
        this.a.a();
        this.D = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.b.clear();
        this.e.a(this);
    }

    private void B() {
        this.w = Thread.currentThread();
        this.t = sh.g.b();
        boolean zB = false;
        while (!this.E && this.C != null && !(zB = this.C.b())) {
            this.r = n(this.r);
            this.C = k();
            if (this.r == EnumC0341h.SOURCE) {
                d();
                return;
            }
        }
        if ((this.r == EnumC0341h.FINISHED || this.E) && !zB) {
            v();
        }
    }

    private <Data, ResourceType> v<R> C(Data data, xg.a aVar, t<Data, ResourceType, R> tVar) throws q {
        xg.h hVarO = o(aVar);
        com.bumptech.glide.load.data.e<Data> eVarL = this.h.i().l(data);
        try {
            return tVar.a(eVarL, hVarO, this.l, this.m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void D() {
        int i = a.a[this.s.ordinal()];
        if (i == 1) {
            this.r = n(EnumC0341h.INITIALIZE);
            this.C = k();
            B();
        } else if (i == 2) {
            B();
        } else {
            if (i == 3) {
                j();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private void E() {
        Throwable th2;
        this.c.c();
        if (!this.D) {
            this.D = true;
            return;
        }
        if (this.b.isEmpty()) {
            th2 = null;
        } else {
            List<Throwable> list = this.b;
            th2 = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    private <Data> v<R> h(com.bumptech.glide.load.data.d<?> dVar, Data data, xg.a aVar) throws q {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = sh.g.b();
            v<R> vVarI = i(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + vVarI, jB);
            }
            return vVarI;
        } finally {
            dVar.b();
        }
    }

    private <Data> v<R> i(Data data, xg.a aVar) throws q {
        return C(data, aVar, this.a.h(data.getClass()));
    }

    private void j() {
        v<R> vVarH;
        if (Log.isLoggable("DecodeJob", 2)) {
            s("Retrieved data", this.t, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        try {
            vVarH = h(this.B, this.z, this.A);
        } catch (q e2) {
            e2.i(this.y, this.A);
            this.b.add(e2);
            vVarH = null;
        }
        if (vVarH != null) {
            u(vVarH, this.A, this.F);
        } else {
            B();
        }
    }

    private zg.f k() {
        int i = a.b[this.r.ordinal()];
        if (i == 1) {
            return new w(this.a, this);
        }
        if (i == 2) {
            return new zg.c(this.a, this);
        }
        if (i == 3) {
            return new z(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private EnumC0341h n(EnumC0341h enumC0341h) {
        int i = a.b[enumC0341h.ordinal()];
        if (i == 1) {
            return this.n.a() ? EnumC0341h.DATA_CACHE : n(EnumC0341h.DATA_CACHE);
        }
        if (i == 2) {
            return this.u ? EnumC0341h.FINISHED : EnumC0341h.SOURCE;
        }
        if (i == 3 || i == 4) {
            return EnumC0341h.FINISHED;
        }
        if (i == 5) {
            return this.n.b() ? EnumC0341h.RESOURCE_CACHE : n(EnumC0341h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0341h);
    }

    private xg.h o(xg.a aVar) {
        xg.h hVar = this.o;
        boolean z = aVar == xg.a.RESOURCE_DISK_CACHE || this.a.x();
        xg.g<Boolean> gVar = gh.n.j;
        Boolean bool = (Boolean) hVar.c(gVar);
        if (bool != null && (!bool.booleanValue() || z)) {
            return hVar;
        }
        xg.h hVar2 = new xg.h();
        hVar2.d(this.o);
        hVar2.e(gVar, Boolean.valueOf(z));
        return hVar2;
    }

    private int p() {
        return this.j.ordinal();
    }

    private void r(String str, long j) {
        s(str, j, null);
    }

    private void s(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(sh.g.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        LogInstrumentation.v("DecodeJob", sb.toString());
    }

    private void t(v<R> vVar, xg.a aVar, boolean z) {
        E();
        this.p.c(vVar, aVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(v<R> vVar, xg.a aVar, boolean z) {
        u uVar;
        th.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (vVar instanceof r) {
                ((r) vVar).initialize();
            }
            if (this.f.c()) {
                vVar = u.d(vVar);
                uVar = vVar;
            } else {
                uVar = 0;
            }
            t(vVar, aVar, z);
            this.r = EnumC0341h.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.o);
                }
                if (uVar != 0) {
                    uVar.g();
                }
                w();
                th.b.e();
            } catch (Throwable th2) {
                if (uVar != 0) {
                    uVar.g();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            th.b.e();
            throw th3;
        }
    }

    private void v() {
        E();
        this.p.d(new q("Failed to load resource", new ArrayList(this.b)));
        x();
    }

    private void w() {
        if (this.g.b()) {
            A();
        }
    }

    private void x() {
        if (this.g.c()) {
            A();
        }
    }

    boolean F() {
        EnumC0341h enumC0341hN = n(EnumC0341h.INITIALIZE);
        return enumC0341hN == EnumC0341h.RESOURCE_CACHE || enumC0341hN == EnumC0341h.DATA_CACHE;
    }

    @Override // zg.f.a
    public void a(xg.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, xg.a aVar, xg.f fVar2) {
        this.x = fVar;
        this.z = obj;
        this.B = dVar;
        this.A = aVar;
        this.y = fVar2;
        this.F = fVar != this.a.c().get(0);
        if (Thread.currentThread() != this.w) {
            this.s = g.DECODE_DATA;
            this.p.a(this);
        } else {
            th.b.a("DecodeJob.decodeFromRetrievedData");
            try {
                j();
            } finally {
                th.b.e();
            }
        }
    }

    @Override // zg.f.a
    public void c(xg.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, xg.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.j(fVar, aVar, dVar.a());
        this.b.add(qVar);
        if (Thread.currentThread() == this.w) {
            B();
        } else {
            this.s = g.SWITCH_TO_SOURCE_SERVICE;
            this.p.a(this);
        }
    }

    @Override // zg.f.a
    public void d() {
        this.s = g.SWITCH_TO_SOURCE_SERVICE;
        this.p.a(this);
    }

    @Override // th.a.f
    public th.c e() {
        return this.c;
    }

    public void f() {
        this.E = true;
        zg.f fVar = this.C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(h<?> hVar) {
        int iP = p() - hVar.p();
        return iP == 0 ? this.q - hVar.q : iP;
    }

    h<R> q(com.bumptech.glide.d dVar, Object obj, n nVar, xg.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, j jVar, Map<Class<?>, xg.l<?>> map, boolean z, boolean z2, boolean z3, xg.h hVar, b<R> bVar, int i3) {
        this.a.v(dVar, obj, fVar, i, i2, jVar, cls, cls2, gVar, hVar, map, z, z2, this.d);
        this.h = dVar;
        this.i = fVar;
        this.j = gVar;
        this.k = nVar;
        this.l = i;
        this.m = i2;
        this.n = jVar;
        this.u = z3;
        this.o = hVar;
        this.p = bVar;
        this.q = i3;
        this.s = g.INITIALIZE;
        this.v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        th.b.c("DecodeJob#run(reason=%s, model=%s)", this.s, this.v);
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        v();
                        if (dVar != null) {
                            dVar.b();
                        }
                        th.b.e();
                        return;
                    }
                    D();
                    if (dVar != null) {
                        dVar.b();
                    }
                    th.b.e();
                } catch (zg.b e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    LogInstrumentation.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th2);
                }
                if (this.r != EnumC0341h.ENCODE) {
                    this.b.add(th2);
                    v();
                }
                if (!this.E) {
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (dVar != null) {
                dVar.b();
            }
            th.b.e();
            throw th3;
        }
    }

    <Z> v<Z> y(xg.a aVar, v<Z> vVar) {
        v<Z> vVarB;
        xg.l<Z> lVar;
        xg.c cVarA;
        xg.f dVar;
        Class<?> cls = vVar.get().getClass();
        xg.k<Z> kVarN = null;
        if (aVar != xg.a.RESOURCE_DISK_CACHE) {
            xg.l<Z> lVarS = this.a.s(cls);
            lVar = lVarS;
            vVarB = lVarS.b(this.h, vVar, this.l, this.m);
        } else {
            vVarB = vVar;
            lVar = null;
        }
        if (!vVar.equals(vVarB)) {
            vVar.c();
        }
        if (this.a.w(vVarB)) {
            kVarN = this.a.n(vVarB);
            cVarA = kVarN.a(this.o);
        } else {
            cVarA = xg.c.NONE;
        }
        xg.k kVar = kVarN;
        if (!this.n.d(!this.a.y(this.x), aVar, cVarA)) {
            return vVarB;
        }
        if (kVar == null) {
            throw new com.bumptech.glide.i.d(vVarB.get().getClass());
        }
        int i = a.c[cVarA.ordinal()];
        if (i == 1) {
            dVar = new zg.d(this.x, this.i);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarA);
            }
            dVar = new x(this.a.b(), this.x, this.i, this.l, this.m, lVar, cls, this.o);
        }
        u uVarD = u.d(vVarB);
        this.f.d(dVar, kVar, uVarD);
        return uVarD;
    }

    void z(boolean z) {
        if (this.g.d(z)) {
            A();
        }
    }
}
