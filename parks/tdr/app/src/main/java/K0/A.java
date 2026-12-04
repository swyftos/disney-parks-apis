package K0;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.PlaybackException;
import java.util.List;

/* JADX INFO: compiled from: Player.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface A {

    /* JADX INFO: compiled from: Player.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f1534b = new a().e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f1535c = N0.G.y0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f1536a;

        /* JADX INFO: compiled from: Player.java */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f1537b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final q.b f1538a = new q.b();

            public a a(int i5) {
                this.f1538a.a(i5);
                return this;
            }

            public a b(b bVar) {
                this.f1538a.b(bVar.f1536a);
                return this;
            }

            public a c(int... iArr) {
                this.f1538a.c(iArr);
                return this;
            }

            public a d(int i5, boolean z4) {
                this.f1538a.d(i5, z4);
                return this;
            }

            public b e() {
                return new b(this.f1538a.e());
            }
        }

        public boolean b(int i5) {
            return this.f1536a.a(i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f1536a.equals(((b) obj).f1536a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1536a.hashCode();
        }

        private b(q qVar) {
            this.f1536a = qVar;
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f1539a;

        public c(q qVar) {
            this.f1539a = qVar;
        }

        public boolean a(int... iArr) {
            return this.f1539a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f1539a.equals(((c) obj).f1539a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1539a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f1540k = N0.G.y0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f1541l = N0.G.y0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f1542m = N0.G.y0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f1543n = N0.G.y0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f1544o = N0.G.y0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f1545p = N0.G.y0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f1546q = N0.G.y0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f1547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final int f1548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final u f1550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f1551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f1552f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f1553g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f1554h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f1555i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f1556j;

        public e(Object obj, int i5, u uVar, Object obj2, int i6, long j5, long j6, int i7, int i8) {
            this.f1547a = obj;
            this.f1548b = i5;
            this.f1549c = i5;
            this.f1550d = uVar;
            this.f1551e = obj2;
            this.f1552f = i6;
            this.f1553g = j5;
            this.f1554h = j6;
            this.f1555i = i7;
            this.f1556j = i8;
        }

        public boolean a(e eVar) {
            return this.f1549c == eVar.f1549c && this.f1552f == eVar.f1552f && this.f1553g == eVar.f1553g && this.f1554h == eVar.f1554h && this.f1555i == eVar.f1555i && this.f1556j == eVar.f1556j && u5.k.a(this.f1550d, eVar.f1550d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (a(eVar) && u5.k.a(this.f1547a, eVar.f1547a) && u5.k.a(this.f1551e, eVar.f1551e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return u5.k.b(new Object[]{this.f1547a, Integer.valueOf(this.f1549c), this.f1550d, this.f1551e, Integer.valueOf(this.f1552f), Long.valueOf(this.f1553g), Long.valueOf(this.f1554h), Integer.valueOf(this.f1555i), Integer.valueOf(this.f1556j)});
        }
    }

    int A0();

    void B0(TextureView textureView);

    L C0();

    boolean D0();

    int E0();

    long F0();

    long G0();

    boolean H0();

    void I0(u uVar);

    boolean J0();

    int K0();

    void L(long j5);

    void L0(SurfaceView surfaceView);

    boolean M0();

    long N0();

    void O0();

    void P0();

    int Q();

    w Q0();

    long R0();

    long S0();

    void T(int i5);

    boolean T0();

    int W();

    boolean X();

    void Y(H h5);

    long Z();

    void a();

    void a0(d dVar);

    void b0();

    void c0(List<u> list, boolean z4);

    void d0(SurfaceView surfaceView);

    void e0();

    void f0(boolean z4);

    I g0();

    boolean h0();

    M0.b i0();

    int j0();

    boolean k0(int i5);

    void l0(d dVar);

    void m();

    boolean m0();

    PlaybackException n();

    int n0();

    z o();

    long o0();

    E p0();

    Looper q0();

    H r0();

    void s0();

    void stop();

    void t();

    void t0(TextureView textureView);

    void u0(int i5, long j5);

    b v0();

    boolean w0();

    void x0(boolean z4);

    void y();

    long y0();

    void z(z zVar);

    long z0();

    /* JADX INFO: compiled from: Player.java */
    public interface d {
        default void Y() {
        }

        default void P(int i5) {
        }

        default void Q(int i5) {
        }

        @Deprecated
        default void R(boolean z4) {
        }

        default void S(int i5) {
        }

        default void T(boolean z4) {
        }

        default void W(C0405l c0405l) {
        }

        default void Z(b bVar) {
        }

        default void a0(PlaybackException playbackException) {
        }

        @Deprecated
        default void c0(int i5) {
        }

        default void d(boolean z4) {
        }

        default void d0(boolean z4) {
        }

        default void f(L l5) {
        }

        default void f0(H h5) {
        }

        default void h0(PlaybackException playbackException) {
        }

        default void n0(I i5) {
        }

        default void o(M0.b bVar) {
        }

        default void o0(w wVar) {
        }

        @Deprecated
        default void p(List<M0.a> list) {
        }

        default void p0(boolean z4) {
        }

        default void s(z zVar) {
        }

        default void v(x xVar) {
        }

        default void U(E e5, int i5) {
        }

        default void V(u uVar, int i5) {
        }

        default void X(int i5, boolean z4) {
        }

        default void b0(int i5, int i6) {
        }

        @Deprecated
        default void g0(boolean z4, int i5) {
        }

        default void i0(boolean z4, int i5) {
        }

        default void l0(A a5, c cVar) {
        }

        default void e0(e eVar, e eVar2, int i5) {
        }
    }
}
