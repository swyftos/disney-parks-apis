package androidx.media3.exoplayer.source;

import J0.E;
import M0.C1466a;
import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositeMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2362c<T> extends AbstractC2360a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<T, b<T>> f20579h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f20580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O0.o f20581j;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.c$a */
    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private final class a implements s, androidx.media3.exoplayer.drm.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f20582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s.a f20583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.exoplayer.drm.h.a f20584c;

        public a(T t10) {
            this.f20583b = AbstractC2362c.this.t(null);
            this.f20584c = AbstractC2362c.this.r(null);
            this.f20582a = t10;
        }

        private boolean c(int i10, r.b bVar) {
            r.b bVarC;
            if (bVar != null) {
                bVarC = AbstractC2362c.this.C(this.f20582a, bVar);
                if (bVarC == null) {
                    return false;
                }
            } else {
                bVarC = null;
            }
            int iE = AbstractC2362c.this.E(this.f20582a, i10);
            s.a aVar = this.f20583b;
            if (aVar.f20669a != iE || !M0.G.c(aVar.f20670b, bVarC)) {
                this.f20583b = AbstractC2362c.this.s(iE, bVarC);
            }
            androidx.media3.exoplayer.drm.h.a aVar2 = this.f20584c;
            if (aVar2.f20010a == iE && M0.G.c(aVar2.f20011b, bVarC)) {
                return true;
            }
            this.f20584c = AbstractC2362c.this.q(iE, bVarC);
            return true;
        }

        private X0.j e(X0.j jVar, r.b bVar) {
            long jD = AbstractC2362c.this.D(this.f20582a, jVar.f13038f, bVar);
            long jD2 = AbstractC2362c.this.D(this.f20582a, jVar.f13039g, bVar);
            return (jD == jVar.f13038f && jD2 == jVar.f13039g) ? jVar : new X0.j(jVar.f13033a, jVar.f13034b, jVar.f13035c, jVar.f13036d, jVar.f13037e, jD, jD2);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void A(int i10, r.b bVar, X0.i iVar, X0.j jVar) {
            if (c(i10, bVar)) {
                this.f20583b.p(iVar, e(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void C(int i10, r.b bVar, X0.i iVar, X0.j jVar, IOException iOException, boolean z10) {
            if (c(i10, bVar)) {
                this.f20583b.n(iVar, e(jVar, bVar), iOException, z10);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void G(int i10, r.b bVar) {
            if (c(i10, bVar)) {
                this.f20584c.h();
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void H(int i10, r.b bVar, X0.i iVar, X0.j jVar) {
            if (c(i10, bVar)) {
                this.f20583b.j(iVar, e(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void I(int i10, r.b bVar, int i11) {
            if (c(i10, bVar)) {
                this.f20584c.k(i11);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void L(int i10, r.b bVar) {
            if (c(i10, bVar)) {
                this.f20584c.i();
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void M(int i10, r.b bVar, Exception exc) {
            if (c(i10, bVar)) {
                this.f20584c.l(exc);
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void N(int i10, r.b bVar, X0.j jVar) {
            if (c(i10, bVar)) {
                this.f20583b.h(e(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void O(int i10, r.b bVar) {
            if (c(i10, bVar)) {
                this.f20584c.j();
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void j0(int i10, r.b bVar, X0.i iVar, X0.j jVar) {
            if (c(i10, bVar)) {
                this.f20583b.l(iVar, e(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void n0(int i10, r.b bVar) {
            if (c(i10, bVar)) {
                this.f20584c.m();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.c$b */
    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f20586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.c f20587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC2362c<T>.a f20588c;

        public b(r rVar, r.c cVar, AbstractC2362c<T>.a aVar) {
            this.f20586a = rVar;
            this.f20587b = cVar;
            this.f20588c = aVar;
        }
    }

    protected AbstractC2362c() {
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void A() {
        for (b<T> bVar : this.f20579h.values()) {
            bVar.f20586a.k(bVar.f20587b);
            bVar.f20586a.b(bVar.f20588c);
            bVar.f20586a.f(bVar.f20588c);
        }
        this.f20579h.clear();
    }

    protected abstract r.b C(T t10, r.b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void F(T t10, r rVar, J0.E e10);

    protected final void G(final T t10, r rVar) {
        C1466a.a(!this.f20579h.containsKey(t10));
        r.c cVar = new r.c() { // from class: X0.c
            @Override // androidx.media3.exoplayer.source.r.c
            public final void a(androidx.media3.exoplayer.source.r rVar2, E e10) {
                this.f13017a.F(t10, rVar2, e10);
            }
        };
        a aVar = new a(t10);
        this.f20579h.put(t10, new b<>(rVar, cVar, aVar));
        rVar.a((Handler) C1466a.e(this.f20580i), aVar);
        rVar.e((Handler) C1466a.e(this.f20580i), aVar);
        rVar.d(cVar, this.f20581j, w());
        if (x()) {
            return;
        }
        rVar.l(cVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() throws IOException {
        Iterator<b<T>> it = this.f20579h.values().iterator();
        while (it.hasNext()) {
            it.next().f20586a.n();
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void u() {
        for (b<T> bVar : this.f20579h.values()) {
            bVar.f20586a.l(bVar.f20587b);
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void v() {
        for (b<T> bVar : this.f20579h.values()) {
            bVar.f20586a.i(bVar.f20587b);
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void y(O0.o oVar) {
        this.f20581j = oVar;
        this.f20580i = M0.G.z();
    }

    protected int E(T t10, int i10) {
        return i10;
    }

    protected long D(T t10, long j10, r.b bVar) {
        return j10;
    }
}
