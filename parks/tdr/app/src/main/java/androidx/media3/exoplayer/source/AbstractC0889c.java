package androidx.media3.exoplayer.source;

import K0.E;
import N0.C0574a;
import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositeMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0889c<T> extends AbstractC0887a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<T, b<T>> f11227h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f11228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private P0.o f11229j;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.c$a */
    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private final class a implements s, androidx.media3.exoplayer.drm.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f11230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s.a f11231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.exoplayer.drm.h.a f11232c;

        public a(T t5) {
            this.f11231b = AbstractC0889c.this.t(null);
            this.f11232c = AbstractC0889c.this.r(null);
            this.f11230a = t5;
        }

        private boolean d(int i5, r.b bVar) {
            r.b bVarC;
            if (bVar != null) {
                bVarC = AbstractC0889c.this.C(this.f11230a, bVar);
                if (bVarC == null) {
                    return false;
                }
            } else {
                bVarC = null;
            }
            int iE = AbstractC0889c.this.E(this.f11230a, i5);
            s.a aVar = this.f11231b;
            if (aVar.f11317a != iE || !N0.G.c(aVar.f11318b, bVarC)) {
                this.f11231b = AbstractC0889c.this.s(iE, bVarC);
            }
            androidx.media3.exoplayer.drm.h.a aVar2 = this.f11232c;
            if (aVar2.f10658a == iE && N0.G.c(aVar2.f10659b, bVarC)) {
                return true;
            }
            this.f11232c = AbstractC0889c.this.q(iE, bVarC);
            return true;
        }

        private Y0.j f(Y0.j jVar, r.b bVar) {
            long jD = AbstractC0889c.this.D(this.f11230a, jVar.f5281f, bVar);
            long jD2 = AbstractC0889c.this.D(this.f11230a, jVar.f5282g, bVar);
            return (jD == jVar.f5281f && jD2 == jVar.f5282g) ? jVar : new Y0.j(jVar.f5276a, jVar.f5277b, jVar.f5278c, jVar.f5279d, jVar.f5280e, jD, jD2);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void B(int i5, r.b bVar, Y0.i iVar, Y0.j jVar) {
            if (d(i5, bVar)) {
                this.f11231b.l(iVar, f(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void G(int i5, r.b bVar, Y0.i iVar, Y0.j jVar) {
            if (d(i5, bVar)) {
                this.f11231b.j(iVar, f(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void H(int i5, r.b bVar) {
            if (d(i5, bVar)) {
                this.f11232c.h();
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void I(int i5, r.b bVar, int i6) {
            if (d(i5, bVar)) {
                this.f11232c.k(i6);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void K(int i5, r.b bVar) {
            if (d(i5, bVar)) {
                this.f11232c.i();
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void L(int i5, r.b bVar, Exception exc) {
            if (d(i5, bVar)) {
                this.f11232c.l(exc);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void M(int i5, r.b bVar) {
            if (d(i5, bVar)) {
                this.f11232c.j();
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void N(int i5, r.b bVar, Y0.i iVar, Y0.j jVar, IOException iOException, boolean z4) {
            if (d(i5, bVar)) {
                this.f11231b.n(iVar, f(jVar, bVar), iOException, z4);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void j0(int i5, r.b bVar) {
            if (d(i5, bVar)) {
                this.f11232c.m();
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void k0(int i5, r.b bVar, Y0.j jVar) {
            if (d(i5, bVar)) {
                this.f11231b.h(f(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void m0(int i5, r.b bVar, Y0.i iVar, Y0.j jVar) {
            if (d(i5, bVar)) {
                this.f11231b.p(iVar, f(jVar, bVar));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.c$b */
    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f11234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.c f11235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC0889c<T>.a f11236c;

        public b(r rVar, r.c cVar, AbstractC0889c<T>.a aVar) {
            this.f11234a = rVar;
            this.f11235b = cVar;
            this.f11236c = aVar;
        }
    }

    protected AbstractC0889c() {
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void A() {
        for (b<T> bVar : this.f11227h.values()) {
            bVar.f11234a.k(bVar.f11235b);
            bVar.f11234a.b(bVar.f11236c);
            bVar.f11234a.g(bVar.f11236c);
        }
        this.f11227h.clear();
    }

    protected abstract r.b C(T t5, r.b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void F(T t5, r rVar, K0.E e5);

    protected final void G(final T t5, r rVar) {
        C0574a.a(!this.f11227h.containsKey(t5));
        r.c cVar = new r.c() { // from class: Y0.c
            @Override // androidx.media3.exoplayer.source.r.c
            public final void a(androidx.media3.exoplayer.source.r rVar2, E e5) {
                this.f5260a.F(t5, rVar2, e5);
            }
        };
        a aVar = new a(t5);
        this.f11227h.put(t5, new b<>(rVar, cVar, aVar));
        rVar.a((Handler) C0574a.e(this.f11228i), aVar);
        rVar.f((Handler) C0574a.e(this.f11228i), aVar);
        rVar.i(cVar, this.f11229j, w());
        if (x()) {
            return;
        }
        rVar.l(cVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() throws IOException {
        Iterator<b<T>> it = this.f11227h.values().iterator();
        while (it.hasNext()) {
            it.next().f11234a.n();
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void u() {
        for (b<T> bVar : this.f11227h.values()) {
            bVar.f11234a.l(bVar.f11235b);
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void v() {
        for (b<T> bVar : this.f11227h.values()) {
            bVar.f11234a.j(bVar.f11235b);
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void y(P0.o oVar) {
        this.f11229j = oVar;
        this.f11228i = N0.G.z();
    }

    protected int E(T t5, int i5) {
        return i5;
    }

    protected long D(T t5, long j5, r.b bVar) {
        return j5;
    }
}
