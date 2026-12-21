package J0;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.PlaybackException;
import java.util.List;

/* JADX INFO: compiled from: Player.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface A {

    /* JADX INFO: compiled from: Player.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f3089b = new a().e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f3090c = M0.G.y0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f3091a;

        /* JADX INFO: compiled from: Player.java */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f3092b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final q.b f3093a = new q.b();

            public a a(int i10) {
                this.f3093a.a(i10);
                return this;
            }

            public a b(b bVar) {
                this.f3093a.b(bVar.f3091a);
                return this;
            }

            public a c(int... iArr) {
                this.f3093a.c(iArr);
                return this;
            }

            public a d(int i10, boolean z10) {
                this.f3093a.d(i10, z10);
                return this;
            }

            public b e() {
                return new b(this.f3093a.e());
            }
        }

        public boolean b(int i10) {
            return this.f3091a.a(i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f3091a.equals(((b) obj).f3091a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3091a.hashCode();
        }

        private b(q qVar) {
            this.f3091a = qVar;
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f3094a;

        public c(q qVar) {
            this.f3094a = qVar;
        }

        public boolean a(int... iArr) {
            return this.f3094a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f3094a.equals(((c) obj).f3094a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3094a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f3095k = M0.G.y0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3096l = M0.G.y0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f3097m = M0.G.y0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f3098n = M0.G.y0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f3099o = M0.G.y0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f3100p = M0.G.y0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f3101q = M0.G.y0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f3102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final int f3103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final u f3105d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f3106e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3107f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f3108g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f3109h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f3110i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f3111j;

        public e(Object obj, int i10, u uVar, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f3102a = obj;
            this.f3103b = i10;
            this.f3104c = i10;
            this.f3105d = uVar;
            this.f3106e = obj2;
            this.f3107f = i11;
            this.f3108g = j10;
            this.f3109h = j11;
            this.f3110i = i12;
            this.f3111j = i13;
        }

        public boolean a(e eVar) {
            return this.f3104c == eVar.f3104c && this.f3107f == eVar.f3107f && this.f3108g == eVar.f3108g && this.f3109h == eVar.f3109h && this.f3110i == eVar.f3110i && this.f3111j == eVar.f3111j && p254t5.k.a(this.f3105d, eVar.f3105d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (a(eVar) && p254t5.k.a(this.f3102a, eVar.f3102a) && p254t5.k.a(this.f3106e, eVar.f3106e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return p254t5.k.b(this.f3102a, Integer.valueOf(this.f3104c), this.f3105d, this.f3106e, Integer.valueOf(this.f3107f), Long.valueOf(this.f3108g), Long.valueOf(this.f3109h), Integer.valueOf(this.f3110i), Integer.valueOf(this.f3111j));
        }
    }

    void A0(TextureView textureView);

    L B0();

    boolean C0();

    int D0();

    long E0();

    long F0();

    boolean G0();

    void H0(u uVar);

    boolean I0();

    int J0();

    void K0(SurfaceView surfaceView);

    void L(long j10);

    boolean L0();

    void M0(H h10);

    long N0();

    void O0();

    void P0();

    int Q();

    w Q0();

    long R0();

    long S0();

    void T(int i10);

    boolean T0();

    int W();

    boolean X();

    long Y();

    void Z();

    void a();

    void a0(List<u> list, boolean z10);

    void b0(SurfaceView surfaceView);

    void c0();

    void d0(boolean z10);

    I e0();

    boolean f0();

    L0.b g0();

    void h0(d dVar);

    int i0();

    boolean j0(int i10);

    boolean k0();

    int l0();

    void m();

    void m0(d dVar);

    void n(z zVar);

    long n0();

    PlaybackException o();

    E o0();

    z p();

    Looper p0();

    H q0();

    void r0();

    void s0(TextureView textureView);

    void stop();

    void t();

    void t0(int i10, long j10);

    b u0();

    boolean v0();

    void w0(boolean z10);

    long x0();

    void y();

    long y0();

    int z0();

    /* JADX INFO: compiled from: Player.java */
    public interface d {
        default void Z() {
        }

        default void P(int i10) {
        }

        default void Q(z zVar) {
        }

        default void R(int i10) {
        }

        @Deprecated
        default void S(boolean z10) {
        }

        default void T(C0893l c0893l) {
        }

        default void V(b bVar) {
        }

        default void W(int i10) {
        }

        default void X(boolean z10) {
        }

        default void a0(H h10) {
        }

        default void b0(PlaybackException playbackException) {
        }

        default void c(L l10) {
        }

        default void e(boolean z10) {
        }

        @Deprecated
        default void e0(int i10) {
        }

        default void f0(boolean z10) {
        }

        default void g0(w wVar) {
        }

        default void l(x xVar) {
        }

        default void l0(PlaybackException playbackException) {
        }

        @Deprecated
        default void n(List<L0.a> list) {
        }

        default void o0(I i10) {
        }

        default void p0(boolean z10) {
        }

        default void q(L0.b bVar) {
        }

        default void Y(int i10, boolean z10) {
        }

        default void c0(int i10, int i11) {
        }

        default void d0(E e10, int i10) {
        }

        default void h0(A a10, c cVar) {
        }

        @Deprecated
        default void i0(boolean z10, int i10) {
        }

        default void k0(u uVar, int i10) {
        }

        default void m0(boolean z10, int i10) {
        }

        default void U(e eVar, e eVar2, int i10) {
        }
    }
}
