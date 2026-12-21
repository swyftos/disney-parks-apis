package J0;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p267u5.AbstractC5173t;
import p267u5.AbstractC5174u;
import p267u5.AbstractC5175v;

/* JADX INFO: compiled from: TrackSelectionParameters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class H {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final H f3175C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @Deprecated
    public static final H f3176D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f3177E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f3178F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f3179G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f3180H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f3181I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f3182J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f3183K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final String f3184L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final String f3185M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final String f3186N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final String f3187O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final String f3188P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final String f3189Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final String f3190R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final String f3191S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final String f3192T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final String f3193U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final String f3194V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final String f3195W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String f3196X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final String f3197Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final String f3198Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f3199a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f3200b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f3201c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f3202d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f3203e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f3204f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f3205g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f3206h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f3207i0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final AbstractC5174u<F, G> f3208A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final AbstractC5175v<Integer> f3209B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3220k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AbstractC5173t<String> f3221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3222m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AbstractC5173t<String> f3223n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AbstractC5173t<String> f3227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f3228s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AbstractC5173t<String> f3229t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3230u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3231v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f3232w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f3233x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f3234y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f3235z;

    /* JADX INFO: compiled from: TrackSelectionParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f3236d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f3237e = M0.G.y0(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f3238f = M0.G.y0(2);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f3239g = M0.G.y0(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f3242c;

        /* JADX INFO: compiled from: TrackSelectionParameters.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f3243a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f3244b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f3245c = false;

            public b d() {
                return new b(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f3240a == bVar.f3240a && this.f3241b == bVar.f3241b && this.f3242c == bVar.f3242c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f3240a + 31) * 31) + (this.f3241b ? 1 : 0)) * 31) + (this.f3242c ? 1 : 0);
        }

        private b(a aVar) {
            this.f3240a = aVar.f3243a;
            this.f3241b = aVar.f3244b;
            this.f3242c = aVar.f3245c;
        }
    }

    static {
        H hC = new c().C();
        f3175C = hC;
        f3176D = hC;
        f3177E = M0.G.y0(1);
        f3178F = M0.G.y0(2);
        f3179G = M0.G.y0(3);
        f3180H = M0.G.y0(4);
        f3181I = M0.G.y0(5);
        f3182J = M0.G.y0(6);
        f3183K = M0.G.y0(7);
        f3184L = M0.G.y0(8);
        f3185M = M0.G.y0(9);
        f3186N = M0.G.y0(10);
        f3187O = M0.G.y0(11);
        f3188P = M0.G.y0(12);
        f3189Q = M0.G.y0(13);
        f3190R = M0.G.y0(14);
        f3191S = M0.G.y0(15);
        f3192T = M0.G.y0(16);
        f3193U = M0.G.y0(17);
        f3194V = M0.G.y0(18);
        f3195W = M0.G.y0(19);
        f3196X = M0.G.y0(20);
        f3197Y = M0.G.y0(21);
        f3198Z = M0.G.y0(22);
        f3199a0 = M0.G.y0(23);
        f3200b0 = M0.G.y0(24);
        f3201c0 = M0.G.y0(25);
        f3202d0 = M0.G.y0(26);
        f3203e0 = M0.G.y0(27);
        f3204f0 = M0.G.y0(28);
        f3205g0 = M0.G.y0(29);
        f3206h0 = M0.G.y0(30);
        f3207i0 = M0.G.y0(31);
    }

    protected H(c cVar) {
        this.f3210a = cVar.f3248a;
        this.f3211b = cVar.f3249b;
        this.f3212c = cVar.f3250c;
        this.f3213d = cVar.f3251d;
        this.f3214e = cVar.f3252e;
        this.f3215f = cVar.f3253f;
        this.f3216g = cVar.f3254g;
        this.f3217h = cVar.f3255h;
        this.f3218i = cVar.f3256i;
        this.f3219j = cVar.f3257j;
        this.f3220k = cVar.f3258k;
        this.f3221l = cVar.f3259l;
        this.f3222m = cVar.f3260m;
        this.f3223n = cVar.f3261n;
        this.f3224o = cVar.f3262o;
        this.f3225p = cVar.f3263p;
        this.f3226q = cVar.f3264q;
        this.f3227r = cVar.f3265r;
        this.f3228s = cVar.f3266s;
        this.f3229t = cVar.f3267t;
        this.f3230u = cVar.f3268u;
        this.f3231v = cVar.f3269v;
        this.f3232w = cVar.f3270w;
        this.f3233x = cVar.f3271x;
        this.f3234y = cVar.f3272y;
        this.f3235z = cVar.f3273z;
        this.f3208A = AbstractC5174u.d(cVar.f3246A);
        this.f3209B = AbstractC5175v.u(cVar.f3247B);
    }

    public c a() {
        return new c(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            H h10 = (H) obj;
            if (this.f3210a == h10.f3210a && this.f3211b == h10.f3211b && this.f3212c == h10.f3212c && this.f3213d == h10.f3213d && this.f3214e == h10.f3214e && this.f3215f == h10.f3215f && this.f3216g == h10.f3216g && this.f3217h == h10.f3217h && this.f3220k == h10.f3220k && this.f3218i == h10.f3218i && this.f3219j == h10.f3219j && this.f3221l.equals(h10.f3221l) && this.f3222m == h10.f3222m && this.f3223n.equals(h10.f3223n) && this.f3224o == h10.f3224o && this.f3225p == h10.f3225p && this.f3226q == h10.f3226q && this.f3227r.equals(h10.f3227r) && this.f3228s.equals(h10.f3228s) && this.f3229t.equals(h10.f3229t) && this.f3230u == h10.f3230u && this.f3231v == h10.f3231v && this.f3232w == h10.f3232w && this.f3233x == h10.f3233x && this.f3234y == h10.f3234y && this.f3235z == h10.f3235z && this.f3208A.equals(h10.f3208A) && this.f3209B.equals(h10.f3209B)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((this.f3210a + 31) * 31) + this.f3211b) * 31) + this.f3212c) * 31) + this.f3213d) * 31) + this.f3214e) * 31) + this.f3215f) * 31) + this.f3216g) * 31) + this.f3217h) * 31) + (this.f3220k ? 1 : 0)) * 31) + this.f3218i) * 31) + this.f3219j) * 31) + this.f3221l.hashCode()) * 31) + this.f3222m) * 31) + this.f3223n.hashCode()) * 31) + this.f3224o) * 31) + this.f3225p) * 31) + this.f3226q) * 31) + this.f3227r.hashCode()) * 31) + this.f3228s.hashCode()) * 31) + this.f3229t.hashCode()) * 31) + this.f3230u) * 31) + this.f3231v) * 31) + (this.f3232w ? 1 : 0)) * 31) + (this.f3233x ? 1 : 0)) * 31) + (this.f3234y ? 1 : 0)) * 31) + (this.f3235z ? 1 : 0)) * 31) + this.f3208A.hashCode()) * 31) + this.f3209B.hashCode();
    }

    /* JADX INFO: compiled from: TrackSelectionParameters.java */
    public static class c {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private HashMap<F, G> f3246A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private HashSet<Integer> f3247B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3251d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3252e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3253f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3254g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f3255h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3256i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3257j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f3258k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private AbstractC5173t<String> f3259l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f3260m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private AbstractC5173t<String> f3261n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f3262o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f3263p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f3264q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private AbstractC5173t<String> f3265r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private b f3266s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private AbstractC5173t<String> f3267t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f3268u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f3269v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f3270w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f3271x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f3272y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f3273z;

        @Deprecated
        public c() {
            this.f3248a = Integer.MAX_VALUE;
            this.f3249b = Integer.MAX_VALUE;
            this.f3250c = Integer.MAX_VALUE;
            this.f3251d = Integer.MAX_VALUE;
            this.f3256i = Integer.MAX_VALUE;
            this.f3257j = Integer.MAX_VALUE;
            this.f3258k = true;
            this.f3259l = AbstractC5173t.B();
            this.f3260m = 0;
            this.f3261n = AbstractC5173t.B();
            this.f3262o = 0;
            this.f3263p = Integer.MAX_VALUE;
            this.f3264q = Integer.MAX_VALUE;
            this.f3265r = AbstractC5173t.B();
            this.f3266s = b.f3236d;
            this.f3267t = AbstractC5173t.B();
            this.f3268u = 0;
            this.f3269v = 0;
            this.f3270w = false;
            this.f3271x = false;
            this.f3272y = false;
            this.f3273z = false;
            this.f3246A = new HashMap<>();
            this.f3247B = new HashSet<>();
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "audioOffloadPreferences", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
        private void E(H h10) {
            this.f3248a = h10.f3210a;
            this.f3249b = h10.f3211b;
            this.f3250c = h10.f3212c;
            this.f3251d = h10.f3213d;
            this.f3252e = h10.f3214e;
            this.f3253f = h10.f3215f;
            this.f3254g = h10.f3216g;
            this.f3255h = h10.f3217h;
            this.f3256i = h10.f3218i;
            this.f3257j = h10.f3219j;
            this.f3258k = h10.f3220k;
            this.f3259l = h10.f3221l;
            this.f3260m = h10.f3222m;
            this.f3261n = h10.f3223n;
            this.f3262o = h10.f3224o;
            this.f3263p = h10.f3225p;
            this.f3264q = h10.f3226q;
            this.f3265r = h10.f3227r;
            this.f3266s = h10.f3228s;
            this.f3267t = h10.f3229t;
            this.f3268u = h10.f3230u;
            this.f3269v = h10.f3231v;
            this.f3270w = h10.f3232w;
            this.f3271x = h10.f3233x;
            this.f3272y = h10.f3234y;
            this.f3273z = h10.f3235z;
            this.f3247B = new HashSet<>(h10.f3209B);
            this.f3246A = new HashMap<>(h10.f3208A);
        }

        public H C() {
            return new H(this);
        }

        public c D(int i10) {
            Iterator<G> it = this.f3246A.values().iterator();
            while (it.hasNext()) {
                if (it.next().a() == i10) {
                    it.remove();
                }
            }
            return this;
        }

        protected c F(H h10) {
            E(h10);
            return this;
        }

        public c G(int i10) {
            this.f3269v = i10;
            return this;
        }

        public c H(G g10) {
            D(g10.a());
            this.f3246A.put(g10.f3173a, g10);
            return this;
        }

        public c I(Context context) {
            CaptioningManager captioningManager;
            if ((M0.G.f7399a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f3268u = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f3267t = AbstractC5173t.C(M0.G.Y(locale));
                }
            }
            return this;
        }

        public c J(int i10, boolean z10) {
            if (z10) {
                this.f3247B.add(Integer.valueOf(i10));
                return this;
            }
            this.f3247B.remove(Integer.valueOf(i10));
            return this;
        }

        public c K(int i10, int i11, boolean z10) {
            this.f3256i = i10;
            this.f3257j = i11;
            this.f3258k = z10;
            return this;
        }

        public c L(Context context, boolean z10) {
            Point pointP = M0.G.P(context);
            return K(pointP.x, pointP.y, z10);
        }

        public c(Context context) {
            this();
            I(context);
            L(context, true);
        }

        protected c(H h10) {
            E(h10);
        }
    }
}
