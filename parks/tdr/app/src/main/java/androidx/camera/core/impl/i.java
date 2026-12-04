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
import p112x.AbstractC1447h;
import p112x.Z;
import p112x.b0;
import p112x.w0;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k.a<Integer> f7469i = k.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k.a<Integer> f7470j = k.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final k.a<Range<Integer>> f7471k = k.a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<DeferrableSurface> f7472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final k f7473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f7474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f7475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<AbstractC1447h> f7476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w0 f7478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p112x.r f7479h;

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(D<?> d5, a aVar);
    }

    i(List<DeferrableSurface> list, k kVar, int i5, boolean z4, List<AbstractC1447h> list2, boolean z5, w0 w0Var, p112x.r rVar) {
        this.f7472a = list;
        this.f7473b = kVar;
        this.f7474c = i5;
        this.f7476e = Collections.unmodifiableList(list2);
        this.f7477f = z5;
        this.f7478g = w0Var;
        this.f7479h = rVar;
        this.f7475d = z4;
    }

    public static i b() {
        return new a().h();
    }

    public List<AbstractC1447h> c() {
        return this.f7476e;
    }

    public p112x.r d() {
        return this.f7479h;
    }

    public Range<Integer> e() {
        Range<Integer> range = (Range) this.f7473b.g(f7471k, x.f7566a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object objD = this.f7478g.d("CAPTURE_CONFIG_ID_KEY");
        if (objD == null) {
            return -1;
        }
        return ((Integer) objD).intValue();
    }

    public k g() {
        return this.f7473b;
    }

    public int h() {
        Integer num = (Integer) this.f7473b.g(D.f7394G, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List<DeferrableSurface> i() {
        return Collections.unmodifiableList(this.f7472a);
    }

    public w0 j() {
        return this.f7478g;
    }

    public int k() {
        return this.f7474c;
    }

    public int l() {
        Integer num = (Integer) this.f7473b.g(D.f7395H, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f7475d;
    }

    public boolean n() {
        return this.f7477f;
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DeferrableSurface> f7480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r f7481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<AbstractC1447h> f7484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7485f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b0 f7486g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p112x.r f7487h;

        public a() {
            this.f7480a = new HashSet();
            this.f7481b = s.b0();
            this.f7482c = -1;
            this.f7483d = false;
            this.f7484e = new ArrayList();
            this.f7485f = false;
            this.f7486g = b0.g();
        }

        public static a j(D<?> d5) {
            b bVarQ = d5.q(null);
            if (bVarQ != null) {
                a aVar = new a();
                bVarQ.a(d5, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + d5.u(d5.toString()));
        }

        public static a k(i iVar) {
            return new a(iVar);
        }

        public void a(Collection<AbstractC1447h> collection) {
            Iterator<AbstractC1447h> it = collection.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }

        public void b(w0 w0Var) {
            this.f7486g.f(w0Var);
        }

        public void c(AbstractC1447h abstractC1447h) {
            if (this.f7484e.contains(abstractC1447h)) {
                return;
            }
            this.f7484e.add(abstractC1447h);
        }

        public <T> void d(k.a<T> aVar, T t5) {
            this.f7481b.r(aVar, t5);
        }

        public void e(k kVar) {
            for (k.a<?> aVar : kVar.e()) {
                Object objG = this.f7481b.g(aVar, null);
                Object objA = kVar.a(aVar);
                if (objG instanceof Z) {
                    ((Z) objG).a(((Z) objA).c());
                } else {
                    if (objA instanceof Z) {
                        objA = ((Z) objA).clone();
                    }
                    this.f7481b.p(aVar, kVar.h(aVar), objA);
                }
            }
        }

        public void f(DeferrableSurface deferrableSurface) {
            this.f7480a.add(deferrableSurface);
        }

        public void g(String str, Object obj) {
            this.f7486g.i(str, obj);
        }

        public i h() {
            return new i(new ArrayList(this.f7480a), t.a0(this.f7481b), this.f7482c, this.f7483d, new ArrayList(this.f7484e), this.f7485f, w0.c(this.f7486g), this.f7487h);
        }

        public void i() {
            this.f7480a.clear();
        }

        public Range<Integer> l() {
            return (Range) this.f7481b.g(i.f7471k, x.f7566a);
        }

        public Set<DeferrableSurface> m() {
            return this.f7480a;
        }

        public int n() {
            return this.f7482c;
        }

        public void o(p112x.r rVar) {
            this.f7487h = rVar;
        }

        public void p(Range<Integer> range) {
            d(i.f7471k, range);
        }

        public void q(int i5) {
            this.f7486g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i5));
        }

        public void r(k kVar) {
            this.f7481b = s.c0(kVar);
        }

        public void s(boolean z4) {
            this.f7483d = z4;
        }

        public void t(int i5) {
            if (i5 != 0) {
                d(D.f7394G, Integer.valueOf(i5));
            }
        }

        public void u(int i5) {
            this.f7482c = i5;
        }

        public void v(boolean z4) {
            this.f7485f = z4;
        }

        public void w(int i5) {
            if (i5 != 0) {
                d(D.f7395H, Integer.valueOf(i5));
            }
        }

        private a(i iVar) {
            HashSet hashSet = new HashSet();
            this.f7480a = hashSet;
            this.f7481b = s.b0();
            this.f7482c = -1;
            this.f7483d = false;
            this.f7484e = new ArrayList();
            this.f7485f = false;
            this.f7486g = b0.g();
            hashSet.addAll(iVar.f7472a);
            this.f7481b = s.c0(iVar.f7473b);
            this.f7482c = iVar.f7474c;
            this.f7484e.addAll(iVar.c());
            this.f7485f = iVar.n();
            this.f7486g = b0.h(iVar.j());
            this.f7483d = iVar.f7475d;
        }
    }
}
