package h7;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import com.google.common.collect.v0;
import e6.m0;
import h6.q0;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n implements e6.l0.b {
    private static final Executor D = new Executor() { // from class: h7.m
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            n.a(runnable);
        }
    };
    private boolean A;
    private int B;
    private int C;
    private final Context a;
    private final e6.l0.a b;
    private final SparseArray<d> c;
    private final boolean d;
    private final l0 e;
    private final l0.b f;
    private final h6.g g;
    private final CopyOnWriteArraySet<e> h;
    private final long i;
    private final v j;
    private h6.k0<h> k;
    private androidx.media3.common.a l;
    private e6.i0 m;
    private v0<Object> n;
    private h6.p o;
    private e6.l0 p;
    private t q;
    private boolean r;
    private boolean s;
    private long t;
    private int u;
    private Pair<Surface, h6.e0> v;
    private int w;
    private int x;
    private long y;
    private long z;

    class a implements l0.b {
        a() {
        }

        @Override // h7.l0.b
        public void a() {
            ((e6.l0) com.google.common.base.s.s(n.this.p)).h(-2L);
        }

        @Override // h7.l0.b
        public void b(long j) {
            ((e6.l0) com.google.common.base.s.s(n.this.p)).h(j);
        }
    }

    public static final class b {
        private final Context a;
        private final u b;
        private e6.l0.a c;
        private boolean d;
        private boolean f;
        private boolean g;
        private long h = 15000;
        private v i = new v(1.0f);
        private h6.g e = h6.g.a;

        public b(Context context, u uVar) {
            this.a = context.getApplicationContext();
            this.b = uVar;
        }

        public n h() {
            com.google.common.base.s.y(!this.f);
            if (this.c == null) {
                this.c = new g(this.g);
            }
            n nVar = new n(this, null);
            this.f = true;
            return nVar;
        }

        public b i(long j) {
            this.h = j;
            return this;
        }

        public b j(h6.g gVar) {
            this.e = gVar;
            return this;
        }

        public b k(boolean z) {
            this.d = z;
            return this;
        }
    }

    private final class c implements l0.a {
        private c() {
        }

        @Override // h7.l0.a
        public void a() {
            Iterator it = n.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
            }
        }

        @Override // h7.l0.a
        public void c() {
            Iterator it = n.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).c();
            }
        }

        @Override // h7.l0.a
        public void onVideoSizeChanged(m0 m0Var) {
            Iterator it = n.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onVideoSizeChanged(m0Var);
            }
        }

        /* synthetic */ c(n nVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d implements l0, e {
        private final int a;
        private final int b;
        private androidx.media3.common.a d;
        private int e;
        private long f;
        private int h;
        private boolean k;
        private boolean l;
        private v0<Object> c = v0.y();
        private long g = -9223372036854775807L;
        private l0.a i = l0.a.a;
        private Executor j = n.D;

        public d(Context context, int i) {
            this.b = i;
            this.a = q0.h0(context);
        }

        private void v(androidx.media3.common.a aVar) {
            ((e6.l0) com.google.common.base.s.s(n.this.p)).f(this.b, this.e != 1 ? 2 : 1, aVar.b().V(n.this.G(aVar.E)).P(), this.c, 0L);
        }

        @Override // h7.n.e
        public void a() {
            final l0.a aVar = this.i;
            Executor executor = this.j;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: h7.p
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a();
                }
            });
        }

        @Override // h7.l0
        public void b() {
            if (isInitialized()) {
                boolean z = this.k;
                long j = n.this.y;
                n.this.F(false);
                ((e6.l0) com.google.common.base.s.s(n.this.p)).b();
                n.this.y = j;
                if (z) {
                    d();
                }
            }
        }

        @Override // h7.n.e
        public void c() {
            final l0.a aVar = this.i;
            Executor executor = this.j;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: h7.o
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.c();
                }
            });
        }

        @Override // h7.l0
        public void d() {
            n.this.z = this.g;
            if (n.this.y >= n.this.z) {
                n.this.X();
            }
        }

        @Override // h7.l0
        public boolean e(long j, l0.b bVar) {
            int i;
            com.google.common.base.s.y(isInitialized());
            long j2 = j + this.f;
            long jC = n.this.j.c(j2);
            if (jC != -9223372036854775807L && n.this.i != -9223372036854775807L && jC < n.this.i && (i = this.h) < 2) {
                this.h = i + 1;
                bVar.a();
                return true;
            }
            if (!n.this.W() || ((e6.l0) com.google.common.base.s.s(n.this.p)).j(this.b) >= this.a || !((e6.l0) com.google.common.base.s.s(n.this.p)).c(this.b)) {
                return false;
            }
            this.g = j2;
            bVar.b(j2 * 1000);
            this.h = 0;
            return true;
        }

        @Override // h7.l0
        public boolean f(androidx.media3.common.a aVar) throws e6.j0, l0.c {
            com.google.common.base.s.y(!isInitialized());
            boolean zO = n.this.O(aVar, this.b);
            this.l = zO;
            return zO;
        }

        @Override // h7.l0
        public void g() {
            if (n.this.k.l() == 0) {
                n.this.D();
                return;
            }
            h6.k0 k0Var = new h6.k0();
            boolean z = true;
            while (n.this.k.l() > 0) {
                h hVar = (h) com.google.common.base.s.s((h) n.this.k.i());
                if (z) {
                    int i = hVar.b;
                    if (i == 0 || i == 1) {
                        hVar = new h(hVar.a, 0, hVar.c);
                    } else {
                        n.this.D();
                    }
                    z = false;
                }
                k0Var.a(hVar.c, hVar);
            }
            n.this.k = k0Var;
        }

        @Override // h7.l0
        public Surface getInputSurface() {
            com.google.common.base.s.y(isInitialized());
            return ((e6.l0) com.google.common.base.s.s(n.this.p)).d(this.b);
        }

        @Override // h7.l0
        public void h() {
            if (n.this.d) {
                n.this.Z();
            }
        }

        @Override // h7.l0
        public void i() {
            if (n.this.d) {
                n.this.Y();
            }
        }

        @Override // h7.l0
        public boolean isEnded() {
            return isInitialized() && n.this.I();
        }

        @Override // h7.l0
        public boolean isInitialized() {
            return this.l;
        }

        @Override // h7.l0
        public void j(int i) {
            if (this.b == 0) {
                n.this.R(i);
            }
        }

        @Override // h7.l0
        public void k(int i, androidx.media3.common.a aVar, long j, int i2, List<Object> list) {
            com.google.common.base.s.y(isInitialized());
            this.c = v0.r(list);
            this.e = i;
            this.d = aVar;
            n.this.z = -9223372036854775807L;
            n.this.A = false;
            v(aVar);
            boolean z = this.g == -9223372036854775807L;
            if (n.this.d || (this.b == 0 && z)) {
                long j2 = z ? -4611686018427387904L : this.g + 1;
                n.this.k.a(j2, new h(this.f + j, i2, j2));
            }
        }

        @Override // h7.l0
        public void l(long j) {
            this.f = j;
        }

        @Override // h7.l0
        public void m(List<Object> list) {
            if (this.c.equals(list)) {
                return;
            }
            this.c = v0.r(list);
            androidx.media3.common.a aVar = this.d;
            if (aVar != null) {
                v(aVar);
            }
        }

        @Override // h7.l0
        public boolean n(boolean z) {
            return n.this.K(z && isInitialized());
        }

        @Override // h7.l0
        public void o(l0.a aVar, Executor executor) {
            this.i = aVar;
            this.j = executor;
        }

        @Override // h7.n.e
        public void onVideoSizeChanged(final m0 m0Var) {
            final l0.a aVar = this.i;
            this.j.execute(new Runnable() { // from class: h7.q
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.onVideoSizeChanged(m0Var);
                }
            });
        }

        @Override // h7.l0
        public void p() {
            n.this.E();
        }

        @Override // h7.l0
        public void q(boolean z) {
            if (isInitialized()) {
                ((e6.l0) com.google.common.base.s.s(n.this.p)).flush();
            }
            this.g = -9223372036854775807L;
            n.this.F(z);
            this.k = false;
        }

        @Override // h7.l0
        public void r(boolean z) {
            if (n.this.d) {
                n.this.L(z);
            }
        }

        @Override // h7.l0
        public void release() {
            n.this.P();
        }

        @Override // h7.l0
        public void render(long j, long j2) throws l0.c {
            n.this.Q(j + this.f, j2);
        }

        @Override // h7.l0
        public void s(t tVar) {
            if (this.b == 0) {
                n.this.V(tVar);
            }
        }

        @Override // h7.l0
        public void setPlaybackSpeed(float f) {
            if (this.b == 0) {
                n.this.T(f);
            }
        }

        @Override // h7.l0
        public void t(Surface surface, h6.e0 e0Var) {
            n.this.S(surface, e0Var);
        }
    }

    public interface e {
        default void a() {
        }

        default void c() {
        }

        default void onVideoSizeChanged(m0 m0Var) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f implements e6.k0.b {
        private static final com.google.common.base.z<Class<?>> b = com.google.common.base.a0.a(new com.google.common.base.z() { // from class: h7.r
            public final Object get() {
                return n.f.a();
            }
        });
        private final boolean a;

        public f(boolean z) {
            this.a = z;
        }

        public static /* synthetic */ Class a() {
            try {
                return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private static final class g implements e6.l0.a {
        private final e6.k0.b a;

        public g(boolean z) {
            this.a = new f(z);
        }

        @Override // e6.l0.a
        public e6.l0 a(Context context, e6.g gVar, e6.j jVar, e6.l0.b bVar, Executor executor, long j, boolean z) {
            try {
                return ((e6.l0.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(e6.k0.b.class).newInstance(this.a)).a(context, gVar, jVar, bVar, executor, j, z);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private static final class h {
        public final long a;
        public final int b;
        public final long c;

        public h(long j, int i, long j2) {
            this.a = j;
            this.b = i;
            this.c = j2;
        }
    }

    /* synthetic */ n(b bVar, a aVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.e.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(boolean z) {
        if (J()) {
            this.w++;
            this.e.q(z);
            while (this.k.l() > 1) {
                this.k.i();
            }
            if (this.k.l() == 1) {
                h hVar = (h) com.google.common.base.s.s(this.k.i());
                this.t = hVar.a;
                this.u = hVar.b;
                N();
            }
            this.y = -9223372036854775807L;
            if (z) {
                this.z = -9223372036854775807L;
                this.A = false;
            }
            ((h6.p) com.google.common.base.s.s(this.o)).post(new Runnable() { // from class: h7.l
                @Override // java.lang.Runnable
                public final void run() {
                    n.b(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e6.g G(e6.g gVar) {
        return (gVar == null || !gVar.g() || this.s) ? e6.g.h : gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I() {
        return this.w == 0 && this.A && this.e.isEnded();
    }

    private boolean J() {
        return this.x == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K(boolean z) {
        return this.e.n(z && this.w == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(boolean z) {
        this.e.r(z);
    }

    private void M(Surface surface, int i, int i2) {
        e6.l0 l0Var = this.p;
        if (l0Var == null) {
            return;
        }
        if (surface != null) {
            l0Var.e(new e6.c0(surface, i, i2));
            this.e.t(surface, new h6.e0(i, i2));
        } else {
            l0Var.e(null);
            this.e.p();
        }
    }

    private void N() {
        this.e.k(1, this.l, this.t, this.u, v0.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(androidx.media3.common.a aVar, int i) throws e6.j0, l0.c {
        n nVar;
        if (i == 0) {
            com.google.common.base.s.y(this.x == 0);
            e6.g gVarG = G(aVar.E);
            try {
                if (this.r) {
                    gVarG = e6.g.h;
                } else if (gVarG.c == 7 && Build.VERSION.SDK_INT < 34 && h6.o.j()) {
                    gVarG = gVarG.a().e(6).a();
                } else if (h6.o.k(gVarG.c)) {
                    int i2 = gVarG.c;
                    if (i2 == 2 || i2 == 10) {
                        gVarG = e6.g.h;
                    }
                } else {
                    h6.t.h("PlaybackVidGraphWrapper", q0.G("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(gVarG.c)));
                    gVarG = e6.g.h;
                }
                e6.g gVar = gVarG;
                a aVar2 = null;
                h6.p pVarCreateHandler = this.g.createHandler((Looper) com.google.common.base.s.s(Looper.myLooper()), null);
                this.o = pVarCreateHandler;
                e6.l0.a aVar3 = this.b;
                Context context = this.a;
                e6.j jVar = e6.j.a;
                Objects.requireNonNull(pVarCreateHandler);
                nVar = this;
                e6.l0 l0VarA = aVar3.a(context, gVar, jVar, nVar, new l6.u(pVarCreateHandler), 0L, false);
                nVar.p = l0VarA;
                l0VarA.g(nVar.n);
                nVar.p.i(nVar.m);
                nVar.p.initialize();
                Pair<Surface, h6.e0> pair = nVar.v;
                if (pair != null) {
                    Surface surface = (Surface) pair.first;
                    h6.e0 e0Var = (h6.e0) pair.second;
                    nVar.M(surface, e0Var.b(), e0Var.a());
                }
                nVar.e.f(aVar);
                l0 l0Var = nVar.e;
                c cVar = new c(nVar, aVar2);
                h6.p pVar = nVar.o;
                Objects.requireNonNull(pVar);
                l0Var.o(cVar, new l6.u(pVar));
                nVar.x = 1;
            } catch (h6.o.a e2) {
                throw new l0.c(e2, aVar);
            }
        } else {
            nVar = this;
            if (!nVar.J()) {
                return false;
            }
        }
        ((e6.l0) com.google.common.base.s.s(nVar.p)).k(i);
        nVar.C++;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(long j, long j2) throws l0.c {
        this.e.render(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(int i) {
        this.e.j(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(float f2) {
        this.j.e(f2);
        this.e.setPlaybackSpeed(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(t tVar) {
        this.q = tVar;
        this.e.s(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean W() {
        int i = this.B;
        return i != -1 && i == this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        this.e.d();
        this.A = true;
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public static /* synthetic */ void b(n nVar) {
        nVar.w--;
    }

    public void C(e eVar) {
        this.h.add(eVar);
    }

    public void E() {
        h6.e0 e0Var = h6.e0.c;
        M(null, e0Var.b(), e0Var.a());
        this.v = null;
    }

    public l0 H(int i) {
        if (q0.q(this.c, i)) {
            return this.c.get(i);
        }
        d dVar = new d(this.a, i);
        if (i == 0) {
            C(dVar);
        }
        this.c.put(i, dVar);
        return dVar;
    }

    public void P() {
        if (this.x == 2) {
            return;
        }
        h6.p pVar = this.o;
        if (pVar != null) {
            pVar.removeCallbacksAndMessages(null);
        }
        e6.l0 l0Var = this.p;
        if (l0Var != null) {
            l0Var.release();
        }
        this.v = null;
        this.x = 2;
    }

    public void S(Surface surface, h6.e0 e0Var) {
        Pair<Surface, h6.e0> pair = this.v;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((h6.e0) this.v.second).equals(e0Var)) {
            return;
        }
        this.v = Pair.create(surface, e0Var);
        M(surface, e0Var.b(), e0Var.a());
    }

    public void U(int i) {
        if (i < this.B) {
            return;
        }
        this.B = i;
    }

    public void Y() {
        this.e.i();
    }

    public void Z() {
        this.e.h();
    }

    private n(b bVar) {
        this.a = bVar.a;
        this.k = new h6.k0<>();
        this.b = (e6.l0.a) com.google.common.base.s.s(bVar.c);
        this.c = new SparseArray<>();
        this.n = v0.y();
        this.m = e6.i0.a;
        this.d = bVar.d;
        h6.g gVar = bVar.e;
        this.g = gVar;
        this.i = bVar.h != -9223372036854775807L ? -bVar.h : -9223372036854775807L;
        v vVar = bVar.i;
        this.j = vVar;
        this.e = new h7.e(bVar.b, vVar, gVar);
        this.f = new a();
        this.h = new CopyOnWriteArraySet<>();
        this.l = new androidx.media3.common.a.b().P();
        this.t = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -1;
        this.x = 0;
    }
}
