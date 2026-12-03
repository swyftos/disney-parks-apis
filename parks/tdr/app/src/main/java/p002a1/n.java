package p002a1;

import K0.C0396c;
import K0.E;
import K0.F;
import K0.H;
import K0.r;
import N0.C0574a;
import N0.G;
import R0.p;
import T0.z;
import Y0.v;
import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.p0;
import androidx.media3.exoplayer.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import v5.L;
import v5.m;
import v5.t;

/* JADX INFO: compiled from: DefaultTrackSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n extends z implements q0.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final L<Integer> f5487k = L.b(new Comparator() { // from class: a1.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return n.v((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f5488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f5489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x.b f5490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f5492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f5493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0396c f5494j;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class b extends i<b> implements Comparable<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f5496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f5497g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final e f5498h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f5499i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f5500j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5501k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f5502l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final boolean f5503m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f5504n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f5505o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f5506p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f5507q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f5508r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f5509s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f5510t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f5511u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f5512v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f5513w;

        public b(int i5, F f5, int i6, e eVar, int i7, boolean z4, u5.n<r> nVar, int i8) {
            int i9;
            int iG;
            int iG2;
            super(i5, f5, i6);
            this.f5498h = eVar;
            int i10 = eVar.f5548s0 ? 24 : 16;
            this.f5503m = eVar.f5544o0 && (i8 & i10) != 0;
            this.f5497g = n.S(this.f5597d.f1898d);
            this.f5499i = q0.p(i7, false);
            int i11 = 0;
            while (true) {
                i9 = Integer.MAX_VALUE;
                if (i11 >= eVar.f1668n.size()) {
                    iG = 0;
                    i11 = Integer.MAX_VALUE;
                    break;
                } else {
                    iG = n.G(this.f5597d, (String) eVar.f1668n.get(i11), false);
                    if (iG > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f5501k = i11;
            this.f5500j = iG;
            this.f5502l = n.K(this.f5597d.f1900f, eVar.f1669o);
            r rVar = this.f5597d;
            int i12 = rVar.f1900f;
            this.f5504n = i12 == 0 || (i12 & 1) != 0;
            this.f5507q = (rVar.f1899e & 1) != 0;
            int i13 = rVar.f1884B;
            this.f5508r = i13;
            this.f5509s = rVar.f1885C;
            int i14 = rVar.f1903i;
            this.f5510t = i14;
            this.f5496f = (i14 == -1 || i14 <= eVar.f1671q) && (i13 == -1 || i13 <= eVar.f1670p) && nVar.apply(rVar);
            String[] strArrL0 = G.l0();
            int i15 = 0;
            while (true) {
                if (i15 >= strArrL0.length) {
                    iG2 = 0;
                    i15 = Integer.MAX_VALUE;
                    break;
                } else {
                    iG2 = n.G(this.f5597d, strArrL0[i15], false);
                    if (iG2 > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f5505o = i15;
            this.f5506p = iG2;
            for (int i16 = 0; i16 < eVar.f1672r.size(); i16++) {
                String str = this.f5597d.f1908n;
                if (str != null && str.equals(eVar.f1672r.get(i16))) {
                    i9 = i16;
                    break;
                }
            }
            this.f5511u = i9;
            this.f5512v = q0.n(i7) == 128;
            this.f5513w = q0.I(i7) == 64;
            this.f5495e = k(i7, z4, i10);
        }

        public static int g(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static t<b> j(int i5, F f5, e eVar, int[] iArr, boolean z4, u5.n<r> nVar, int i6) {
            t.a aVarS = t.s();
            for (int i7 = 0; i7 < f5.f1611a; i7++) {
                aVarS.h(new b(i5, f5, i7, eVar, iArr[i7], z4, nVar, i6));
            }
            return aVarS.k();
        }

        private int k(int i5, boolean z4, int i6) {
            if (!q0.p(i5, this.f5498h.f5550u0)) {
                return 0;
            }
            if (!this.f5496f && !this.f5498h.f5543n0) {
                return 0;
            }
            e eVar = this.f5498h;
            if (eVar.f1673s.f1685a == 2 && !n.T(eVar, i5, this.f5597d)) {
                return 0;
            }
            if (!q0.p(i5, false) || !this.f5496f || this.f5597d.f1903i == -1) {
                return 1;
            }
            e eVar2 = this.f5498h;
            if (eVar2.f1680z || eVar2.f1679y) {
                return 1;
            }
            return ((!eVar2.f5552w0 && z4) || eVar2.f1673s.f1685a == 2 || (i5 & i6) == 0) ? 1 : 2;
        }

        @Override // a1.n.i
        public int a() {
            return this.f5495e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            L lE = (this.f5496f && this.f5499i) ? n.f5487k : n.f5487k.e();
            m mVarF = m.j().g(this.f5499i, bVar.f5499i).f(Integer.valueOf(this.f5501k), Integer.valueOf(bVar.f5501k), L.c().e()).d(this.f5500j, bVar.f5500j).d(this.f5502l, bVar.f5502l).g(this.f5507q, bVar.f5507q).g(this.f5504n, bVar.f5504n).f(Integer.valueOf(this.f5505o), Integer.valueOf(bVar.f5505o), L.c().e()).d(this.f5506p, bVar.f5506p).g(this.f5496f, bVar.f5496f).f(Integer.valueOf(this.f5511u), Integer.valueOf(bVar.f5511u), L.c().e());
            if (this.f5498h.f1679y) {
                mVarF = mVarF.f(Integer.valueOf(this.f5510t), Integer.valueOf(bVar.f5510t), n.f5487k.e());
            }
            m mVarF2 = mVarF.g(this.f5512v, bVar.f5512v).g(this.f5513w, bVar.f5513w).f(Integer.valueOf(this.f5508r), Integer.valueOf(bVar.f5508r), lE).f(Integer.valueOf(this.f5509s), Integer.valueOf(bVar.f5509s), lE);
            if (G.c(this.f5497g, bVar.f5497g)) {
                mVarF2 = mVarF2.f(Integer.valueOf(this.f5510t), Integer.valueOf(bVar.f5510t), lE);
            }
            return mVarF2.i();
        }

        @Override // a1.n.i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean b(b bVar) {
            int i5;
            String str;
            int i6;
            if (!this.f5498h.f5546q0 && ((i6 = this.f5597d.f1884B) == -1 || i6 != bVar.f5597d.f1884B)) {
                return false;
            }
            if (!this.f5503m && ((str = this.f5597d.f1908n) == null || !TextUtils.equals(str, bVar.f5597d.f1908n))) {
                return false;
            }
            e eVar = this.f5498h;
            if (!eVar.f5545p0 && ((i5 = this.f5597d.f1885C) == -1 || i5 != bVar.f5597d.f1885C)) {
                return false;
            }
            if (eVar.f5547r0) {
                return true;
            }
            return this.f5512v == bVar.f5512v && this.f5513w == bVar.f5513w;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class c extends i<c> implements Comparable<c> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5515f;

        public c(int i5, F f5, int i6, e eVar, int i7) {
            super(i5, f5, i6);
            this.f5514e = q0.p(i7, eVar.f5550u0) ? 1 : 0;
            this.f5515f = this.f5597d.d();
        }

        public static int g(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static t<c> j(int i5, F f5, e eVar, int[] iArr) {
            t.a aVarS = t.s();
            for (int i6 = 0; i6 < f5.f1611a; i6++) {
                aVarS.h(new c(i5, f5, i6, eVar, iArr[i6]));
            }
            return aVarS.k();
        }

        @Override // a1.n.i
        public int a() {
            return this.f5514e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f5515f, cVar.f5515f);
        }

        @Override // a1.n.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean b(c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f5516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5517b;

        public d(r rVar, int i5) {
            this.f5516a = (rVar.f1899e & 1) != 0;
            this.f5517b = q0.p(i5, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return m.j().g(this.f5517b, dVar.f5517b).g(this.f5516a, dVar.f5516a).i();
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    public static final class e extends H {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public static final e f5518A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        @Deprecated
        public static final e f5519B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        private static final String f5520C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        private static final String f5521D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        private static final String f5522E0;

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        private static final String f5523F0;

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        private static final String f5524G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        private static final String f5525H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        private static final String f5526I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        private static final String f5527J0;

        /* JADX INFO: renamed from: K0, reason: collision with root package name */
        private static final String f5528K0;

        /* JADX INFO: renamed from: L0, reason: collision with root package name */
        private static final String f5529L0;

        /* JADX INFO: renamed from: M0, reason: collision with root package name */
        private static final String f5530M0;

        /* JADX INFO: renamed from: N0, reason: collision with root package name */
        private static final String f5531N0;

        /* JADX INFO: renamed from: O0, reason: collision with root package name */
        private static final String f5532O0;

        /* JADX INFO: renamed from: P0, reason: collision with root package name */
        private static final String f5533P0;

        /* JADX INFO: renamed from: Q0, reason: collision with root package name */
        private static final String f5534Q0;

        /* JADX INFO: renamed from: R0, reason: collision with root package name */
        private static final String f5535R0;

        /* JADX INFO: renamed from: S0, reason: collision with root package name */
        private static final String f5536S0;

        /* JADX INFO: renamed from: T0, reason: collision with root package name */
        private static final String f5537T0;

        /* JADX INFO: renamed from: U0, reason: collision with root package name */
        private static final String f5538U0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final boolean f5539j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public final boolean f5540k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public final boolean f5541l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final boolean f5542m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public final boolean f5543n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final boolean f5544o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final boolean f5545p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final boolean f5546q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final boolean f5547r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final boolean f5548s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final boolean f5549t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final boolean f5550u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final boolean f5551v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f5552w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f5553x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private final SparseArray<Map<v, f>> f5554y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private final SparseBooleanArray f5555z0;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        public static final class a extends H.c {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private boolean f5556C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private boolean f5557D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            private boolean f5558E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private boolean f5559F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private boolean f5560G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            private boolean f5561H;

            /* JADX INFO: renamed from: I, reason: collision with root package name */
            private boolean f5562I;

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            private boolean f5563J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            private boolean f5564K;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            private boolean f5565L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            private boolean f5566M;

            /* JADX INFO: renamed from: N, reason: collision with root package name */
            private boolean f5567N;

            /* JADX INFO: renamed from: O, reason: collision with root package name */
            private boolean f5568O;

            /* JADX INFO: renamed from: P, reason: collision with root package name */
            private boolean f5569P;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            private boolean f5570Q;

            /* JADX INFO: renamed from: R, reason: collision with root package name */
            private final SparseArray<Map<v, f>> f5571R;

            /* JADX INFO: renamed from: S, reason: collision with root package name */
            private final SparseBooleanArray f5572S;

            private static SparseArray<Map<v, f>> f0(SparseArray<Map<v, f>> sparseArray) {
                SparseArray<Map<v, f>> sparseArray2 = new SparseArray<>();
                for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                    sparseArray2.put(sparseArray.keyAt(i5), new HashMap(sparseArray.valueAt(i5)));
                }
                return sparseArray2;
            }

            private void g0() {
                this.f5556C = true;
                this.f5557D = false;
                this.f5558E = true;
                this.f5559F = false;
                this.f5560G = true;
                this.f5561H = false;
                this.f5562I = false;
                this.f5563J = false;
                this.f5564K = false;
                this.f5565L = true;
                this.f5566M = true;
                this.f5567N = true;
                this.f5568O = false;
                this.f5569P = true;
                this.f5570Q = false;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public e C() {
                return new e(this);
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public a D(int i5) {
                super.D(i5);
                return this;
            }

            protected a h0(H h5) {
                super.F(h5);
                return this;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public a G(int i5) {
                super.G(i5);
                return this;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public a H(K0.G g5) {
                super.H(g5);
                return this;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
            public a I(Context context) {
                super.I(context);
                return this;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public a J(int i5, boolean z4) {
                super.J(i5, z4);
                return this;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public a K(int i5, int i6, boolean z4) {
                super.K(i5, i6, z4);
                return this;
            }

            @Override // K0.H.c
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public a L(Context context, boolean z4) {
                super.L(context, z4);
                return this;
            }

            @Deprecated
            public a() {
                this.f5571R = new SparseArray<>();
                this.f5572S = new SparseBooleanArray();
                g0();
            }

            public a(Context context) {
                super(context);
                this.f5571R = new SparseArray<>();
                this.f5572S = new SparseBooleanArray();
                g0();
            }

            private a(e eVar) {
                super(eVar);
                this.f5556C = eVar.f5539j0;
                this.f5557D = eVar.f5540k0;
                this.f5558E = eVar.f5541l0;
                this.f5559F = eVar.f5542m0;
                this.f5560G = eVar.f5543n0;
                this.f5561H = eVar.f5544o0;
                this.f5562I = eVar.f5545p0;
                this.f5563J = eVar.f5546q0;
                this.f5564K = eVar.f5547r0;
                this.f5565L = eVar.f5548s0;
                this.f5566M = eVar.f5549t0;
                this.f5567N = eVar.f5550u0;
                this.f5568O = eVar.f5551v0;
                this.f5569P = eVar.f5552w0;
                this.f5570Q = eVar.f5553x0;
                this.f5571R = f0(eVar.f5554y0);
                this.f5572S = eVar.f5555z0.clone();
            }
        }

        static {
            e eVarC = new a().C();
            f5518A0 = eVarC;
            f5519B0 = eVarC;
            f5520C0 = G.y0(1000);
            f5521D0 = G.y0(1001);
            f5522E0 = G.y0(1002);
            f5523F0 = G.y0(1003);
            f5524G0 = G.y0(1004);
            f5525H0 = G.y0(1005);
            f5526I0 = G.y0(1006);
            f5527J0 = G.y0(1007);
            f5528K0 = G.y0(1008);
            f5529L0 = G.y0(1009);
            f5530M0 = G.y0(1010);
            f5531N0 = G.y0(1011);
            f5532O0 = G.y0(1012);
            f5533P0 = G.y0(1013);
            f5534Q0 = G.y0(1014);
            f5535R0 = G.y0(1015);
            f5536S0 = G.y0(1016);
            f5537T0 = G.y0(1017);
            f5538U0 = G.y0(1018);
        }

        private static boolean d(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i5 = 0; i5 < size; i5++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i5)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean e(SparseArray<Map<v, f>> sparseArray, SparseArray<Map<v, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i5 = 0; i5 < size; i5++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i5));
                if (iIndexOfKey < 0 || !f(sparseArray.valueAt(i5), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean f(Map<v, f> map, Map<v, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<v, f> entry : map.entrySet()) {
                v key = entry.getKey();
                if (!map2.containsKey(key) || !G.c(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static e h(Context context) {
            return new a(context).C();
        }

        @Override // K0.H
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.f5539j0 == eVar.f5539j0 && this.f5540k0 == eVar.f5540k0 && this.f5541l0 == eVar.f5541l0 && this.f5542m0 == eVar.f5542m0 && this.f5543n0 == eVar.f5543n0 && this.f5544o0 == eVar.f5544o0 && this.f5545p0 == eVar.f5545p0 && this.f5546q0 == eVar.f5546q0 && this.f5547r0 == eVar.f5547r0 && this.f5548s0 == eVar.f5548s0 && this.f5549t0 == eVar.f5549t0 && this.f5550u0 == eVar.f5550u0 && this.f5551v0 == eVar.f5551v0 && this.f5552w0 == eVar.f5552w0 && this.f5553x0 == eVar.f5553x0 && d(this.f5555z0, eVar.f5555z0) && e(this.f5554y0, eVar.f5554y0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // K0.H
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a();
        }

        @Override // K0.H
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f5539j0 ? 1 : 0)) * 31) + (this.f5540k0 ? 1 : 0)) * 31) + (this.f5541l0 ? 1 : 0)) * 31) + (this.f5542m0 ? 1 : 0)) * 31) + (this.f5543n0 ? 1 : 0)) * 31) + (this.f5544o0 ? 1 : 0)) * 31) + (this.f5545p0 ? 1 : 0)) * 31) + (this.f5546q0 ? 1 : 0)) * 31) + (this.f5547r0 ? 1 : 0)) * 31) + (this.f5548s0 ? 1 : 0)) * 31) + (this.f5549t0 ? 1 : 0)) * 31) + (this.f5550u0 ? 1 : 0)) * 31) + (this.f5551v0 ? 1 : 0)) * 31) + (this.f5552w0 ? 1 : 0)) * 31) + (this.f5553x0 ? 1 : 0);
        }

        public boolean i(int i5) {
            return this.f5555z0.get(i5);
        }

        @Deprecated
        public f j(int i5, v vVar) {
            Map<v, f> map = this.f5554y0.get(i5);
            if (map != null) {
                return map.get(vVar);
            }
            return null;
        }

        @Deprecated
        public boolean k(int i5, v vVar) {
            Map<v, f> map = this.f5554y0.get(i5);
            return map != null && map.containsKey(vVar);
        }

        private e(a aVar) {
            super(aVar);
            this.f5539j0 = aVar.f5556C;
            this.f5540k0 = aVar.f5557D;
            this.f5541l0 = aVar.f5558E;
            this.f5542m0 = aVar.f5559F;
            this.f5543n0 = aVar.f5560G;
            this.f5544o0 = aVar.f5561H;
            this.f5545p0 = aVar.f5562I;
            this.f5546q0 = aVar.f5563J;
            this.f5547r0 = aVar.f5564K;
            this.f5548s0 = aVar.f5565L;
            this.f5549t0 = aVar.f5566M;
            this.f5550u0 = aVar.f5567N;
            this.f5551v0 = aVar.f5568O;
            this.f5552w0 = aVar.f5569P;
            this.f5553x0 = aVar.f5570Q;
            this.f5554y0 = aVar.f5571R;
            this.f5555z0 = aVar.f5572S;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    public static final class f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f5573d = G.y0(0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f5574e = G.y0(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f5575f = G.y0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f5577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5578c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.f5576a == fVar.f5576a && Arrays.equals(this.f5577b, fVar.f5577b) && this.f5578c == fVar.f5578c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f5576a * 31) + Arrays.hashCode(this.f5577b)) * 31) + this.f5578c;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f5579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f5581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Spatializer$OnSpatializerStateChangedListener f5582d;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f5583a;

            a(n nVar) {
                this.f5583a = nVar;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z4) {
                this.f5583a.Q();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z4) {
                this.f5583a.Q();
            }
        }

        private g(Spatializer spatializer) {
            this.f5579a = spatializer;
            this.f5580b = spatializer.getImmersiveAudioLevel() != 0;
        }

        public static g g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new g(audioManager.getSpatializer());
        }

        public boolean a(C0396c c0396c, r rVar) {
            int iL = G.L(("audio/eac3-joc".equals(rVar.f1908n) && rVar.f1884B == 16) ? 12 : rVar.f1884B);
            if (iL == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iL);
            int i5 = rVar.f1885C;
            if (i5 != -1) {
                channelMask.setSampleRate(i5);
            }
            return this.f5579a.canBeSpatialized(c0396c.a().f1788a, channelMask.build());
        }

        public void b(n nVar, Looper looper) {
            if (this.f5582d == null && this.f5581c == null) {
                this.f5582d = new a(nVar);
                Handler handler = new Handler(looper);
                this.f5581c = handler;
                Spatializer spatializer = this.f5579a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new z(handler), this.f5582d);
            }
        }

        public boolean c() {
            return this.f5579a.isAvailable();
        }

        public boolean d() {
            return this.f5579a.isEnabled();
        }

        public boolean e() {
            return this.f5580b;
        }

        public void f() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f5582d;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f5581c == null) {
                return;
            }
            this.f5579a.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) G.h(this.f5581c)).removeCallbacksAndMessages(null);
            this.f5581c = null;
            this.f5582d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class h extends i<h> implements Comparable<h> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5585e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f5586f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f5587g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f5588h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f5589i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f5590j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5591k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f5592l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final boolean f5593m;

        public h(int i5, F f5, int i6, e eVar, int i7, String str) {
            int iG;
            super(i5, f5, i6);
            int i8 = 0;
            this.f5586f = q0.p(i7, false);
            int i9 = this.f5597d.f1899e & (~eVar.f1676v);
            this.f5587g = (i9 & 1) != 0;
            this.f5588h = (i9 & 2) != 0;
            t<String> tVarC = eVar.f1674t.isEmpty() ? t.C("") : eVar.f1674t;
            int i10 = 0;
            while (true) {
                if (i10 >= tVarC.size()) {
                    i10 = Integer.MAX_VALUE;
                    iG = 0;
                    break;
                } else {
                    iG = n.G(this.f5597d, (String) tVarC.get(i10), eVar.f1677w);
                    if (iG > 0) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f5589i = i10;
            this.f5590j = iG;
            int iK = n.K(this.f5597d.f1900f, eVar.f1675u);
            this.f5591k = iK;
            this.f5593m = (this.f5597d.f1900f & 1088) != 0;
            int iG2 = n.G(this.f5597d, str, n.S(str) == null);
            this.f5592l = iG2;
            boolean z4 = iG > 0 || (eVar.f1674t.isEmpty() && iK > 0) || this.f5587g || (this.f5588h && iG2 > 0);
            if (q0.p(i7, eVar.f5550u0) && z4) {
                i8 = 1;
            }
            this.f5585e = i8;
        }

        public static int g(List<h> list, List<h> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static t<h> j(int i5, F f5, e eVar, int[] iArr, String str) {
            t.a aVarS = t.s();
            for (int i6 = 0; i6 < f5.f1611a; i6++) {
                aVarS.h(new h(i5, f5, i6, eVar, iArr[i6], str));
            }
            return aVarS.k();
        }

        @Override // a1.n.i
        public int a() {
            return this.f5585e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            m mVarD = m.j().g(this.f5586f, hVar.f5586f).f(Integer.valueOf(this.f5589i), Integer.valueOf(hVar.f5589i), L.c().e()).d(this.f5590j, hVar.f5590j).d(this.f5591k, hVar.f5591k).g(this.f5587g, hVar.f5587g).f(Boolean.valueOf(this.f5588h), Boolean.valueOf(hVar.f5588h), this.f5590j == 0 ? L.c() : L.c().e()).d(this.f5592l, hVar.f5592l);
            if (this.f5591k == 0) {
                mVarD = mVarD.h(this.f5593m, hVar.f5593m);
            }
            return mVarD.i();
        }

        @Override // a1.n.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean b(h hVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static abstract class i<T extends i<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F f5595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final r f5597d;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        public interface a<T extends i<T>> {
            List<T> a(int i5, F f5, int[] iArr);
        }

        public i(int i5, F f5, int i6) {
            this.f5594a = i5;
            this.f5595b = f5;
            this.f5596c = i6;
            this.f5597d = f5.a(i6);
        }

        public abstract int a();

        public abstract boolean b(T t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class j extends i<j> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f5598e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final e f5599f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f5600g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f5601h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f5602i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f5603j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5604k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f5605l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f5606m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f5607n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f5608o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f5609p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f5610q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f5611r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f5612s;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public j(int i5, F f5, int i6, e eVar, int i7, int i8, boolean z4) {
            boolean z5;
            boolean z6;
            r rVar;
            int i9;
            int i10;
            int i11;
            r rVar2;
            int i12;
            int i13;
            int i14;
            super(i5, f5, i6);
            this.f5599f = eVar;
            int i15 = eVar.f5541l0 ? 24 : 16;
            this.f5608o = eVar.f5540k0 && (i8 & i15) != 0;
            if (!z4 || (((i12 = (rVar2 = this.f5597d).f1914t) != -1 && i12 > eVar.f1655a) || ((i13 = rVar2.f1915u) != -1 && i13 > eVar.f1656b))) {
                z5 = false;
            } else {
                float f6 = rVar2.f1916v;
                if ((f6 == -1.0f || f6 <= eVar.f1657c) && ((i14 = rVar2.f1903i) == -1 || i14 <= eVar.f1658d)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            this.f5598e = z5;
            if (!z4 || (((i9 = (rVar = this.f5597d).f1914t) != -1 && i9 < eVar.f1659e) || ((i10 = rVar.f1915u) != -1 && i10 < eVar.f1660f))) {
                z6 = false;
            } else {
                float f7 = rVar.f1916v;
                if ((f7 == -1.0f || f7 >= eVar.f1661g) && ((i11 = rVar.f1903i) == -1 || i11 >= eVar.f1662h)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            this.f5600g = z6;
            this.f5601h = q0.p(i7, false);
            r rVar3 = this.f5597d;
            float f8 = rVar3.f1916v;
            this.f5602i = f8 != -1.0f && f8 >= 10.0f;
            this.f5603j = rVar3.f1903i;
            this.f5604k = rVar3.d();
            this.f5606m = n.K(this.f5597d.f1900f, eVar.f1667m);
            int i16 = this.f5597d.f1900f;
            this.f5607n = i16 == 0 || (i16 & 1) != 0;
            int i17 = 0;
            while (true) {
                if (i17 >= eVar.f1666l.size()) {
                    i17 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f5597d.f1908n;
                if (str != null && str.equals(eVar.f1666l.get(i17))) {
                    break;
                } else {
                    i17++;
                }
            }
            this.f5605l = i17;
            this.f5610q = q0.n(i7) == 128;
            this.f5611r = q0.I(i7) == 64;
            this.f5612s = n.L(this.f5597d.f1908n);
            this.f5609p = n(i7, i15);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int j(j jVar, j jVar2) {
            m mVarG = m.j().g(jVar.f5601h, jVar2.f5601h).d(jVar.f5606m, jVar2.f5606m).g(jVar.f5607n, jVar2.f5607n).g(jVar.f5602i, jVar2.f5602i).g(jVar.f5598e, jVar2.f5598e).g(jVar.f5600g, jVar2.f5600g).f(Integer.valueOf(jVar.f5605l), Integer.valueOf(jVar2.f5605l), L.c().e()).g(jVar.f5610q, jVar2.f5610q).g(jVar.f5611r, jVar2.f5611r);
            if (jVar.f5610q && jVar.f5611r) {
                mVarG = mVarG.d(jVar.f5612s, jVar2.f5612s);
            }
            return mVarG.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int k(j jVar, j jVar2) {
            L lE = (jVar.f5598e && jVar.f5601h) ? n.f5487k : n.f5487k.e();
            m mVarJ = m.j();
            if (jVar.f5599f.f1679y) {
                mVarJ = mVarJ.f(Integer.valueOf(jVar.f5603j), Integer.valueOf(jVar2.f5603j), n.f5487k.e());
            }
            return mVarJ.f(Integer.valueOf(jVar.f5604k), Integer.valueOf(jVar2.f5604k), lE).f(Integer.valueOf(jVar.f5603j), Integer.valueOf(jVar2.f5603j), lE).i();
        }

        public static int l(List<j> list, List<j> list2) {
            return m.j().f((j) Collections.max(list, new Comparator() { // from class: a1.v
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: a1.v
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: a1.v
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }).d(list.size(), list2.size()).f((j) Collections.max(list, new Comparator() { // from class: a1.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.k((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: a1.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.k((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: a1.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.k((n.j) obj, (n.j) obj2);
                }
            }).i();
        }

        public static t<j> m(int i5, F f5, e eVar, int[] iArr, int i6) {
            int iH = n.H(f5, eVar.f1663i, eVar.f1664j, eVar.f1665k);
            t.a aVarS = t.s();
            for (int i7 = 0; i7 < f5.f1611a; i7++) {
                int iD = f5.a(i7).d();
                aVarS.h(new j(i5, f5, i7, eVar, iArr[i7], i6, iH == Integer.MAX_VALUE || (iD != -1 && iD <= iH)));
            }
            return aVarS.k();
        }

        private int n(int i5, int i6) {
            if ((this.f5597d.f1900f & 16384) != 0 || !q0.p(i5, this.f5599f.f5550u0)) {
                return 0;
            }
            if (!this.f5598e && !this.f5599f.f5539j0) {
                return 0;
            }
            if (!q0.p(i5, false) || !this.f5600g || !this.f5598e || this.f5597d.f1903i == -1) {
                return 1;
            }
            e eVar = this.f5599f;
            return (eVar.f1680z || eVar.f1679y || (i5 & i6) == 0) ? 1 : 2;
        }

        @Override // a1.n.i
        public int a() {
            return this.f5609p;
        }

        @Override // a1.n.i
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean b(j jVar) {
            if (!this.f5608o && !G.c(this.f5597d.f1908n, jVar.f5597d.f1908n)) {
                return false;
            }
            if (this.f5599f.f5542m0) {
                return true;
            }
            return this.f5610q == jVar.f5610q && this.f5611r == jVar.f5611r;
        }
    }

    public n(Context context) {
        this(context, new C0763a.b());
    }

    private static void D(z.a aVar, e eVar, x.a[] aVarArr) {
        int iD = aVar.d();
        for (int i5 = 0; i5 < iD; i5++) {
            v vVarF = aVar.f(i5);
            if (eVar.k(i5, vVarF)) {
                f fVarJ = eVar.j(i5, vVarF);
                aVarArr[i5] = (fVarJ == null || fVarJ.f5577b.length == 0) ? null : new x.a(vVarF.b(fVarJ.f5576a), fVarJ.f5577b, fVarJ.f5578c);
            }
        }
    }

    private static void E(z.a aVar, H h5, x.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i5 = 0; i5 < iD; i5++) {
            F(aVar.f(i5), h5, map);
        }
        F(aVar.h(), h5, map);
        for (int i6 = 0; i6 < iD; i6++) {
            K0.G g5 = (K0.G) map.get(Integer.valueOf(aVar.e(i6)));
            if (g5 != null) {
                aVarArr[i6] = (g5.f1619b.isEmpty() || aVar.f(i6).d(g5.f1618a) == -1) ? null : new x.a(g5.f1618a, y5.f.m(g5.f1619b));
            }
        }
    }

    private static void F(v vVar, H h5, Map<Integer, K0.G> map) {
        K0.G g5;
        for (int i5 = 0; i5 < vVar.f5326a; i5++) {
            K0.G g6 = (K0.G) h5.f1653A.get(vVar.b(i5));
            if (g6 != null && ((g5 = map.get(Integer.valueOf(g6.a()))) == null || (g5.f1619b.isEmpty() && !g6.f1619b.isEmpty()))) {
                map.put(Integer.valueOf(g6.a()), g6);
            }
        }
    }

    protected static int G(r rVar, String str, boolean z4) {
        if (!TextUtils.isEmpty(str) && str.equals(rVar.f1898d)) {
            return 4;
        }
        String strS = S(str);
        String strS2 = S(rVar.f1898d);
        if (strS2 == null || strS == null) {
            return (z4 && strS2 == null) ? 1 : 0;
        }
        if (strS2.startsWith(strS) || strS.startsWith(strS2)) {
            return 3;
        }
        return G.b1(strS2, "-")[0].equals(G.b1(strS, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int H(F f5, int i5, int i6, boolean z4) {
        int i7;
        int i8 = Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE && i6 != Integer.MAX_VALUE) {
            for (int i9 = 0; i9 < f5.f1611a; i9++) {
                r rVarA = f5.a(i9);
                int i10 = rVarA.f1914t;
                if (i10 > 0 && (i7 = rVarA.f1915u) > 0) {
                    Point pointI = I(z4, i5, i6, i10, i7);
                    int i11 = rVarA.f1914t;
                    int i12 = rVarA.f1915u;
                    int i13 = i11 * i12;
                    if (i11 >= ((int) (pointI.x * 0.98f)) && i12 >= ((int) (pointI.y * 0.98f)) && i13 < i8) {
                        i8 = i13;
                    }
                }
            }
        }
        return i8;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    private static Point I(boolean z4, int i5, int i6, int i7, int i8) {
        if (z4) {
            if ((i7 > i8) == (i5 > i6)) {
                i6 = i5;
                i5 = i6;
            }
        } else {
            i6 = i5;
            i5 = i6;
        }
        int i9 = i7 * i5;
        int i10 = i8 * i6;
        return i9 >= i10 ? new Point(i6, G.j(i10, i7)) : new Point(G.j(i9, i8), i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int K(int i5, int i6) {
        if (i5 == 0 || i5 != i6) {
            return Integer.bitCount(i5 & i6);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int L(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean M(r rVar) {
        boolean z4;
        g gVar;
        g gVar2;
        synchronized (this.f5488d) {
            try {
                if (this.f5492h.f5549t0 && !this.f5491g && rVar.f1884B > 2 && (!N(rVar) || (G.f3052a >= 32 && (gVar2 = this.f5493i) != null && gVar2.e()))) {
                    z4 = G.f3052a >= 32 && (gVar = this.f5493i) != null && gVar.e() && this.f5493i.c() && this.f5493i.d() && this.f5493i.a(this.f5494j, rVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    private static boolean N(r rVar) {
        String str = rVar.f1908n;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    private static void O(e eVar, z.a aVar, int[][][] iArr, p[] pVarArr, x[] xVarArr) {
        int i5 = -1;
        boolean z4 = false;
        int i6 = 0;
        for (int i7 = 0; i7 < aVar.d(); i7++) {
            int iE = aVar.e(i7);
            x xVar = xVarArr[i7];
            if (iE != 1 && xVar != null) {
                return;
            }
            if (iE == 1 && xVar != null && xVar.length() == 1) {
                if (T(eVar, iArr[i7][aVar.f(i7).d(xVar.d())][xVar.b(0)], xVar.n())) {
                    i6++;
                    i5 = i7;
                }
            }
        }
        if (i6 == 1) {
            int i8 = eVar.f1673s.f1686b ? 1 : 2;
            p pVar = pVarArr[i5];
            if (pVar != null && pVar.f3817b) {
                z4 = true;
            }
            pVarArr[i5] = new p(i8, z4);
        }
    }

    private static void P(z.a aVar, int[][][] iArr, p[] pVarArr, x[] xVarArr) {
        boolean z4;
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        while (true) {
            if (i7 >= aVar.d()) {
                z4 = true;
                break;
            }
            int iE = aVar.e(i7);
            x xVar = xVarArr[i7];
            if ((iE == 1 || iE == 2) && xVar != null && U(iArr[i7], aVar.f(i7), xVar)) {
                if (iE == 1) {
                    if (i6 != -1) {
                        z4 = false;
                        break;
                    }
                    i6 = i7;
                } else {
                    if (i5 != -1) {
                        z4 = false;
                        break;
                    }
                    i5 = i7;
                }
            }
            i7++;
        }
        if (z4 && ((i6 == -1 || i5 == -1) ? false : true)) {
            p pVar = new p(0, true);
            pVarArr[i6] = pVar;
            pVarArr[i5] = pVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        boolean z4;
        g gVar;
        synchronized (this.f5488d) {
            try {
                z4 = this.f5492h.f5549t0 && !this.f5491g && G.f3052a >= 32 && (gVar = this.f5493i) != null && gVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            f();
        }
    }

    private void R(p0 p0Var) {
        boolean z4;
        synchronized (this.f5488d) {
            z4 = this.f5492h.f5553x0;
        }
        if (z4) {
            g(p0Var);
        }
    }

    protected static String S(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean T(e eVar, int i5, r rVar) {
        if (q0.B(i5) == 0) {
            return false;
        }
        if (eVar.f1673s.f1687c && (q0.B(i5) & 2048) == 0) {
            return false;
        }
        if (eVar.f1673s.f1686b) {
            boolean z4 = (rVar.f1887E == 0 && rVar.f1888F == 0) ? false : true;
            boolean z5 = (q0.B(i5) & 1024) != 0;
            if (z4 && !z5) {
                return false;
            }
        }
        return true;
    }

    private static boolean U(int[][] iArr, v vVar, x xVar) {
        if (xVar == null) {
            return false;
        }
        int iD = vVar.d(xVar.d());
        for (int i5 = 0; i5 < xVar.length(); i5++) {
            if (q0.u(iArr[iD][xVar.b(i5)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private <T extends i<T>> Pair<x.a, Integer> a0(int i5, z.a aVar, int[][][] iArr, i.a<T> aVar2, Comparator<List<T>> comparator) {
        int i6;
        t tVarC;
        z.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar3.d();
        int i7 = 0;
        while (i7 < iD) {
            if (i5 == aVar3.e(i7)) {
                v vVarF = aVar3.f(i7);
                for (int i8 = 0; i8 < vVarF.f5326a; i8++) {
                    F fB = vVarF.b(i8);
                    List<T> listA = aVar2.a(i7, fB, iArr[i7][i8]);
                    boolean[] zArr = new boolean[fB.f1611a];
                    int i9 = 0;
                    while (i9 < fB.f1611a) {
                        T t5 = listA.get(i9);
                        int iA = t5.a();
                        if (zArr[i9] || iA == 0) {
                            i6 = iD;
                        } else {
                            if (iA == 1) {
                                tVarC = t.C(t5);
                            } else {
                                t arrayList2 = new ArrayList();
                                arrayList2.add(t5);
                                int i10 = i9 + 1;
                                while (i10 < fB.f1611a) {
                                    T t6 = listA.get(i10);
                                    int i11 = iD;
                                    if (t6.a() == 2 && t5.b(t6)) {
                                        arrayList2.add(t6);
                                        zArr[i10] = true;
                                    }
                                    i10++;
                                    iD = i11;
                                }
                                tVarC = arrayList2;
                            }
                            i6 = iD;
                            arrayList.add(tVarC);
                        }
                        i9++;
                        iD = i6;
                    }
                }
            }
            i7++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i12 = 0; i12 < list.size(); i12++) {
            iArr2[i12] = ((i) list.get(i12)).f5596c;
        }
        i iVar = (i) list.get(0);
        return Pair.create(new x.a(iVar.f5595b, iArr2), Integer.valueOf(iVar.f5594a));
    }

    private void c0(e eVar) {
        boolean zEquals;
        C0574a.e(eVar);
        synchronized (this.f5488d) {
            zEquals = this.f5492h.equals(eVar);
            this.f5492h = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.f5549t0 && this.f5489e == null) {
            N0.m.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    public static /* synthetic */ List t(final n nVar, e eVar, boolean z4, int[] iArr, int i5, F f5, int[] iArr2) {
        nVar.getClass();
        return b.j(i5, f5, eVar, iArr2, z4, new u5.n() { // from class: a1.m
            public final boolean apply(Object obj) {
                return this.f5486a.M((r) obj);
            }
        }, iArr[i5]);
    }

    public static /* synthetic */ int v(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    @Override // p002a1.C
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public e c() {
        e eVar;
        synchronized (this.f5488d) {
            eVar = this.f5492h;
        }
        return eVar;
    }

    protected x.a[] V(z.a aVar, int[][][] iArr, int[] iArr2, e eVar) throws ExoPlaybackException {
        int iD = aVar.d();
        x.a[] aVarArr = new x.a[iD];
        Pair<x.a, Integer> pairB0 = b0(aVar, iArr, iArr2, eVar);
        String str = null;
        Pair<x.a, Integer> pairX = (eVar.f1678x || pairB0 == null) ? X(aVar, iArr, eVar) : null;
        if (pairX != null) {
            aVarArr[((Integer) pairX.second).intValue()] = (x.a) pairX.first;
        } else if (pairB0 != null) {
            aVarArr[((Integer) pairB0.second).intValue()] = (x.a) pairB0.first;
        }
        Pair<x.a, Integer> pairW = W(aVar, iArr, iArr2, eVar);
        if (pairW != null) {
            aVarArr[((Integer) pairW.second).intValue()] = (x.a) pairW.first;
        }
        if (pairW != null) {
            Object obj = pairW.first;
            str = ((x.a) obj).f5613a.a(((x.a) obj).f5614b[0]).f1898d;
        }
        Pair<x.a, Integer> pairZ = Z(aVar, iArr, eVar, str);
        if (pairZ != null) {
            aVarArr[((Integer) pairZ.second).intValue()] = (x.a) pairZ.first;
        }
        for (int i5 = 0; i5 < iD; i5++) {
            int iE = aVar.e(i5);
            if (iE != 2 && iE != 1 && iE != 3 && iE != 4) {
                aVarArr[i5] = Y(iE, aVar.f(i5), iArr[i5], eVar);
            }
        }
        return aVarArr;
    }

    protected Pair<x.a, Integer> W(z.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws ExoPlaybackException {
        final boolean z4 = false;
        for (int i5 = 0; i5 < aVar.d(); i5++) {
            if (2 == aVar.e(i5) && aVar.f(i5).f5326a > 0) {
                z4 = true;
                break;
            }
        }
        return a0(1, aVar, iArr, new i.a() { // from class: a1.g
            @Override // a1.n.i.a
            public final List a(int i6, F f5, int[] iArr3) {
                return n.t(this.f5478a, eVar, z4, iArr2, i6, f5, iArr3);
            }
        }, new Comparator() { // from class: a1.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.b.g((List) obj, (List) obj2);
            }
        });
    }

    protected Pair<x.a, Integer> X(z.a aVar, int[][][] iArr, final e eVar) throws ExoPlaybackException {
        if (eVar.f1673s.f1685a == 2) {
            return null;
        }
        return a0(4, aVar, iArr, new i.a() { // from class: a1.e
            @Override // a1.n.i.a
            public final List a(int i5, F f5, int[] iArr2) {
                return n.c.j(i5, f5, eVar, iArr2);
            }
        }, new Comparator() { // from class: a1.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.c.g((List) obj, (List) obj2);
            }
        });
    }

    protected x.a Y(int i5, v vVar, int[][] iArr, e eVar) throws ExoPlaybackException {
        if (eVar.f1673s.f1685a == 2) {
            return null;
        }
        int i6 = 0;
        F f5 = null;
        d dVar = null;
        for (int i7 = 0; i7 < vVar.f5326a; i7++) {
            F fB = vVar.b(i7);
            int[] iArr2 = iArr[i7];
            for (int i8 = 0; i8 < fB.f1611a; i8++) {
                if (q0.p(iArr2[i8], eVar.f5550u0)) {
                    d dVar2 = new d(fB.a(i8), iArr2[i8]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        f5 = fB;
                        i6 = i8;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (f5 == null) {
            return null;
        }
        return new x.a(f5, i6);
    }

    protected Pair<x.a, Integer> Z(z.a aVar, int[][][] iArr, final e eVar, final String str) throws ExoPlaybackException {
        if (eVar.f1673s.f1685a == 2) {
            return null;
        }
        return a0(3, aVar, iArr, new i.a() { // from class: a1.k
            @Override // a1.n.i.a
            public final List a(int i5, F f5, int[] iArr2) {
                return n.h.j(i5, f5, eVar, iArr2, str);
            }
        }, new Comparator() { // from class: a1.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.h.g((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.q0.a
    public void a(p0 p0Var) {
        R(p0Var);
    }

    protected Pair<x.a, Integer> b0(z.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws ExoPlaybackException {
        if (eVar.f1673s.f1685a == 2) {
            return null;
        }
        return a0(2, aVar, iArr, new i.a() { // from class: a1.i
            @Override // a1.n.i.a
            public final List a(int i5, F f5, int[] iArr3) {
                return n.j.m(i5, f5, eVar, iArr3, iArr2[i5]);
            }
        }, new Comparator() { // from class: a1.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.j.l((List) obj, (List) obj2);
            }
        });
    }

    @Override // p002a1.C
    public boolean h() {
        return true;
    }

    @Override // p002a1.C
    public void j() {
        g gVar;
        synchronized (this.f5488d) {
            try {
                if (G.f3052a >= 32 && (gVar = this.f5493i) != null) {
                    gVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.j();
    }

    @Override // p002a1.C
    public void l(C0396c c0396c) {
        boolean zEquals;
        synchronized (this.f5488d) {
            zEquals = this.f5494j.equals(c0396c);
            this.f5494j = c0396c;
        }
        if (zEquals) {
            return;
        }
        Q();
    }

    @Override // p002a1.C
    public void m(H h5) {
        if (h5 instanceof e) {
            c0((e) h5);
        }
        c0(new e.a().h0(h5).C());
    }

    @Override // p002a1.z
    protected final Pair<p[], x[]> q(z.a aVar, int[][][] iArr, int[] iArr2, androidx.media3.exoplayer.source.r.b bVar, E e5) throws ExoPlaybackException {
        e eVar;
        g gVar;
        synchronized (this.f5488d) {
            try {
                eVar = this.f5492h;
                if (eVar.f5549t0 && G.f3052a >= 32 && (gVar = this.f5493i) != null) {
                    gVar.b(this, (Looper) C0574a.i(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iD = aVar.d();
        x.a[] aVarArrV = V(aVar, iArr, iArr2, eVar);
        E(aVar, eVar, aVarArrV);
        D(aVar, eVar, aVarArrV);
        for (int i5 = 0; i5 < iD; i5++) {
            int iE = aVar.e(i5);
            if (eVar.i(i5) || eVar.f1654B.contains(Integer.valueOf(iE))) {
                aVarArrV[i5] = null;
            }
        }
        x[] xVarArrA = this.f5490f.a(aVarArrV, b(), bVar, e5);
        p[] pVarArr = new p[iD];
        for (int i6 = 0; i6 < iD; i6++) {
            pVarArr[i6] = (eVar.i(i6) || eVar.f1654B.contains(Integer.valueOf(aVar.e(i6))) || (aVar.e(i6) != -2 && xVarArrA[i6] == null)) ? null : p.f3815c;
        }
        if (eVar.f5551v0) {
            P(aVar, iArr, pVarArr, xVarArrA);
        }
        if (eVar.f1673s.f1685a != 0) {
            O(eVar, aVar, iArr, pVarArr, xVarArrA);
        }
        return Pair.create(pVarArr, xVarArrA);
    }

    public n(Context context, x.b bVar) {
        this(context, e.h(context), bVar);
    }

    public n(Context context, H h5, x.b bVar) {
        this(h5, bVar, context);
    }

    private n(H h5, x.b bVar, Context context) {
        this.f5488d = new Object();
        this.f5489e = context != null ? context.getApplicationContext() : null;
        this.f5490f = bVar;
        if (h5 instanceof e) {
            this.f5492h = (e) h5;
        } else {
            this.f5492h = (context == null ? e.f5518A0 : e.h(context)).a().h0(h5).C();
        }
        this.f5494j = C0396c.f1776g;
        boolean z4 = context != null && G.G0(context);
        this.f5491g = z4;
        if (!z4 && context != null && G.f3052a >= 32) {
            this.f5493i = g.g(context);
        }
        if (this.f5492h.f5549t0 && context == null) {
            N0.m.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Override // p002a1.C
    public q0.a d() {
        return this;
    }
}
