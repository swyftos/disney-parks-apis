package c7;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import x5.m0;
import z5.n0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n implements x5.l0.b {
    private static final Executor D = new Executor() { // from class: c7.m
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            n.a(runnable);
        }
    };
    private boolean A;
    private int B;
    private int C;
    private final Context a;
    private final x5.l0.a b;
    private final SparseArray<d> c;
    private final boolean d;
    private final l0 e;
    private final l0.b f;
    private final z5.i g;
    private final CopyOnWriteArraySet<e> h;
    private final long i;
    private final v j;
    private n0<h> k;
    private androidx.media3.common.a l;
    private x5.i0 m;
    private com.google.common.collect.j0<Object> n;
    private z5.r o;
    private x5.l0 p;
    private t q;
    private boolean r;
    private boolean s;
    private long t;
    private int u;
    private Pair<Surface, z5.h0> v;
    private int w;
    private int x;
    private long y;
    private long z;

    class a implements l0.b {
        a() {
        }

        @Override // c7.l0.b
        public void a() {
            ((x5.l0) com.google.common.base.p.s(n.this.p)).f(-2L);
        }

        @Override // c7.l0.b
        public void b(long j) {
            ((x5.l0) com.google.common.base.p.s(n.this.p)).f(j);
        }
    }

    public static final class b {
        private final Context a;
        private final u b;
        private x5.l0.a c;
        private boolean d;
        private boolean f;
        private boolean g;
        private long h = 15000;
        private v i = new v(1.0f);
        private z5.i e = z5.i.a;

        public b(Context context, u uVar) {
            this.a = context.getApplicationContext();
            this.b = uVar;
        }

        public n h() {
            com.google.common.base.p.y(!this.f);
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

        public b j(z5.i iVar) {
            this.e = iVar;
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

        @Override // c7.l0.a
        public void a() {
            Iterator it = n.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
            }
        }

        @Override // c7.l0.a
        public void c() {
            Iterator it = n.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).c();
            }
        }

        @Override // c7.l0.a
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
        private com.google.common.collect.j0<Object> c = com.google.common.collect.j0.w();
        private long g = -9223372036854775807L;
        private l0.a i = l0.a.a;
        private Executor j = n.D;

        public d(Context context, int i) {
            this.b = i;
            this.a = t0.h0(context);
        }

        private void y(androidx.media3.common.a aVar) {
            ((x5.l0) com.google.common.base.p.s(n.this.p)).d(this.b, this.e != 1 ? 2 : 1, aVar.b().V(n.this.G(aVar.E)).P(), this.c, 0L);
        }

        @Override // c7.n.e
        public void a() {
            final l0.a aVar = this.i;
            Executor executor = this.j;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: c7.p
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a();
                }
            });
        }

        @Override // c7.l0
        public void b() {
            if (isInitialized()) {
                boolean z = this.k;
                long j = n.this.y;
                n.this.F(false);
                ((x5.l0) com.google.common.base.p.s(n.this.p)).b();
                n.this.y = j;
                if (z) {
                    f();
                }
            }
        }

        @Override // c7.n.e
        public void c() {
            final l0.a aVar = this.i;
            Executor executor = this.j;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: c7.o
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.c();
                }
            });
        }

        @Override // c7.l0
        public void d(long j, long j2) throws l0.c {
            n.this.Q(j + this.f, j2);
        }

        @Override // c7.l0
        public void e(t tVar) {
            if (this.b == 0) {
                n.this.V(tVar);
            }
        }

        @Override // c7.l0
        public void f() {
            n.this.z = this.g;
            if (n.this.y >= n.this.z) {
                n.this.X();
            }
        }

        @Override // c7.l0
        public void g(l0.a aVar, Executor executor) {
            this.i = aVar;
            this.j = executor;
        }

        @Override // c7.l0
        public boolean h(androidx.media3.common.a aVar) throws l0.c {
            com.google.common.base.p.y(!isInitialized());
            boolean zO = n.this.O(aVar, this.b);
            this.l = zO;
            return zO;
        }

        @Override // c7.l0
        public void i() {
            if (n.this.k.l() == 0) {
                n.this.D();
                return;
            }
            n0 n0Var = new n0();
            boolean z = true;
            while (n.this.k.l() > 0) {
                h hVar = (h) com.google.common.base.p.s((h) n.this.k.i());
                if (z) {
                    int i = hVar.b;
                    if (i == 0 || i == 1) {
                        hVar = new h(hVar.a, 0, hVar.c);
                    } else {
                        n.this.D();
                    }
                    z = false;
                }
                n0Var.a(hVar.c, hVar);
            }
            n.this.k = n0Var;
        }

        @Override // c7.l0
        public boolean isEnded() {
            return isInitialized() && n.this.I();
        }

        @Override // c7.l0
        public boolean isInitialized() {
            return this.l;
        }

        @Override // c7.l0
        public Surface j() {
            com.google.common.base.p.y(isInitialized());
            return ((x5.l0) com.google.common.base.p.s(n.this.p)).c(this.b);
        }

        @Override // c7.l0
        public void k() {
            if (n.this.d) {
                n.this.Z();
            }
        }

        @Override // c7.l0
        public void l() {
            if (n.this.d) {
                n.this.Y();
            }
        }

        @Override // c7.l0
        public void m(int i) {
            if (this.b == 0) {
                n.this.R(i);
            }
        }

        @Override // c7.l0
        public void n(int i, androidx.media3.common.a aVar, long j, int i2, List<Object> list) {
            com.google.common.base.p.y(isInitialized());
            this.c = com.google.common.collect.j0.q(list);
            this.e = i;
            this.d = aVar;
            n.this.z = -9223372036854775807L;
            n.this.A = false;
            y(aVar);
            boolean z = this.g == -9223372036854775807L;
            if (n.this.d || (this.b == 0 && z)) {
                long j2 = z ? -4611686018427387904L : this.g + 1;
                n.this.k.a(j2, new h(this.f + j, i2, j2));
            }
        }

        @Override // c7.l0
        public void o(long j) {
            this.f = j;
        }

        @Override // c7.n.e
        public void onVideoSizeChanged(final m0 m0Var) {
            final l0.a aVar = this.i;
            this.j.execute(new Runnable() { // from class: c7.q
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.onVideoSizeChanged(m0Var);
                }
            });
        }

        @Override // c7.l0
        public void p(List<Object> list) {
            if (this.c.equals(list)) {
                return;
            }
            this.c = com.google.common.collect.j0.q(list);
            androidx.media3.common.a aVar = this.d;
            if (aVar != null) {
                y(aVar);
            }
        }

        @Override // c7.l0
        public boolean q(boolean z) {
            return n.this.K(z && isInitialized());
        }

        @Override // c7.l0
        public void r(Surface surface, z5.h0 h0Var) {
            n.this.S(surface, h0Var);
        }

        @Override // c7.l0
        public void release() {
            n.this.P();
        }

        @Override // c7.l0
        public void s(float f) {
            if (this.b == 0) {
                n.this.T(f);
            }
        }

        @Override // c7.l0
        public void t() {
            n.this.E();
        }

        @Override // c7.l0
        public void u(boolean z) {
            if (isInitialized()) {
                ((x5.l0) com.google.common.base.p.s(n.this.p)).flush();
            }
            this.g = -9223372036854775807L;
            n.this.F(z);
            this.k = false;
        }

        @Override // c7.l0
        public void v(boolean z) {
            if (n.this.d) {
                n.this.L(z);
            }
        }

        @Override // c7.l0
        public boolean w(long j, l0.b bVar) {
            int i;
            com.google.common.base.p.y(isInitialized());
            long j2 = j + this.f;
            long jC = n.this.j.c(j2);
            if (jC != -9223372036854775807L && n.this.i != -9223372036854775807L && jC < n.this.i && (i = this.h) < 2) {
                this.h = i + 1;
                bVar.a();
                return true;
            }
            if (!n.this.W() || ((x5.l0) com.google.common.base.p.s(n.this.p)).g(this.b) >= this.a || !((x5.l0) com.google.common.base.p.s(n.this.p)).a(this.b)) {
                return false;
            }
            this.g = j2;
            bVar.b(j2 * 1000);
            this.h = 0;
            return true;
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
    static final class f implements x5.k0.b {
        private static final com.google.common.base.w<Class<?>> b = com.google.common.base.x.a(new com.google.common.base.w() { // from class: c7.r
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

    private static final class g implements x5.l0.a {
        private final x5.k0.b a;

        public g(boolean z) {
            this.a = new f(z);
        }

        public x5.l0 a(Context context, x5.g gVar, x5.j jVar, x5.l0.b bVar, Executor executor, long j, boolean z) {
            try {
                return ((x5.l0.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(x5.k0.b.class).newInstance(this.a)).a(context, gVar, jVar, bVar, executor, j, z);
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
        this.e.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(boolean z) {
        if (J()) {
            this.w++;
            this.e.u(z);
            while (this.k.l() > 1) {
                this.k.i();
            }
            if (this.k.l() == 1) {
                h hVar = (h) com.google.common.base.p.s((h) this.k.i());
                this.t = hVar.a;
                this.u = hVar.b;
                N();
            }
            this.y = -9223372036854775807L;
            if (z) {
                this.z = -9223372036854775807L;
                this.A = false;
            }
            ((z5.r) com.google.common.base.p.s(this.o)).j(new Runnable() { // from class: c7.l
                @Override // java.lang.Runnable
                public final void run() {
                    n.b(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public x5.g G(x5.g gVar) {
        return (gVar == null || !gVar.g() || this.s) ? x5.g.h : gVar;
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
        return this.e.q(z && this.w == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(boolean z) {
        this.e.v(z);
    }

    private void M(Surface surface, int i, int i2) {
        x5.l0 l0Var = this.p;
        if (l0Var == null) {
            return;
        }
        if (surface != null) {
            l0Var.j(new x5.c0(surface, i, i2));
            this.e.r(surface, new z5.h0(i, i2));
        } else {
            l0Var.j((x5.c0) null);
            this.e.t();
        }
    }

    private void N() {
        this.e.n(1, this.l, this.t, this.u, com.google.common.collect.j0.w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(androidx.media3.common.a aVar, int i) throws l0.c {
        n nVar;
        if (i == 0) {
            com.google.common.base.p.y(this.x == 0);
            x5.g gVarG = G(aVar.E);
            try {
                if (this.r) {
                    gVarG = x5.g.h;
                } else if (gVarG.c == 7 && Build.VERSION.SDK_INT < 34 && z5.q.j()) {
                    gVarG = gVarG.a().e(6).a();
                } else if (z5.q.k(gVarG.c)) {
                    int i2 = gVarG.c;
                    if (i2 == 2 || i2 == 10) {
                        gVarG = x5.g.h;
                    }
                } else {
                    z5.v.h("PlaybackVidGraphWrapper", t0.G("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", new Object[]{Integer.valueOf(gVarG.c)}));
                    gVarG = x5.g.h;
                }
                x5.g gVar = gVarG;
                a aVar2 = null;
                z5.r rVarC = this.g.c((Looper) com.google.common.base.p.s(Looper.myLooper()), (Handler.Callback) null);
                this.o = rVarC;
                x5.l0.a aVar3 = this.b;
                Context context = this.a;
                x5.j jVar = x5.j.a;
                Objects.requireNonNull(rVarC);
                nVar = this;
                x5.l0 l0VarA = aVar3.a(context, gVar, jVar, nVar, new f6.b0(rVarC), 0L, false);
                nVar.p = l0VarA;
                l0VarA.e(nVar.n);
                nVar.p.i(nVar.m);
                nVar.p.initialize();
                Pair<Surface, z5.h0> pair = nVar.v;
                if (pair != null) {
                    Surface surface = (Surface) pair.first;
                    z5.h0 h0Var = (z5.h0) pair.second;
                    nVar.M(surface, h0Var.b(), h0Var.a());
                }
                nVar.e.h(aVar);
                l0 l0Var = nVar.e;
                c cVar = new c(nVar, aVar2);
                z5.r rVar = nVar.o;
                Objects.requireNonNull(rVar);
                l0Var.g(cVar, new f6.b0(rVar));
                nVar.x = 1;
            } catch (z5.q.a e2) {
                throw new l0.c(e2, aVar);
            }
        } else {
            nVar = this;
            if (!nVar.J()) {
                return false;
            }
        }
        ((x5.l0) com.google.common.base.p.s(nVar.p)).h(i);
        nVar.C++;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(long j, long j2) throws l0.c {
        this.e.d(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(int i) {
        this.e.m(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(float f2) {
        this.j.e(f2);
        this.e.s(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(t tVar) {
        this.q = tVar;
        this.e.e(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean W() {
        int i = this.B;
        return i != -1 && i == this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        this.e.f();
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
        z5.h0 h0Var = z5.h0.c;
        M(null, h0Var.b(), h0Var.a());
        this.v = null;
    }

    public l0 H(int i) {
        if (t0.q(this.c, i)) {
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
        z5.r rVar = this.o;
        if (rVar != null) {
            rVar.e((Object) null);
        }
        x5.l0 l0Var = this.p;
        if (l0Var != null) {
            l0Var.release();
        }
        this.v = null;
        this.x = 2;
    }

    public void S(Surface surface, z5.h0 h0Var) {
        Pair<Surface, z5.h0> pair = this.v;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((z5.h0) this.v.second).equals(h0Var)) {
            return;
        }
        this.v = Pair.create(surface, h0Var);
        M(surface, h0Var.b(), h0Var.a());
    }

    public void U(int i) {
        if (i < this.B) {
            return;
        }
        this.B = i;
    }

    public void Y() {
        this.e.l();
    }

    public void Z() {
        this.e.k();
    }

    private n(b bVar) {
        this.a = bVar.a;
        this.k = new n0<>();
        this.b = (x5.l0.a) com.google.common.base.p.s(bVar.c);
        this.c = new SparseArray<>();
        this.n = com.google.common.collect.j0.w();
        this.m = x5.i0.a;
        this.d = bVar.d;
        z5.i iVar = bVar.e;
        this.g = iVar;
        this.i = bVar.h != -9223372036854775807L ? -bVar.h : -9223372036854775807L;
        v vVar = bVar.i;
        this.j = vVar;
        this.e = new c7.e(bVar.b, vVar, iVar);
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
