package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.preference.Preference;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import m6.s1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface ExoPlayer extends e6.z {
    public static final int a;

    public interface a {
        default void k(boolean z) {
        }

        default void l(boolean z) {
        }
    }

    public static final class b {
        public static boolean S = true;
        long A;
        long B;
        l6.x C;
        long D;
        long E;
        int F;
        int G;
        int H;
        int I;
        boolean J;
        boolean K;
        l6.z L;
        boolean M;
        boolean N;
        String O;
        boolean P;
        s2 Q;
        boolean R;
        final Context a;
        h6.g b;
        long c;
        com.google.common.base.z<l6.b0> d;
        com.google.common.base.z<b7.d0.a> e;
        com.google.common.base.z<e7.x> f;
        com.google.common.base.z<j1> g;
        com.google.common.base.z<f7.d> h;
        com.google.common.base.k<h6.g, m6.a> i;
        n6.f j;
        Looper k;
        int l;
        e6.a0 m;
        e6.c n;
        boolean o;
        int p;
        boolean q;
        boolean r;
        boolean s;
        boolean t;
        int u;
        int v;
        boolean w;
        l6.d0 x;
        l6.c0 y;
        long z;

        public b(final Context context) {
            this(context, new com.google.common.base.z() { // from class: l6.n
                public final Object get() {
                    return ExoPlayer.b.a(context);
                }
            }, new com.google.common.base.z() { // from class: l6.o
                public final Object get() {
                    return ExoPlayer.b.b(context);
                }
            });
        }

        public static /* synthetic */ l6.b0 a(Context context) {
            return new l6.e(context);
        }

        public static /* synthetic */ b7.d0.a b(Context context) {
            return new b7.r(context, new j7.n());
        }

        public static /* synthetic */ j1 c(j1 j1Var) {
            return j1Var;
        }

        public static /* synthetic */ b7.d0.a d(b7.d0.a aVar) {
            return aVar;
        }

        public static /* synthetic */ e7.x f(e7.x xVar) {
            return xVar;
        }

        public static /* synthetic */ e7.x g(Context context) {
            return new e7.n(context);
        }

        public ExoPlayer h() {
            com.google.common.base.s.y(!this.M);
            this.M = true;
            return new q0(this, null);
        }

        public b i(e6.c cVar, boolean z) {
            com.google.common.base.s.y(!this.M);
            this.n = (e6.c) com.google.common.base.s.s(cVar);
            this.o = z;
            return this;
        }

        public b j(final j1 j1Var) {
            com.google.common.base.s.y(!this.M);
            com.google.common.base.s.s(j1Var);
            this.g = new com.google.common.base.z() { // from class: l6.k
                public final Object get() {
                    return ExoPlayer.b.c(j1Var);
                }
            };
            return this;
        }

        public b k(final b7.d0.a aVar) {
            com.google.common.base.s.y(!this.M);
            com.google.common.base.s.s(aVar);
            this.e = new com.google.common.base.z() { // from class: l6.m
                public final Object get() {
                    return ExoPlayer.b.d(aVar);
                }
            };
            return this;
        }

        public b l(l6.d0 d0Var) {
            com.google.common.base.s.y(!this.M);
            this.x = (l6.d0) com.google.common.base.s.s(d0Var);
            return this;
        }

        public b m(final e7.x xVar) {
            com.google.common.base.s.y(!this.M);
            com.google.common.base.s.s(xVar);
            this.f = new com.google.common.base.z() { // from class: l6.l
                public final Object get() {
                    return ExoPlayer.b.f(xVar);
                }
            };
            return this;
        }

        private b(final Context context, com.google.common.base.z<l6.b0> zVar, com.google.common.base.z<b7.d0.a> zVar2) {
            this(context, zVar, zVar2, new com.google.common.base.z() { // from class: l6.p
                public final Object get() {
                    return ExoPlayer.b.g(context);
                }
            }, new com.google.common.base.z() { // from class: l6.q
                public final Object get() {
                    return new androidx.media3.exoplayer.d();
                }
            }, new com.google.common.base.z() { // from class: l6.r
                public final Object get() {
                    return f7.i.k(context);
                }
            }, new com.google.common.base.k() { // from class: l6.s
                public final Object apply(Object obj) {
                    return new s1((h6.g) obj);
                }
            });
        }

        private b(Context context, com.google.common.base.z<l6.b0> zVar, com.google.common.base.z<b7.d0.a> zVar2, com.google.common.base.z<e7.x> zVar3, com.google.common.base.z<j1> zVar4, com.google.common.base.z<f7.d> zVar5, com.google.common.base.k<h6.g, m6.a> kVar) {
            this.a = (Context) com.google.common.base.s.s(context);
            this.d = zVar;
            this.e = zVar2;
            this.f = zVar3;
            this.g = zVar4;
            this.h = zVar5;
            this.i = kVar;
            this.k = h6.q0.Y();
            this.n = e6.c.i;
            this.p = 0;
            this.u = 1;
            this.v = 0;
            this.w = true;
            this.x = l6.d0.g;
            this.z = 5000L;
            this.A = 15000L;
            this.B = 3000L;
            this.y = l6.c0.j;
            this.C = new androidx.media3.exoplayer.c.b().a();
            this.b = h6.g.a;
            this.D = 500L;
            this.E = AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME;
            this.F = 600000;
            boolean z = S;
            int i = Preference.DEFAULT_ORDER;
            this.G = z ? ExoPlayer.a : Integer.MAX_VALUE;
            this.H = S ? 60000 : i;
            this.I = 600000;
            this.K = true;
            this.O = "";
            this.l = -1000;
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
        a = h6.q0.N0() ? 30000 : 10000;
    }

    void a(b7.d0 d0Var, boolean z);

    void g(b7.d0 d0Var);

    @Override // e6.z
    m getPlayerError();

    e7.x getTrackSelector();

    androidx.media3.common.a getVideoFormat();

    boolean isScrubbingModeEnabled();

    void release();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z);
}
