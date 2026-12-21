package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p261u.H;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.S;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p implements S, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC5660h f16967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private S.a f16969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final S f16971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    S.a f16972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f16973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LongSparseArray<H> f16974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LongSparseArray<n> f16975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16976k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<n> f16977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<n> f16978m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    class a extends AbstractC5660h {
        a() {
        }

        @Override // p300x.AbstractC5660h
        public void b(int i10, p300x.r rVar) {
            super.b(i10, rVar);
            p.this.t(rVar);
        }
    }

    public p(int i10, int i11, int i12, int i13) {
        this(m(i10, i11, i12, i13));
    }

    public static /* synthetic */ void k(p pVar, S.a aVar) {
        pVar.getClass();
        aVar.a(pVar);
    }

    public static /* synthetic */ void l(p pVar, S s10) {
        synchronized (pVar.f16966a) {
            pVar.f16968c++;
        }
        pVar.q(s10);
    }

    private static S m(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void n(n nVar) {
        synchronized (this.f16966a) {
            try {
                int iIndexOf = this.f16977l.indexOf(nVar);
                if (iIndexOf >= 0) {
                    this.f16977l.remove(iIndexOf);
                    int i10 = this.f16976k;
                    if (iIndexOf <= i10) {
                        this.f16976k = i10 - 1;
                    }
                }
                this.f16978m.remove(nVar);
                if (this.f16968c > 0) {
                    q(this.f16971f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(r rVar) {
        final S.a aVar;
        Executor executor;
        synchronized (this.f16966a) {
            try {
                if (this.f16977l.size() < h()) {
                    rVar.a(this);
                    this.f16977l.add(rVar);
                    aVar = this.f16972g;
                    executor = this.f16973h;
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
                        p.k(this.f54626a, aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    private void r() {
        synchronized (this.f16966a) {
            try {
                for (int size = this.f16974i.size() - 1; size >= 0; size--) {
                    H hValueAt = this.f16974i.valueAt(size);
                    long jC = hValueAt.c();
                    n nVar = this.f16975j.get(jC);
                    if (nVar != null) {
                        this.f16975j.remove(jC);
                        this.f16974i.removeAt(size);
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
        synchronized (this.f16966a) {
            try {
                if (this.f16975j.size() != 0 && this.f16974i.size() != 0) {
                    long jKeyAt = this.f16975j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f16974i.keyAt(0);
                    p146l0.h.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f16975j.size() - 1; size >= 0; size--) {
                            if (this.f16975j.keyAt(size) < jKeyAt2) {
                                this.f16975j.valueAt(size).close();
                                this.f16975j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f16974i.size() - 1; size2 >= 0; size2--) {
                            if (this.f16974i.keyAt(size2) < jKeyAt) {
                                this.f16974i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.S
    public Surface a() {
        Surface surfaceA;
        synchronized (this.f16966a) {
            surfaceA = this.f16971f.a();
        }
        return surfaceA;
    }

    @Override // androidx.camera.core.e.a
    public void b(n nVar) {
        synchronized (this.f16966a) {
            n(nVar);
        }
    }

    @Override // p300x.S
    public n c() {
        synchronized (this.f16966a) {
            try {
                if (this.f16977l.isEmpty()) {
                    return null;
                }
                if (this.f16976k >= this.f16977l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f16977l.size() - 1; i10++) {
                    if (!this.f16978m.contains(this.f16977l.get(i10))) {
                        arrayList.add(this.f16977l.get(i10));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).close();
                }
                int size = this.f16977l.size();
                List<n> list = this.f16977l;
                this.f16976k = size;
                n nVar = list.get(size - 1);
                this.f16978m.add(nVar);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.S
    public void close() {
        synchronized (this.f16966a) {
            try {
                if (this.f16970e) {
                    return;
                }
                Iterator it = new ArrayList(this.f16977l).iterator();
                while (it.hasNext()) {
                    ((n) it.next()).close();
                }
                this.f16977l.clear();
                this.f16971f.close();
                this.f16970e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.S
    public int d() {
        int iD;
        synchronized (this.f16966a) {
            iD = this.f16971f.d();
        }
        return iD;
    }

    @Override // p300x.S
    public void e() {
        synchronized (this.f16966a) {
            this.f16971f.e();
            this.f16972g = null;
            this.f16973h = null;
            this.f16968c = 0;
        }
    }

    @Override // p300x.S
    public void f(S.a aVar, Executor executor) {
        synchronized (this.f16966a) {
            this.f16972g = (S.a) p146l0.h.g(aVar);
            this.f16973h = (Executor) p146l0.h.g(executor);
            this.f16971f.f(this.f16969d, executor);
        }
    }

    @Override // p300x.S
    public int g() {
        int iG;
        synchronized (this.f16966a) {
            iG = this.f16971f.g();
        }
        return iG;
    }

    @Override // p300x.S
    public int h() {
        int iH;
        synchronized (this.f16966a) {
            iH = this.f16971f.h();
        }
        return iH;
    }

    @Override // p300x.S
    public n i() {
        synchronized (this.f16966a) {
            try {
                if (this.f16977l.isEmpty()) {
                    return null;
                }
                if (this.f16976k >= this.f16977l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<n> list = this.f16977l;
                int i10 = this.f16976k;
                this.f16976k = i10 + 1;
                n nVar = list.get(i10);
                this.f16978m.add(nVar);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.S
    public int j() {
        int iJ;
        synchronized (this.f16966a) {
            iJ = this.f16971f.j();
        }
        return iJ;
    }

    public AbstractC5660h p() {
        return this.f16967b;
    }

    void q(S s10) {
        n nVarI;
        synchronized (this.f16966a) {
            try {
                if (this.f16970e) {
                    return;
                }
                int size = this.f16975j.size() + this.f16977l.size();
                if (size >= s10.h()) {
                    O.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        nVarI = s10.i();
                        if (nVarI != null) {
                            this.f16968c--;
                            size++;
                            this.f16975j.put(nVarI.K0().c(), nVarI);
                            r();
                        }
                    } catch (IllegalStateException e10) {
                        O.b("MetadataImageReader", "Failed to acquire next image.", e10);
                        nVarI = null;
                    }
                    if (nVarI == null || this.f16968c <= 0) {
                        break;
                    }
                } while (size < s10.h());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void t(p300x.r rVar) {
        synchronized (this.f16966a) {
            try {
                if (this.f16970e) {
                    return;
                }
                this.f16974i.put(rVar.c(), new B.b(rVar));
                r();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    p(S s10) {
        this.f16966a = new Object();
        this.f16967b = new a();
        this.f16968c = 0;
        this.f16969d = new S.a() { // from class: u.P
            @Override // x.S.a
            public final void a(S s11) {
                p.l(this.f54625a, s11);
            }
        };
        this.f16970e = false;
        this.f16974i = new LongSparseArray<>();
        this.f16975j = new LongSparseArray<>();
        this.f16978m = new ArrayList();
        this.f16971f = s10;
        this.f16976k = 0;
        this.f16977l = new ArrayList(h());
    }
}
