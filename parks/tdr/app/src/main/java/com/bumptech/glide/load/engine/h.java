package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeJob.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class h<R> implements com.bumptech.glide.load.engine.f.a, Runnable, Comparable<h<?>>, S3.a.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p116x3.a f15719A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private com.bumptech.glide.load.data.d<?> f15720B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.f f15721C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f15722D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private volatile boolean f15723E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f15724F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f15728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p062m0.e<h<?>> f15729e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.bumptech.glide.e f15732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p116x3.e f15733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.h f15734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private m f15735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p126z3.a f15738n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p116x3.h f15739o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b<R> f15740p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15741q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private EnumC0157h f15742r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g f15743s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f15744t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f15745u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f15746v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Thread f15747w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p116x3.e f15748x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p116x3.e f15749y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f15750z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.g<R> f15725a = new com.bumptech.glide.load.engine.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f15726b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S3.c f15727c = S3.c.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d<?> f15730f = new d<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f15731g = new f();

    /* JADX INFO: compiled from: DecodeJob.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f15752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f15753c;

        static {
            int[] iArr = new int[p116x3.c.values().length];
            f15753c = iArr;
            try {
                iArr[p116x3.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15753c[p116x3.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0157h.values().length];
            f15752b = iArr2;
            try {
                iArr2[EnumC0157h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15752b[EnumC0157h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15752b[EnumC0157h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15752b[EnumC0157h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15752b[EnumC0157h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f15751a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15751a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15751a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface b<R> {
        void a(h<?> hVar);

        void b(GlideException glideException);

        void c(p126z3.c<R> cVar, p116x3.a aVar, boolean z4);
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private final class c<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p116x3.a f15754a;

        c(p116x3.a aVar) {
            this.f15754a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.i.a
        public p126z3.c<Z> a(p126z3.c<Z> cVar) {
            return h.this.C(this.f15754a, cVar);
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p116x3.e f15756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p116x3.k<Z> f15757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r<Z> f15758c;

        d() {
        }

        void a() {
            this.f15756a = null;
            this.f15757b = null;
            this.f15758c = null;
        }

        void b(e eVar, p116x3.h hVar) {
            S3.b.a("DecodeJob.encode");
            try {
                eVar.a().b(this.f15756a, new com.bumptech.glide.load.engine.e(this.f15757b, this.f15758c, hVar));
            } finally {
                this.f15758c.h();
                S3.b.e();
            }
        }

        boolean c() {
            return this.f15758c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(p116x3.e eVar, p116x3.k<X> kVar, r<X> rVar) {
            this.f15756a = eVar;
            this.f15757b = kVar;
            this.f15758c = rVar;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface e {
        B3.a a();
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f15761c;

        f() {
        }

        private boolean a(boolean z4) {
            return (this.f15761c || z4 || this.f15760b) && this.f15759a;
        }

        synchronized boolean b() {
            this.f15760b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f15761c = true;
            return a(false);
        }

        synchronized boolean d(boolean z4) {
            this.f15759a = true;
            return a(z4);
        }

        synchronized void e() {
            this.f15760b = false;
            this.f15759a = false;
            this.f15761c = false;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DecodeJob.java */
    private enum EnumC0157h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, p062m0.e<h<?>> eVar2) {
        this.f15728d = eVar;
        this.f15729e = eVar2;
    }

    private void E() {
        this.f15731g.e();
        this.f15730f.a();
        this.f15725a.a();
        this.f15722D = false;
        this.f15732h = null;
        this.f15733i = null;
        this.f15739o = null;
        this.f15734j = null;
        this.f15735k = null;
        this.f15740p = null;
        this.f15742r = null;
        this.f15721C = null;
        this.f15747w = null;
        this.f15748x = null;
        this.f15750z = null;
        this.f15719A = null;
        this.f15720B = null;
        this.f15744t = 0L;
        this.f15723E = false;
        this.f15746v = null;
        this.f15726b.clear();
        this.f15729e.a(this);
    }

    private void G(g gVar) {
        this.f15743s = gVar;
        this.f15740p.a(this);
    }

    private void H() {
        this.f15747w = Thread.currentThread();
        this.f15744t = R3.g.b();
        boolean zD = false;
        while (!this.f15723E && this.f15721C != null && !(zD = this.f15721C.d())) {
            this.f15742r = p(this.f15742r);
            this.f15721C = o();
            if (this.f15742r == EnumC0157h.SOURCE) {
                G(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f15742r == EnumC0157h.FINISHED || this.f15723E) && !zD) {
            x();
        }
    }

    private <Data, ResourceType> p126z3.c<R> J(Data data, p116x3.a aVar, q<Data, ResourceType, R> qVar) throws GlideException {
        p116x3.h hVarQ = q(aVar);
        com.bumptech.glide.load.data.e<Data> eVarL = this.f15732h.i().l(data);
        try {
            return qVar.a(eVarL, hVarQ, this.f15736l, this.f15737m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void K() {
        int i5 = a.f15751a[this.f15743s.ordinal()];
        if (i5 == 1) {
            this.f15742r = p(EnumC0157h.INITIALIZE);
            this.f15721C = o();
            H();
        } else if (i5 == 2) {
            H();
        } else {
            if (i5 == 3) {
                n();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f15743s);
        }
    }

    private void L() {
        Throwable th;
        this.f15727c.c();
        if (!this.f15722D) {
            this.f15722D = true;
            return;
        }
        if (this.f15726b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f15726b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private <Data> p126z3.c<R> l(com.bumptech.glide.load.data.d<?> dVar, Data data, p116x3.a aVar) throws GlideException {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = R3.g.b();
            p126z3.c<R> cVarM = m(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                t("Decoded result " + cVarM, jB);
            }
            return cVarM;
        } finally {
            dVar.b();
        }
    }

    private <Data> p126z3.c<R> m(Data data, p116x3.a aVar) throws GlideException {
        return J(data, aVar, this.f15725a.h(data.getClass()));
    }

    private void n() {
        p126z3.c<R> cVarL;
        if (Log.isLoggable("DecodeJob", 2)) {
            u("Retrieved data", this.f15744t, "data: " + this.f15750z + ", cache key: " + this.f15748x + ", fetcher: " + this.f15720B);
        }
        try {
            cVarL = l(this.f15720B, this.f15750z, this.f15719A);
        } catch (GlideException e5) {
            e5.i(this.f15749y, this.f15719A);
            this.f15726b.add(e5);
            cVarL = null;
        }
        if (cVarL != null) {
            w(cVarL, this.f15719A, this.f15724F);
        } else {
            H();
        }
    }

    private com.bumptech.glide.load.engine.f o() {
        int i5 = a.f15752b[this.f15742r.ordinal()];
        if (i5 == 1) {
            return new s(this.f15725a, this);
        }
        if (i5 == 2) {
            return new com.bumptech.glide.load.engine.c(this.f15725a, this);
        }
        if (i5 == 3) {
            return new v(this.f15725a, this);
        }
        if (i5 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f15742r);
    }

    private EnumC0157h p(EnumC0157h enumC0157h) {
        int i5 = a.f15752b[enumC0157h.ordinal()];
        if (i5 == 1) {
            return this.f15738n.a() ? EnumC0157h.DATA_CACHE : p(EnumC0157h.DATA_CACHE);
        }
        if (i5 == 2) {
            return this.f15745u ? EnumC0157h.FINISHED : EnumC0157h.SOURCE;
        }
        if (i5 == 3 || i5 == 4) {
            return EnumC0157h.FINISHED;
        }
        if (i5 == 5) {
            return this.f15738n.b() ? EnumC0157h.RESOURCE_CACHE : p(EnumC0157h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0157h);
    }

    private p116x3.h q(p116x3.a aVar) {
        p116x3.h hVar = this.f15739o;
        boolean z4 = aVar == p116x3.a.RESOURCE_DISK_CACHE || this.f15725a.x();
        p116x3.g<Boolean> gVar = com.bumptech.glide.load.resource.bitmap.m.f15948j;
        Boolean bool = (Boolean) hVar.c(gVar);
        if (bool != null && (!bool.booleanValue() || z4)) {
            return hVar;
        }
        p116x3.h hVar2 = new p116x3.h();
        hVar2.d(this.f15739o);
        hVar2.f(gVar, Boolean.valueOf(z4));
        return hVar2;
    }

    private int r() {
        return this.f15734j.ordinal();
    }

    private void t(String str, long j5) {
        u(str, j5, null);
    }

    private void u(String str, long j5, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(R3.g.a(j5));
        sb.append(", load key: ");
        sb.append(this.f15735k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    private void v(p126z3.c<R> cVar, p116x3.a aVar, boolean z4) {
        L();
        this.f15740p.c(cVar, aVar, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void w(p126z3.c<R> cVar, p116x3.a aVar, boolean z4) {
        r rVar;
        S3.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (cVar instanceof p126z3.b) {
                ((p126z3.b) cVar).a();
            }
            if (this.f15730f.c()) {
                cVar = r.e(cVar);
                rVar = cVar;
            } else {
                rVar = 0;
            }
            v(cVar, aVar, z4);
            this.f15742r = EnumC0157h.ENCODE;
            try {
                if (this.f15730f.c()) {
                    this.f15730f.b(this.f15728d, this.f15739o);
                }
                if (rVar != 0) {
                    rVar.h();
                }
                y();
                S3.b.e();
            } catch (Throwable th) {
                if (rVar != 0) {
                    rVar.h();
                }
                throw th;
            }
        } catch (Throwable th2) {
            S3.b.e();
            throw th2;
        }
    }

    private void x() {
        L();
        this.f15740p.b(new GlideException("Failed to load resource", new ArrayList(this.f15726b)));
        z();
    }

    private void y() {
        if (this.f15731g.b()) {
            E();
        }
    }

    private void z() {
        if (this.f15731g.c()) {
            E();
        }
    }

    <Z> p126z3.c<Z> C(p116x3.a aVar, p126z3.c<Z> cVar) {
        p126z3.c<Z> cVarA;
        p116x3.l<Z> lVar;
        p116x3.c cVarA2;
        p116x3.e dVar;
        Class<?> cls = cVar.get().getClass();
        p116x3.k<Z> kVarN = null;
        if (aVar != p116x3.a.RESOURCE_DISK_CACHE) {
            p116x3.l<Z> lVarS = this.f15725a.s(cls);
            lVar = lVarS;
            cVarA = lVarS.a(this.f15732h, cVar, this.f15736l, this.f15737m);
        } else {
            cVarA = cVar;
            lVar = null;
        }
        if (!cVar.equals(cVarA)) {
            cVar.b();
        }
        if (this.f15725a.w(cVarA)) {
            kVarN = this.f15725a.n(cVarA);
            cVarA2 = kVarN.a(this.f15739o);
        } else {
            cVarA2 = p116x3.c.NONE;
        }
        p116x3.k kVar = kVarN;
        if (!this.f15738n.d(!this.f15725a.y(this.f15748x), aVar, cVarA2)) {
            return cVarA;
        }
        if (kVar == null) {
            throw new Registry.NoResultEncoderAvailableException(cVarA.get().getClass());
        }
        int i5 = a.f15753c[cVarA2.ordinal()];
        if (i5 == 1) {
            dVar = new com.bumptech.glide.load.engine.d(this.f15748x, this.f15733i);
        } else {
            if (i5 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarA2);
            }
            dVar = new t(this.f15725a.b(), this.f15748x, this.f15733i, this.f15736l, this.f15737m, lVar, cls, this.f15739o);
        }
        r rVarE = r.e(cVarA);
        this.f15730f.d(dVar, kVar, rVarE);
        return rVarE;
    }

    void D(boolean z4) {
        if (this.f15731g.d(z4)) {
            E();
        }
    }

    boolean N() {
        EnumC0157h enumC0157hP = p(EnumC0157h.INITIALIZE);
        return enumC0157hP == EnumC0157h.RESOURCE_CACHE || enumC0157hP == EnumC0157h.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(p116x3.e eVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, p116x3.a aVar, p116x3.e eVar2) {
        this.f15748x = eVar;
        this.f15750z = obj;
        this.f15720B = dVar;
        this.f15719A = aVar;
        this.f15749y = eVar2;
        this.f15724F = eVar != this.f15725a.c().get(0);
        if (Thread.currentThread() != this.f15747w) {
            G(g.DECODE_DATA);
            return;
        }
        S3.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            n();
        } finally {
            S3.b.e();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(p116x3.e eVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, p116x3.a aVar) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.j(eVar, aVar, dVar.a());
        this.f15726b.add(glideException);
        if (Thread.currentThread() != this.f15747w) {
            G(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            H();
        }
    }

    @Override // S3.a.f
    public S3.c g() {
        return this.f15727c;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void i() {
        G(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public void j() {
        this.f15723E = true;
        com.bumptech.glide.load.engine.f fVar = this.f15721C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compareTo(h<?> hVar) {
        int iR = r() - hVar.r();
        return iR == 0 ? this.f15741q - hVar.f15741q : iR;
    }

    @Override // java.lang.Runnable
    public void run() {
        S3.b.c("DecodeJob#run(reason=%s, model=%s)", this.f15743s, this.f15746v);
        com.bumptech.glide.load.data.d<?> dVar = this.f15720B;
        try {
            try {
                if (this.f15723E) {
                    x();
                    if (dVar != null) {
                        dVar.b();
                    }
                    S3.b.e();
                    return;
                }
                K();
                if (dVar != null) {
                    dVar.b();
                }
                S3.b.e();
            } catch (Throwable th) {
                if (dVar != null) {
                    dVar.b();
                }
                S3.b.e();
                throw th;
            }
        } catch (com.bumptech.glide.load.engine.b e5) {
            throw e5;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f15723E + ", stage: " + this.f15742r, th2);
            }
            if (this.f15742r != EnumC0157h.ENCODE) {
                this.f15726b.add(th2);
                x();
            }
            if (!this.f15723E) {
                throw th2;
            }
            throw th2;
        }
    }

    h<R> s(com.bumptech.glide.e eVar, Object obj, m mVar, p116x3.e eVar2, int i5, int i6, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p126z3.a aVar, Map<Class<?>, p116x3.l<?>> map, boolean z4, boolean z5, boolean z6, p116x3.h hVar2, b<R> bVar, int i7) {
        this.f15725a.v(eVar, obj, eVar2, i5, i6, aVar, cls, cls2, hVar, hVar2, map, z4, z5, this.f15728d);
        this.f15732h = eVar;
        this.f15733i = eVar2;
        this.f15734j = hVar;
        this.f15735k = mVar;
        this.f15736l = i5;
        this.f15737m = i6;
        this.f15738n = aVar;
        this.f15745u = z6;
        this.f15739o = hVar2;
        this.f15740p = bVar;
        this.f15741q = i7;
        this.f15743s = g.INITIALIZE;
        this.f15746v = obj;
        return this;
    }
}
