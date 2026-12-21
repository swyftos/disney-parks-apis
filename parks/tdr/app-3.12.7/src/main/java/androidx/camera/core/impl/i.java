package androidx.camera.core.impl;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p300x.AbstractC5660h;
import p300x.Z;
import p300x.b0;
import p300x.w0;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k.a<Integer> f16821i = k.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k.a<Integer> f16822j = k.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final k.a<Range<Integer>> f16823k = k.a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<DeferrableSurface> f16824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final k f16825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f16826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f16827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<AbstractC5660h> f16828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f16829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w0 f16830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p300x.r f16831h;

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(D<?> d10, a aVar);
    }

    i(List<DeferrableSurface> list, k kVar, int i10, boolean z10, List<AbstractC5660h> list2, boolean z11, w0 w0Var, p300x.r rVar) {
        this.f16824a = list;
        this.f16825b = kVar;
        this.f16826c = i10;
        this.f16828e = Collections.unmodifiableList(list2);
        this.f16829f = z11;
        this.f16830g = w0Var;
        this.f16831h = rVar;
        this.f16827d = z10;
    }

    public static i b() {
        return new a().h();
    }

    public List<AbstractC5660h> c() {
        return this.f16828e;
    }

    public p300x.r d() {
        return this.f16831h;
    }

    public Range<Integer> e() {
        Range<Integer> range = (Range) this.f16825b.g(f16823k, x.f16918a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object objD = this.f16830g.d("CAPTURE_CONFIG_ID_KEY");
        if (objD == null) {
            return -1;
        }
        return ((Integer) objD).intValue();
    }

    public k g() {
        return this.f16825b;
    }

    public int h() {
        Integer num = (Integer) this.f16825b.g(D.f16746G, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List<DeferrableSurface> i() {
        return Collections.unmodifiableList(this.f16824a);
    }

    public w0 j() {
        return this.f16830g;
    }

    public int k() {
        return this.f16826c;
    }

    public int l() {
        Integer num = (Integer) this.f16825b.g(D.f16747H, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f16827d;
    }

    public boolean n() {
        return this.f16829f;
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DeferrableSurface> f16832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r f16833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<AbstractC5660h> f16836e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16837f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b0 f16838g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p300x.r f16839h;

        public a() {
            this.f16832a = new HashSet();
            this.f16833b = s.b0();
            this.f16834c = -1;
            this.f16835d = false;
            this.f16836e = new ArrayList();
            this.f16837f = false;
            this.f16838g = b0.g();
        }

        public static a j(D<?> d10) {
            b bVarQ = d10.q(null);
            if (bVarQ != null) {
                a aVar = new a();
                bVarQ.a(d10, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + d10.u(d10.toString()));
        }

        public static a k(i iVar) {
            return new a(iVar);
        }

        public void a(Collection<AbstractC5660h> collection) {
            Iterator<AbstractC5660h> it = collection.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }

        public void b(w0 w0Var) {
            this.f16838g.f(w0Var);
        }

        public void c(AbstractC5660h abstractC5660h) {
            if (this.f16836e.contains(abstractC5660h)) {
                return;
            }
            this.f16836e.add(abstractC5660h);
        }

        public <T> void d(k.a<T> aVar, T t10) {
            this.f16833b.r(aVar, t10);
        }

        public void e(k kVar) {
            for (k.a<?> aVar : kVar.e()) {
                Object objG = this.f16833b.g(aVar, null);
                Object objA = kVar.a(aVar);
                if (objG instanceof Z) {
                    ((Z) objG).a(((Z) objA).c());
                } else {
                    if (objA instanceof Z) {
                        objA = ((Z) objA).clone();
                    }
                    this.f16833b.p(aVar, kVar.h(aVar), objA);
                }
            }
        }

        public void f(DeferrableSurface deferrableSurface) {
            this.f16832a.add(deferrableSurface);
        }

        public void g(String str, Object obj) {
            this.f16838g.i(str, obj);
        }

        public i h() {
            return new i(new ArrayList(this.f16832a), t.a0(this.f16833b), this.f16834c, this.f16835d, new ArrayList(this.f16836e), this.f16837f, w0.c(this.f16838g), this.f16839h);
        }

        public void i() {
            this.f16832a.clear();
        }

        public Range<Integer> l() {
            return (Range) this.f16833b.g(i.f16823k, x.f16918a);
        }

        public Set<DeferrableSurface> m() {
            return this.f16832a;
        }

        public int n() {
            return this.f16834c;
        }

        public void o(p300x.r rVar) {
            this.f16839h = rVar;
        }

        public void p(Range<Integer> range) {
            d(i.f16823k, range);
        }

        public void q(int i10) {
            this.f16838g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        public void r(k kVar) {
            this.f16833b = s.c0(kVar);
        }

        public void s(boolean z10) {
            this.f16835d = z10;
        }

        public void t(int i10) {
            if (i10 != 0) {
                d(D.f16746G, Integer.valueOf(i10));
            }
        }

        public void u(int i10) {
            this.f16834c = i10;
        }

        public void v(boolean z10) {
            this.f16837f = z10;
        }

        public void w(int i10) {
            if (i10 != 0) {
                d(D.f16747H, Integer.valueOf(i10));
            }
        }

        private a(i iVar) {
            HashSet hashSet = new HashSet();
            this.f16832a = hashSet;
            this.f16833b = s.b0();
            this.f16834c = -1;
            this.f16835d = false;
            this.f16836e = new ArrayList();
            this.f16837f = false;
            this.f16838g = b0.g();
            hashSet.addAll(iVar.f16824a);
            this.f16833b = s.c0(iVar.f16825b);
            this.f16834c = iVar.f16826c;
            this.f16836e.addAll(iVar.c());
            this.f16837f = iVar.n();
            this.f16838g = b0.h(iVar.j());
            this.f16835d = iVar.f16827d;
        }
    }
}
