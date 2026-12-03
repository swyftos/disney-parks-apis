package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p098u.H;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.S;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p implements S, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC1447h f7615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private S.a f7617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final S f7619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    S.a f7620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f7621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LongSparseArray<H> f7622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LongSparseArray<n> f7623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<n> f7625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<n> f7626m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    class a extends AbstractC1447h {
        a() {
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, p112x.r rVar) {
            super.b(i5, rVar);
            p.this.t(rVar);
        }
    }

    public p(int i5, int i6, int i7, int i8) {
        this(m(i5, i6, i7, i8));
    }

    public static /* synthetic */ void k(p pVar, S.a aVar) {
        pVar.getClass();
        aVar.a(pVar);
    }

    public static /* synthetic */ void l(p pVar, S s5) {
        synchronized (pVar.f7614a) {
            pVar.f7616c++;
        }
        pVar.q(s5);
    }

    private static S m(int i5, int i6, int i7, int i8) {
        return new d(ImageReader.newInstance(i5, i6, i7, i8));
    }

    private void n(n nVar) {
        synchronized (this.f7614a) {
            try {
                int iIndexOf = this.f7625l.indexOf(nVar);
                if (iIndexOf >= 0) {
                    this.f7625l.remove(iIndexOf);
                    int i5 = this.f7624k;
                    if (iIndexOf <= i5) {
                        this.f7624k = i5 - 1;
                    }
                }
                this.f7626m.remove(nVar);
                if (this.f7616c > 0) {
                    q(this.f7619f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(r rVar) {
        final S.a aVar;
        Executor executor;
        synchronized (this.f7614a) {
            try {
                if (this.f7625l.size() < h()) {
                    rVar.a(this);
                    this.f7625l.add(rVar);
                    aVar = this.f7620g;
                    executor = this.f7621h;
                } else {
                    O.a("TAG", "Maximum image number reached.");
                    rVar.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: u.Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.k(this.f19945a, aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    private void r() {
        synchronized (this.f7614a) {
            try {
                for (int size = this.f7622i.size() - 1; size >= 0; size--) {
                    H hValueAt = this.f7622i.valueAt(size);
                    long jC = hValueAt.c();
                    n nVar = this.f7623j.get(jC);
                    if (nVar != null) {
                        this.f7623j.remove(jC);
                        this.f7622i.removeAt(size);
                        o(new r(nVar, hValueAt));
                    }
                }
                s();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void s() {
        synchronized (this.f7614a) {
            try {
                if (this.f7623j.size() != 0 && this.f7622i.size() != 0) {
                    long jKeyAt = this.f7623j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f7622i.keyAt(0);
                    p062m0.h.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f7623j.size() - 1; size >= 0; size--) {
                            if (this.f7623j.keyAt(size) < jKeyAt2) {
                                this.f7623j.valueAt(size).close();
                                this.f7623j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f7622i.size() - 1; size2 >= 0; size2--) {
                            if (this.f7622i.keyAt(size2) < jKeyAt) {
                                this.f7622i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.S
    public Surface a() {
        Surface surfaceA;
        synchronized (this.f7614a) {
            surfaceA = this.f7619f.a();
        }
        return surfaceA;
    }

    @Override // androidx.camera.core.e.a
    public void b(n nVar) {
        synchronized (this.f7614a) {
            n(nVar);
        }
    }

    @Override // p112x.S
    public n c() {
        synchronized (this.f7614a) {
            try {
                if (this.f7625l.isEmpty()) {
                    return null;
                }
                if (this.f7624k >= this.f7625l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < this.f7625l.size() - 1; i5++) {
                    if (!this.f7626m.contains(this.f7625l.get(i5))) {
                        arrayList.add(this.f7625l.get(i5));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).close();
                }
                int size = this.f7625l.size();
                List<n> list = this.f7625l;
                this.f7624k = size;
                n nVar = list.get(size - 1);
                this.f7626m.add(nVar);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.S
    public void close() {
        synchronized (this.f7614a) {
            try {
                if (this.f7618e) {
                    return;
                }
                Iterator it = new ArrayList(this.f7625l).iterator();
                while (it.hasNext()) {
                    ((n) it.next()).close();
                }
                this.f7625l.clear();
                this.f7619f.close();
                this.f7618e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.S
    public int d() {
        int iD;
        synchronized (this.f7614a) {
            iD = this.f7619f.d();
        }
        return iD;
    }

    @Override // p112x.S
    public void e() {
        synchronized (this.f7614a) {
            this.f7619f.e();
            this.f7620g = null;
            this.f7621h = null;
            this.f7616c = 0;
        }
    }

    @Override // p112x.S
    public void f(S.a aVar, Executor executor) {
        synchronized (this.f7614a) {
            this.f7620g = (S.a) p062m0.h.g(aVar);
            this.f7621h = (Executor) p062m0.h.g(executor);
            this.f7619f.f(this.f7617d, executor);
        }
    }

    @Override // p112x.S
    public int g() {
        int iG;
        synchronized (this.f7614a) {
            iG = this.f7619f.g();
        }
        return iG;
    }

    @Override // p112x.S
    public int h() {
        int iH;
        synchronized (this.f7614a) {
            iH = this.f7619f.h();
        }
        return iH;
    }

    @Override // p112x.S
    public n i() {
        synchronized (this.f7614a) {
            try {
                if (this.f7625l.isEmpty()) {
                    return null;
                }
                if (this.f7624k >= this.f7625l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<n> list = this.f7625l;
                int i5 = this.f7624k;
                this.f7624k = i5 + 1;
                n nVar = list.get(i5);
                this.f7626m.add(nVar);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.S
    public int j() {
        int iJ;
        synchronized (this.f7614a) {
            iJ = this.f7619f.j();
        }
        return iJ;
    }

    public AbstractC1447h p() {
        return this.f7615b;
    }

    void q(S s5) {
        n nVarI;
        synchronized (this.f7614a) {
            try {
                if (this.f7618e) {
                    return;
                }
                int size = this.f7623j.size() + this.f7625l.size();
                if (size >= s5.h()) {
                    O.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        nVarI = s5.i();
                        if (nVarI != null) {
                            this.f7616c--;
                            size++;
                            this.f7623j.put(nVarI.J0().c(), nVarI);
                            r();
                        }
                    } catch (IllegalStateException e5) {
                        O.b("MetadataImageReader", "Failed to acquire next image.", e5);
                        nVarI = null;
                    }
                    if (nVarI == null || this.f7616c <= 0) {
                        break;
                    }
                } while (size < s5.h());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void t(p112x.r rVar) {
        synchronized (this.f7614a) {
            try {
                if (this.f7618e) {
                    return;
                }
                this.f7622i.put(rVar.c(), new B.b(rVar));
                r();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    p(S s5) {
        this.f7614a = new Object();
        this.f7615b = new a();
        this.f7616c = 0;
        this.f7617d = new S.a() { // from class: u.P
            @Override // x.S.a
            public final void a(S s6) {
                p.l(this.f19944a, s6);
            }
        };
        this.f7618e = false;
        this.f7622i = new LongSparseArray<>();
        this.f7623j = new LongSparseArray<>();
        this.f7626m = new ArrayList();
        this.f7619f = s5;
        this.f7624k = 0;
        this.f7625l = new ArrayList(h());
    }
}
