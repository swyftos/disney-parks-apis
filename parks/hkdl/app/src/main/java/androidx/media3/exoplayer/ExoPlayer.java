package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import com.baidu.mapapi.UIMsg;
import com.baidu.mapauto.auth.constant.ErrorCode;
import g6.s1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface ExoPlayer extends x5.z {
    public static final int a;

    public interface a {
        default void o(boolean z) {
        }

        default void p(boolean z) {
        }
    }

    public static final class b {
        public static boolean S = true;
        long A;
        long B;
        f6.e0 C;
        long D;
        long E;
        int F;
        int G;
        int H;
        int I;
        boolean J;
        boolean K;
        f6.g0 L;
        boolean M;
        boolean N;
        String O;
        boolean P;
        s2 Q;
        boolean R;
        final Context a;
        z5.i b;
        long c;
        com.google.common.base.w<f6.j0> d;
        com.google.common.base.w<z6.d0.a> e;
        com.google.common.base.w<androidx.media3.exoplayer.trackselection.x> f;
        com.google.common.base.w<j1> g;
        com.google.common.base.w<androidx.media3.exoplayer.upstream.d> h;
        com.google.common.base.h<z5.i, g6.a> i;
        h6.f j;
        Looper k;
        int l;
        x5.a0 m;
        x5.c n;
        boolean o;
        int p;
        boolean q;
        boolean r;
        boolean s;
        boolean t;
        int u;
        int v;
        boolean w;
        f6.l0 x;
        f6.k0 y;
        long z;

        public b(final Context context) {
            this(context, new com.google.common.base.w() { // from class: f6.v
                public final Object get() {
                    return ExoPlayer.b.a(context);
                }
            }, new com.google.common.base.w() { // from class: f6.w
                public final Object get() {
                    return ExoPlayer.b.c(context);
                }
            });
        }

        public static /* synthetic */ f6.j0 a(Context context) {
            return new f6.h(context);
        }

        public static /* synthetic */ z6.d0.a b(Context context) {
            return new z6.r(context, new e7.n());
        }

        public static /* synthetic */ z6.d0.a c(Context context) {
            return new z6.r(context, new e7.n());
        }

        public static /* synthetic */ j1 d(j1 j1Var) {
            return j1Var;
        }

        public static /* synthetic */ z6.d0.a e(z6.d0.a aVar) {
            return aVar;
        }

        public static /* synthetic */ androidx.media3.exoplayer.trackselection.x g(androidx.media3.exoplayer.trackselection.x xVar) {
            return xVar;
        }

        public static /* synthetic */ f6.j0 h(f6.j0 j0Var) {
            return j0Var;
        }

        public static /* synthetic */ g6.a i(g6.a aVar, z5.i iVar) {
            return aVar;
        }

        public static /* synthetic */ androidx.media3.exoplayer.upstream.d j(androidx.media3.exoplayer.upstream.d dVar) {
            return dVar;
        }

        public static /* synthetic */ androidx.media3.exoplayer.trackselection.x k(Context context) {
            return new androidx.media3.exoplayer.trackselection.n(context);
        }

        public ExoPlayer l() {
            com.google.common.base.p.y(!this.M);
            this.M = true;
            return new q0(this, null);
        }

        public b m(final g6.a aVar) {
            com.google.common.base.p.y(!this.M);
            com.google.common.base.p.s(aVar);
            this.i = new com.google.common.base.h() { // from class: f6.u
                public final Object apply(Object obj) {
                    return ExoPlayer.b.i(aVar, (z5.i) obj);
                }
            };
            return this;
        }

        public b n(x5.c cVar, boolean z) {
            com.google.common.base.p.y(!this.M);
            this.n = (x5.c) com.google.common.base.p.s(cVar);
            this.o = z;
            return this;
        }

        public b o(final androidx.media3.exoplayer.upstream.d dVar) {
            com.google.common.base.p.y(!this.M);
            com.google.common.base.p.s(dVar);
            this.h = new com.google.common.base.w() { // from class: f6.r
                public final Object get() {
                    return ExoPlayer.b.j(dVar);
                }
            };
            return this;
        }

        public b p(z5.i iVar) {
            com.google.common.base.p.y(!this.M);
            this.b = iVar;
            return this;
        }

        public b q(final j1 j1Var) {
            com.google.common.base.p.y(!this.M);
            com.google.common.base.p.s(j1Var);
            this.g = new com.google.common.base.w() { // from class: f6.n
                public final Object get() {
                    return ExoPlayer.b.d(j1Var);
                }
            };
            return this;
        }

        public b r(final z6.d0.a aVar) {
            com.google.common.base.p.y(!this.M);
            com.google.common.base.p.s(aVar);
            this.e = new com.google.common.base.w() { // from class: f6.t
                public final Object get() {
                    return ExoPlayer.b.e(aVar);
                }
            };
            return this;
        }

        public b s(f6.l0 l0Var) {
            com.google.common.base.p.y(!this.M);
            this.x = (f6.l0) com.google.common.base.p.s(l0Var);
            return this;
        }

        public b t(final androidx.media3.exoplayer.trackselection.x xVar) {
            com.google.common.base.p.y(!this.M);
            com.google.common.base.p.s(xVar);
            this.f = new com.google.common.base.w() { // from class: f6.s
                public final Object get() {
                    return ExoPlayer.b.g(xVar);
                }
            };
            return this;
        }

        public b(final Context context, final f6.j0 j0Var) {
            this(context, new com.google.common.base.w() { // from class: f6.x
                public final Object get() {
                    return ExoPlayer.b.h(j0Var);
                }
            }, new com.google.common.base.w() { // from class: f6.y
                public final Object get() {
                    return ExoPlayer.b.b(context);
                }
            });
            com.google.common.base.p.s(j0Var);
        }

        private b(final Context context, com.google.common.base.w<f6.j0> wVar, com.google.common.base.w<z6.d0.a> wVar2) {
            this(context, wVar, wVar2, new com.google.common.base.w() { // from class: f6.z
                public final Object get() {
                    return ExoPlayer.b.k(context);
                }
            }, new com.google.common.base.w() { // from class: f6.o
                public final Object get() {
                    return new androidx.media3.exoplayer.d();
                }
            }, new com.google.common.base.w() { // from class: f6.p
                public final Object get() {
                    return androidx.media3.exoplayer.upstream.i.n(context);
                }
            }, new com.google.common.base.h() { // from class: f6.q
                public final Object apply(Object obj) {
                    return new s1((z5.i) obj);
                }
            });
        }

        private b(Context context, com.google.common.base.w<f6.j0> wVar, com.google.common.base.w<z6.d0.a> wVar2, com.google.common.base.w<androidx.media3.exoplayer.trackselection.x> wVar3, com.google.common.base.w<j1> wVar4, com.google.common.base.w<androidx.media3.exoplayer.upstream.d> wVar5, com.google.common.base.h<z5.i, g6.a> hVar) {
            this.a = (Context) com.google.common.base.p.s(context);
            this.d = wVar;
            this.e = wVar2;
            this.f = wVar3;
            this.g = wVar4;
            this.h = wVar5;
            this.i = hVar;
            this.k = z5.t0.Y();
            this.n = x5.c.i;
            this.p = 0;
            this.u = 1;
            this.v = 0;
            this.w = true;
            this.x = f6.l0.g;
            this.z = 5000L;
            this.A = 15000L;
            this.B = 3000L;
            this.y = f6.k0.j;
            this.C = new androidx.media3.exoplayer.c.b().a();
            this.b = z5.i.a;
            this.D = 500L;
            this.E = 2000L;
            this.F = 600000;
            this.G = S ? ExoPlayer.a : Integer.MAX_VALUE;
            this.H = S ? 60000 : Integer.MAX_VALUE;
            this.I = 600000;
            this.K = true;
            this.O = "";
            this.l = ErrorCode.CODE_UNKNOWN_ERROR;
            this.Q = new f();
            this.R = true;
        }
    }

    public static class c {
        public static final c b = new c(-9223372036854775807L);
        public final long a;

        public c(long j) {
            this.a = j;
        }
    }

    static {
        a = z5.t0.N0() ? UIMsg.m_AppUI.MSG_RADAR_SEARCH_RETURN_RESULT : androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
    }

    void C(z6.d0 d0Var, boolean z);

    androidx.media3.common.a N();

    void O(g6.b bVar);

    int X(int i);

    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    m mo5a();

    void e(c7.t tVar);

    androidx.media3.common.a h0();

    boolean isScrubbingModeEnabled();

    androidx.media3.exoplayer.trackselection.x j();

    void m0(f6.l0 l0Var);

    void release();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z);

    void t(c7.t tVar);
}
