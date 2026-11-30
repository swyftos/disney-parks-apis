package wg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
class h<R> implements wg.f.a, Runnable, Comparable<h<?>>, qh.a.f {
    private ug.a A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile wg.f C;
    private volatile boolean D;
    private volatile boolean E;
    private boolean F;
    private final e d;
    private final t4.g<h<?>> e;
    private com.bumptech.glide.d h;
    private ug.f i;
    private com.bumptech.glide.j j;
    private n k;
    private int l;
    private int m;
    private j n;
    private ug.i o;
    private b<R> p;
    private int q;
    private EnumC0299h r;
    private g s;
    private long t;
    private boolean u;
    private Object v;
    private Thread w;
    private ug.f x;
    private ug.f y;
    private Object z;
    private final wg.g<R> a = new wg.g<>();
    private final List<Throwable> b = new ArrayList();
    private final qh.c c = qh.c.a();
    private final d<?> f = new d<>();
    private final f g = new f();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[ug.c.values().length];
            c = iArr;
            try {
                iArr[ug.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[ug.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0299h.values().length];
            b = iArr2;
            try {
                iArr2[EnumC0299h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[EnumC0299h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[EnumC0299h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[EnumC0299h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[EnumC0299h.INITIALIZE.ordinal()] = 5;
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

        void c(v<R> vVar, ug.a aVar, boolean z);

        void d(q qVar);
    }

    private final class c<Z> implements i.a<Z> {
        private final ug.a a;

        c(ug.a aVar) {
            this.a = aVar;
        }

        @Override // wg.i.a
        public v<Z> a(v<Z> vVar) {
            return h.this.y(this.a, vVar);
        }
    }

    private static class d<Z> {
        private ug.f a;
        private ug.l<Z> b;
        private u<Z> c;

        d() {
        }

        void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        void b(e eVar, ug.i iVar) {
            qh.b.a("DecodeJob.encode");
            try {
                eVar.a().b(this.a, new wg.e(this.b, this.c, iVar));
            } finally {
                this.c.g();
                qh.b.e();
            }
        }

        boolean c() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(ug.f fVar, ug.l<X> lVar, u<X> uVar) {
            this.a = fVar;
            this.b = lVar;
            this.c = uVar;
        }
    }

    interface e {
        yg.a a();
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

    /* JADX INFO: renamed from: wg.h$h, reason: collision with other inner class name */
    private enum EnumC0299h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, t4.g<h<?>> gVar) {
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
        this.e.b(this);
    }

    private void B(g gVar) {
        this.s = gVar;
        this.p.a(this);
    }

    private void C() {
        this.w = Thread.currentThread();
        this.t = ph.g.b();
        boolean zA = false;
        while (!this.E && this.C != null && !(zA = this.C.a())) {
            this.r = n(this.r);
            this.C = m();
            if (this.r == EnumC0299h.SOURCE) {
                B(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == EnumC0299h.FINISHED || this.E) && !zA) {
            v();
        }
    }

    private <Data, ResourceType> v<R> D(Data data, ug.a aVar, t<Data, ResourceType, R> tVar) throws q {
        ug.i iVarO = o(aVar);
        com.bumptech.glide.load.data.e<Data> eVarL = this.h.i().l(data);
        try {
            return tVar.a(eVarL, iVarO, this.l, this.m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void E() {
        int i = a.a[this.s.ordinal()];
        if (i == 1) {
            this.r = n(EnumC0299h.INITIALIZE);
            this.C = m();
            C();
        } else if (i == 2) {
            C();
        } else {
            if (i == 3) {
                l();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private void F() {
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

    private <Data> v<R> h(com.bumptech.glide.load.data.d<?> dVar, Data data, ug.a aVar) throws q {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = ph.g.b();
            v<R> vVarJ = j(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + vVarJ, jB);
            }
            return vVarJ;
        } finally {
            dVar.b();
        }
    }

    private <Data> v<R> j(Data data, ug.a aVar) throws q {
        return D(data, aVar, this.a.h(data.getClass()));
    }

    private void l() {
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
            C();
        }
    }

    private wg.f m() {
        int i = a.b[this.r.ordinal()];
        if (i == 1) {
            return new w(this.a, this);
        }
        if (i == 2) {
            return new wg.c(this.a, this);
        }
        if (i == 3) {
            return new z(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private EnumC0299h n(EnumC0299h enumC0299h) {
        int i = a.b[enumC0299h.ordinal()];
        if (i == 1) {
            return this.n.a() ? EnumC0299h.DATA_CACHE : n(EnumC0299h.DATA_CACHE);
        }
        if (i == 2) {
            return this.u ? EnumC0299h.FINISHED : EnumC0299h.SOURCE;
        }
        if (i == 3 || i == 4) {
            return EnumC0299h.FINISHED;
        }
        if (i == 5) {
            return this.n.b() ? EnumC0299h.RESOURCE_CACHE : n(EnumC0299h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0299h);
    }

    private ug.i o(ug.a aVar) {
        ug.i iVar = this.o;
        boolean z = aVar == ug.a.RESOURCE_DISK_CACHE || this.a.x();
        ug.h<Boolean> hVar = dh.m.j;
        Boolean bool = (Boolean) iVar.c(hVar);
        if (bool != null && (!bool.booleanValue() || z)) {
            return iVar;
        }
        ug.i iVar2 = new ug.i();
        iVar2.d(this.o);
        iVar2.f(hVar, Boolean.valueOf(z));
        return iVar2;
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
        sb.append(ph.g.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        LogInstrumentation.v("DecodeJob", sb.toString());
    }

    private void t(v<R> vVar, ug.a aVar, boolean z) {
        F();
        this.p.c(vVar, aVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(v<R> vVar, ug.a aVar, boolean z) {
        u uVar;
        qh.b.a("DecodeJob.notifyEncodeAndRelease");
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
            this.r = EnumC0299h.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.o);
                }
                if (uVar != 0) {
                    uVar.g();
                }
                w();
                qh.b.e();
            } catch (Throwable th2) {
                if (uVar != 0) {
                    uVar.g();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            qh.b.e();
            throw th3;
        }
    }

    private void v() {
        F();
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

    boolean G() {
        EnumC0299h enumC0299hN = n(EnumC0299h.INITIALIZE);
        return enumC0299hN == EnumC0299h.RESOURCE_CACHE || enumC0299hN == EnumC0299h.DATA_CACHE;
    }

    @Override // wg.f.a
    public void b(ug.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, ug.a aVar, ug.f fVar2) {
        this.x = fVar;
        this.z = obj;
        this.B = dVar;
        this.A = aVar;
        this.y = fVar2;
        this.F = fVar != this.a.c().get(0);
        if (Thread.currentThread() != this.w) {
            B(g.DECODE_DATA);
            return;
        }
        qh.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            l();
        } finally {
            qh.b.e();
        }
    }

    @Override // wg.f.a
    public void c(ug.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, ug.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.j(fVar, aVar, dVar.a());
        this.b.add(qVar);
        if (Thread.currentThread() != this.w) {
            B(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            C();
        }
    }

    @Override // wg.f.a
    public void d() {
        B(g.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // qh.a.f
    public qh.c e() {
        return this.c;
    }

    public void f() {
        this.E = true;
        wg.f fVar = this.C;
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

    h<R> q(com.bumptech.glide.d dVar, Object obj, n nVar, ug.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.j jVar, j jVar2, Map<Class<?>, ug.m<?>> map, boolean z, boolean z2, boolean z3, ug.i iVar, b<R> bVar, int i3) {
        this.a.v(dVar, obj, fVar, i, i2, jVar2, cls, cls2, jVar, iVar, map, z, z2, this.d);
        this.h = dVar;
        this.i = fVar;
        this.j = jVar;
        this.k = nVar;
        this.l = i;
        this.m = i2;
        this.n = jVar2;
        this.u = z3;
        this.o = iVar;
        this.p = bVar;
        this.q = i3;
        this.s = g.INITIALIZE;
        this.v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        qh.b.c("DecodeJob#run(reason=%s, model=%s)", this.s, this.v);
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                if (this.E) {
                    v();
                    if (dVar != null) {
                        dVar.b();
                    }
                    qh.b.e();
                    return;
                }
                E();
                if (dVar != null) {
                    dVar.b();
                }
                qh.b.e();
            } catch (Throwable th2) {
                if (dVar != null) {
                    dVar.b();
                }
                qh.b.e();
                throw th2;
            }
        } catch (wg.b e2) {
            throw e2;
        } catch (Throwable th3) {
            if (Log.isLoggable("DecodeJob", 3)) {
                LogInstrumentation.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th3);
            }
            if (this.r != EnumC0299h.ENCODE) {
                this.b.add(th3);
                v();
            }
            if (!this.E) {
                throw th3;
            }
            throw th3;
        }
    }

    <Z> v<Z> y(ug.a aVar, v<Z> vVar) {
        v<Z> vVarB;
        ug.m<Z> mVar;
        ug.c cVarB;
        ug.f dVar;
        Class<?> cls = vVar.get().getClass();
        ug.l<Z> lVarN = null;
        if (aVar != ug.a.RESOURCE_DISK_CACHE) {
            ug.m<Z> mVarS = this.a.s(cls);
            mVar = mVarS;
            vVarB = mVarS.b(this.h, vVar, this.l, this.m);
        } else {
            vVarB = vVar;
            mVar = null;
        }
        if (!vVar.equals(vVarB)) {
            vVar.a();
        }
        if (this.a.w(vVarB)) {
            lVarN = this.a.n(vVarB);
            cVarB = lVarN.b(this.o);
        } else {
            cVarB = ug.c.NONE;
        }
        ug.l lVar = lVarN;
        if (!this.n.d(!this.a.y(this.x), aVar, cVarB)) {
            return vVarB;
        }
        if (lVar == null) {
            throw new com.bumptech.glide.l.d(vVarB.get().getClass());
        }
        int i = a.c[cVarB.ordinal()];
        if (i == 1) {
            dVar = new wg.d(this.x, this.i);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarB);
            }
            dVar = new x(this.a.b(), this.x, this.i, this.l, this.m, mVar, cls, this.o);
        }
        u uVarD = u.d(vVarB);
        this.f.d(dVar, lVar, uVarD);
        return uVarD;
    }

    void z(boolean z) {
        if (this.g.d(z)) {
            A();
        }
    }
}
