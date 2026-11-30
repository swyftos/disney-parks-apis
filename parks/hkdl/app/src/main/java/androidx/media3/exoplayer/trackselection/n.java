package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.media3.exoplayer.h2;
import androidx.media3.exoplayer.i2;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.common.collect.i1;
import com.google.common.collect.j0;
import f6.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import x5.e0;
import x5.f0;
import x5.g0;
import z5.t0;
import z6.d0;
import z6.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class n extends u implements i2.a {
    private static final i1<Integer> l = i1.b(new Comparator() { // from class: androidx.media3.exoplayer.trackselection.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return n.w((Integer) obj, (Integer) obj2);
        }
    });
    private final Object d;
    public final Context e;
    private final r.b f;
    private e g;
    private Thread h;
    private h i;
    private x5.c j;
    private Boolean k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends j<b> implements Comparable<b> {
        private final int e;
        private final boolean f;
        private final String g;
        private final e h;
        private final boolean i;
        private final int j;
        private final int k;
        private final int l;
        private final int m;
        private final boolean n;
        private final boolean o;
        private final int p;
        private final int q;
        private final boolean r;
        private final int s;
        private final int t;
        private final int u;
        private final int v;
        private final boolean w;
        private final boolean x;
        private final boolean y;

        public b(int i, e0 e0Var, int i2, e eVar, int i3, boolean z, com.google.common.base.q<androidx.media3.common.a> qVar, int i4) {
            int i5;
            int iL;
            int iL2;
            super(i, e0Var, i2);
            this.h = eVar;
            int i10 = eVar.G0 ? 24 : 16;
            this.n = eVar.C0 && (i4 & i10) != 0;
            this.g = n.Y(this.d.d);
            this.i = i2.B(i3, false);
            int i11 = 0;
            while (true) {
                i5 = Integer.MAX_VALUE;
                if (i11 >= ((g0) eVar).q.size()) {
                    iL = 0;
                    i11 = Integer.MAX_VALUE;
                    break;
                } else {
                    iL = n.L(this.d, (String) ((g0) eVar).q.get(i11), false);
                    if (iL > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.k = i11;
            this.j = iL;
            this.l = n.P(this.d.f, ((g0) eVar).s);
            this.m = n.K(this.d, ((g0) eVar).r);
            androidx.media3.common.a aVar = this.d;
            int i12 = aVar.f;
            this.o = i12 == 0 || (i12 & 1) != 0;
            this.r = (aVar.e & 1) != 0;
            this.y = n.T(aVar);
            androidx.media3.common.a aVar2 = this.d;
            int i13 = aVar2.G;
            this.s = i13;
            this.t = aVar2.H;
            int i14 = aVar2.j;
            this.u = i14;
            this.f = (i14 == -1 || i14 <= ((g0) eVar).u) && (i13 == -1 || i13 <= ((g0) eVar).t) && qVar.apply(aVar2);
            String[] strArrS0 = t0.s0();
            int i15 = 0;
            while (true) {
                if (i15 >= strArrS0.length) {
                    iL2 = 0;
                    i15 = Integer.MAX_VALUE;
                    break;
                } else {
                    iL2 = n.L(this.d, strArrS0[i15], false);
                    if (iL2 > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.p = i15;
            this.q = iL2;
            for (int i16 = 0; i16 < ((g0) eVar).v.size(); i16++) {
                String str = this.d.o;
                if (str != null && str.equals(((g0) eVar).v.get(i16))) {
                    i5 = i16;
                    break;
                }
            }
            this.v = i5;
            this.w = i2.A(i3) == 128;
            this.x = i2.r(i3) == 64;
            this.e = g(i3, z, i10);
        }

        public static int d(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static j0<b> f(int i, e0 e0Var, e eVar, int[] iArr, boolean z, com.google.common.base.q<androidx.media3.common.a> qVar, int i2) {
            j0.a aVarM = j0.m();
            for (int i3 = 0; i3 < e0Var.a; i3++) {
                aVarM.i(new b(i, e0Var, i3, eVar, iArr[i3], z, qVar, i2));
            }
            return aVarM.m();
        }

        private int g(int i, boolean z, int i2) {
            if (!i2.B(i, this.h.I0)) {
                return 0;
            }
            if (!this.f && !this.h.B0) {
                return 0;
            }
            e eVar = this.h;
            if (((g0) eVar).w.a == 2 && !n.Z(eVar, i, this.d)) {
                return 0;
            }
            if (!i2.B(i, false) || !this.f || this.d.j == -1) {
                return 1;
            }
            e eVar2 = this.h;
            if (((g0) eVar2).G || ((g0) eVar2).F) {
                return 1;
            }
            return ((!eVar2.K0 && z) || ((g0) eVar2).w.a == 2 || (i & i2) == 0) ? 1 : 2;
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        public int b() {
            return this.e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            i1 i1VarI = (this.f && this.i) ? n.l : n.l.i();
            com.google.common.collect.u uVarG = com.google.common.collect.u.k().h(this.i, bVar.i).g(Integer.valueOf(this.k), Integer.valueOf(bVar.k), i1.d().i()).d(this.j, bVar.j).d(this.l, bVar.l).g(Integer.valueOf(this.m), Integer.valueOf(bVar.m), i1.d().i()).h(this.r, bVar.r).h(this.o, bVar.o).g(Integer.valueOf(this.p), Integer.valueOf(bVar.p), i1.d().i()).d(this.q, bVar.q).h(this.f, bVar.f).g(Integer.valueOf(this.v), Integer.valueOf(bVar.v), i1.d().i());
            if (((g0) this.h).F) {
                uVarG = uVarG.g(Integer.valueOf(this.u), Integer.valueOf(bVar.u), n.l.i());
            }
            com.google.common.collect.u uVarG2 = uVarG.h(this.w, bVar.w).h(this.x, bVar.x).h(this.y, bVar.y).g(Integer.valueOf(this.s), Integer.valueOf(bVar.s), i1VarI).g(Integer.valueOf(this.t), Integer.valueOf(bVar.t), i1VarI);
            if (Objects.equals(this.g, bVar.g)) {
                uVarG2 = uVarG2.g(Integer.valueOf(this.u), Integer.valueOf(bVar.u), i1VarI);
            }
            return uVarG2.j();
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean c(b bVar) {
            int i;
            String str;
            int i2;
            if (!this.h.E0 && ((i2 = this.d.G) == -1 || i2 != bVar.d.G)) {
                return false;
            }
            if (!this.n && ((str = this.d.o) == null || !TextUtils.equals(str, bVar.d.o))) {
                return false;
            }
            e eVar = this.h;
            if (!eVar.D0 && ((i = this.d.H) == -1 || i != bVar.d.H)) {
                return false;
            }
            if (eVar.F0) {
                return true;
            }
            return this.w == bVar.w && this.x == bVar.x;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends j<c> implements Comparable<c> {
        private final int e;
        private final int f;

        public c(int i, e0 e0Var, int i2, e eVar, int i3) {
            super(i, e0Var, i2);
            this.e = i2.B(i3, eVar.I0) ? 1 : 0;
            this.f = this.d.e();
        }

        public static int d(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static j0<c> f(int i, e0 e0Var, e eVar, int[] iArr) {
            j0.a aVarM = j0.m();
            for (int i2 = 0; i2 < e0Var.a; i2++) {
                aVarM.i(new c(i, e0Var, i2, eVar, iArr[i2]));
            }
            return aVarM.m();
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        public int b() {
            return this.e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f, cVar.f);
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean c(c cVar) {
            return false;
        }
    }

    private static final class d implements Comparable<d> {
        private final boolean a;
        private final boolean b;

        public d(androidx.media3.common.a aVar, int i) {
            this.a = (aVar.e & 1) != 0;
            this.b = i2.B(i, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return com.google.common.collect.u.k().h(this.b, dVar.b).h(this.a, dVar.a).j();
        }
    }

    public static final class e extends g0 {
        public static final e O0;

        @Deprecated
        public static final e P0;
        private static final String Q0;
        private static final String R0;
        private static final String S0;
        private static final String T0;
        private static final String U0;
        private static final String V0;
        private static final String W0;
        private static final String X0;
        private static final String Y0;
        private static final String Z0;
        private static final String a1;
        private static final String b1;
        private static final String c1;
        private static final String d1;
        private static final String e1;
        private static final String f1;
        private static final String g1;
        private static final String h1;
        private static final String i1;
        public final boolean A0;
        public final boolean B0;
        public final boolean C0;
        public final boolean D0;
        public final boolean E0;
        public final boolean F0;
        public final boolean G0;
        public final boolean H0;
        public final boolean I0;
        public final boolean J0;
        public final boolean K0;
        public final boolean L0;
        private final SparseArray<Map<l1, g>> M0;
        private final SparseBooleanArray N0;
        public final boolean x0;
        public final boolean y0;
        public final boolean z0;

        public static final class a extends g0.c {
            private boolean J;
            private boolean K;
            private boolean L;
            private boolean M;
            private boolean N;
            private boolean O;
            private boolean P;
            private boolean Q;
            private boolean R;
            private boolean S;
            private boolean T;
            private boolean U;
            private boolean V;
            private boolean W;
            private boolean X;
            private final SparseArray<Map<l1, g>> Y;
            private final SparseBooleanArray Z;

            private static SparseArray<Map<l1, g>> s0(SparseArray<Map<l1, g>> sparseArray) {
                SparseArray<Map<l1, g>> sparseArray2 = new SparseArray<>();
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
                }
                return sparseArray2;
            }

            private void t0() {
                this.J = true;
                this.K = false;
                this.L = true;
                this.M = false;
                this.N = true;
                this.O = false;
                this.P = false;
                this.Q = false;
                this.R = false;
                this.S = true;
                this.T = true;
                this.U = true;
                this.V = false;
                this.W = true;
                this.X = false;
            }

            /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
            public a T(String str) {
                super.T(str);
                return this;
            }

            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public a U(String... strArr) {
                super.U(strArr);
                return this;
            }

            /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
            public a V(int i) {
                super.V(i);
                return this;
            }

            public a D0(int i, boolean z) {
                if (this.Z.get(i) == z) {
                    return this;
                }
                if (z) {
                    this.Z.put(i, true);
                    return this;
                }
                this.Z.delete(i);
                return this;
            }

            @Deprecated
            public a E0(int i, l1 l1Var, g gVar) {
                Map<l1, g> map = this.Y.get(i);
                if (map == null) {
                    map = new HashMap<>();
                    this.Y.put(i, map);
                }
                if (map.containsKey(l1Var) && Objects.equals(map.get(l1Var), gVar)) {
                    return this;
                }
                map.put(l1Var, gVar);
                return this;
            }

            /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
            public a W(int i, boolean z) {
                super.W(i, z);
                return this;
            }

            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            public e J() {
                return new e(this);
            }

            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public a K(e0 e0Var) {
                super.K(e0Var);
                return this;
            }

            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public a L(int i) {
                super.L(i);
                return this;
            }

            @Deprecated
            public a r0(int i) {
                Map<l1, g> map = this.Y.get(i);
                if (map != null && !map.isEmpty()) {
                    this.Y.remove(i);
                }
                return this;
            }

            protected a u0(g0 g0Var) {
                super.O(g0Var);
                return this;
            }

            public a v0(boolean z) {
                this.T = z;
                return this;
            }

            /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
            public a P(Set<Integer> set) {
                super.P(set);
                return this;
            }

            public a x0(boolean z) {
                super.Q(z);
                return this;
            }

            /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
            public a R(int i) {
                super.R(i);
                return this;
            }

            /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
            public a S(f0 f0Var) {
                super.S(f0Var);
                return this;
            }

            public a() {
                this.Y = new SparseArray<>();
                this.Z = new SparseBooleanArray();
                t0();
            }

            private a(e eVar) {
                super(eVar);
                this.J = eVar.x0;
                this.K = eVar.y0;
                this.L = eVar.z0;
                this.M = eVar.A0;
                this.N = eVar.B0;
                this.O = eVar.C0;
                this.P = eVar.D0;
                this.Q = eVar.E0;
                this.R = eVar.F0;
                this.S = eVar.G0;
                this.T = eVar.H0;
                this.U = eVar.I0;
                this.V = eVar.J0;
                this.W = eVar.K0;
                this.X = eVar.L0;
                this.Y = s0(eVar.M0);
                this.Z = eVar.N0.clone();
            }
        }

        static {
            e eVarJ = new a().J();
            O0 = eVarJ;
            P0 = eVarJ;
            Q0 = t0.F0(1000);
            R0 = t0.F0(1001);
            S0 = t0.F0(1002);
            T0 = t0.F0(1003);
            U0 = t0.F0(1004);
            V0 = t0.F0(1005);
            W0 = t0.F0(1006);
            X0 = t0.F0(1007);
            Y0 = t0.F0(1008);
            Z0 = t0.F0(1009);
            a1 = t0.F0(1010);
            b1 = t0.F0(1011);
            c1 = t0.F0(1012);
            d1 = t0.F0(1013);
            e1 = t0.F0(1014);
            f1 = t0.F0(1015);
            g1 = t0.F0(1016);
            h1 = t0.F0(1017);
            i1 = t0.F0(1018);
        }

        private static boolean d(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean e(SparseArray<Map<l1, g>> sparseArray, SparseArray<Map<l1, g>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !f(sparseArray.valueAt(i), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean f(Map<l1, g> map, Map<l1, g> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<l1, g> entry : map.entrySet()) {
                l1 key = entry.getKey();
                if (!map2.containsKey(key) || !Objects.equals(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        @Deprecated
        public static e h(Context context) {
            return O0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.x0 == eVar.x0 && this.y0 == eVar.y0 && this.z0 == eVar.z0 && this.A0 == eVar.A0 && this.B0 == eVar.B0 && this.C0 == eVar.C0 && this.D0 == eVar.D0 && this.E0 == eVar.E0 && this.F0 == eVar.F0 && this.G0 == eVar.G0 && this.H0 == eVar.H0 && this.I0 == eVar.I0 && this.J0 == eVar.J0 && this.K0 == eVar.K0 && this.L0 == eVar.L0 && d(this.N0, eVar.N0) && e(this.M0, eVar.M0)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a();
        }

        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.x0 ? 1 : 0)) * 31) + (this.y0 ? 1 : 0)) * 31) + (this.z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + (this.B0 ? 1 : 0)) * 31) + (this.C0 ? 1 : 0)) * 31) + (this.D0 ? 1 : 0)) * 31) + (this.E0 ? 1 : 0)) * 31) + (this.F0 ? 1 : 0)) * 31) + (this.G0 ? 1 : 0)) * 31) + (this.H0 ? 1 : 0)) * 31) + (this.I0 ? 1 : 0)) * 31) + (this.J0 ? 1 : 0)) * 31) + (this.K0 ? 1 : 0)) * 31) + (this.L0 ? 1 : 0);
        }

        public boolean i(int i) {
            return this.N0.get(i);
        }

        @Deprecated
        public g j(int i, l1 l1Var) {
            Map<l1, g> map = this.M0.get(i);
            if (map != null) {
                return map.get(l1Var);
            }
            return null;
        }

        @Deprecated
        public boolean k(int i, l1 l1Var) {
            Map<l1, g> map = this.M0.get(i);
            return map != null && map.containsKey(l1Var);
        }

        private e(a aVar) {
            super(aVar);
            this.x0 = aVar.J;
            this.y0 = aVar.K;
            this.z0 = aVar.L;
            this.A0 = aVar.M;
            this.B0 = aVar.N;
            this.C0 = aVar.O;
            this.D0 = aVar.P;
            this.E0 = aVar.Q;
            this.F0 = aVar.R;
            this.G0 = aVar.S;
            this.H0 = aVar.T;
            this.I0 = aVar.U;
            this.J0 = aVar.V;
            this.K0 = aVar.W;
            this.L0 = aVar.X;
            this.M0 = aVar.Y;
            this.N0 = aVar.Z;
        }
    }

    @Deprecated
    public static final class f extends g0.c {
        private final e.a J = new e.a();

        public f(Context context) {
        }

        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public e J() {
            return this.J.J();
        }

        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public f K(e0 e0Var) {
            this.J.K(e0Var);
            return this;
        }

        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public f L(int i) {
            this.J.L(i);
            return this;
        }

        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public f P(Set<Integer> set) {
            this.J.P(set);
            return this;
        }

        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public f R(int i) {
            this.J.R(i);
            return this;
        }

        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public f S(f0 f0Var) {
            this.J.S(f0Var);
            return this;
        }

        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public f T(String str) {
            this.J.T(str);
            return this;
        }

        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public f U(String... strArr) {
            this.J.U(strArr);
            return this;
        }

        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public f V(int i) {
            this.J.V(i);
            return this;
        }

        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public f W(int i, boolean z) {
            this.J.W(i, z);
            return this;
        }
    }

    public static final class g {
        private static final String e = t0.F0(0);
        private static final String f = t0.F0(1);
        private static final String g = t0.F0(2);
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;

        public g(int i, int... iArr) {
            this(i, iArr, 0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && g.class == obj.getClass()) {
                g gVar = (g) obj;
                if (this.a == gVar.a && Arrays.equals(this.b, gVar.b) && this.d == gVar.d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.d;
        }

        public g(int i, int[] iArr, int i2) {
            this.a = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.b = iArrCopyOf;
            this.c = iArr.length;
            this.d = i2;
            Arrays.sort(iArrCopyOf);
        }
    }

    private static class h {
        private final Spatializer a;
        private final boolean b;
        private final Handler c;
        private final Spatializer.OnSpatializerStateChangedListener d;

        class a implements Spatializer.OnSpatializerStateChangedListener {
            final /* synthetic */ n a;

            a(n nVar) {
                this.a = nVar;
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
                this.a.W();
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
                this.a.W();
            }
        }

        public h(Context context, n nVar, Boolean bool) {
            AudioManager audioManagerC = context == null ? null : androidx.media3.common.audio.j.c(context);
            if (audioManagerC == null || (bool != null && bool.booleanValue())) {
                this.a = null;
                this.b = false;
                this.c = null;
                this.d = null;
                return;
            }
            Spatializer spatializer = audioManagerC.getSpatializer();
            this.a = spatializer;
            this.b = spatializer.getImmersiveAudioLevel() != 0;
            a aVar = new a(nVar);
            this.d = aVar;
            Handler handler = new Handler((Looper) com.google.common.base.p.s(Looper.myLooper()));
            this.c = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new h6.g0(handler), aVar);
        }

        public boolean a(x5.c cVar, androidx.media3.common.a aVar) {
            int i;
            if (Objects.equals(aVar.o, "audio/eac3-joc")) {
                i = aVar.G;
                if (i == 16) {
                    i = 12;
                }
            } else if (Objects.equals(aVar.o, "audio/iamf")) {
                i = aVar.G;
                if (i == -1) {
                    i = 6;
                }
            } else if (Objects.equals(aVar.o, "audio/ac4")) {
                i = aVar.G;
                if (i == 18 || i == 21) {
                    i = 24;
                }
            } else {
                i = aVar.G;
            }
            int iM = t0.M(i);
            if (iM == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM);
            int i2 = aVar.H;
            if (i2 != -1) {
                channelMask.setSampleRate(i2);
            }
            return o.a(com.google.common.base.p.s(this.a)).canBeSpatialized(cVar.a(), channelMask.build());
        }

        public boolean b() {
            return o.a(com.google.common.base.p.s(this.a)).isAvailable();
        }

        public boolean c() {
            return o.a(com.google.common.base.p.s(this.a)).isEnabled();
        }

        public boolean d() {
            return this.b;
        }

        public void e() {
            Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener;
            Spatializer spatializer = this.a;
            if (spatializer == null || (onSpatializerStateChangedListener = this.d) == null || this.c == null) {
                return;
            }
            spatializer.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
            this.c.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class i extends j<i> implements Comparable<i> {
        private final int e;
        private final boolean f;
        private final boolean g;
        private final boolean h;
        private final int i;
        private final int j;
        private final int k;
        private final int l;
        private final int m;
        private final boolean n;

        public i(int i, e0 e0Var, int i2, e eVar, int i3, String str, String str2) {
            int iL;
            super(i, e0Var, i2);
            int i4 = 0;
            this.f = i2.B(i3, false);
            int i5 = this.d.e & (~((g0) eVar).C);
            this.g = (i5 & 1) != 0;
            this.h = (i5 & 2) != 0;
            j0 j0VarX = str2 != null ? j0.x(str2) : ((g0) eVar).y.isEmpty() ? j0.x("") : ((g0) eVar).y;
            int i10 = 0;
            while (true) {
                if (i10 >= j0VarX.size()) {
                    iL = 0;
                    i10 = Integer.MAX_VALUE;
                    break;
                } else {
                    iL = n.L(this.d, (String) j0VarX.get(i10), ((g0) eVar).D);
                    if (iL > 0) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.i = i10;
            this.j = iL;
            int iP = n.P(this.d.f, str2 != null ? 1088 : ((g0) eVar).A);
            this.k = iP;
            androidx.media3.common.a aVar = this.d;
            this.n = (1088 & aVar.f) != 0;
            int iK = n.K(aVar, ((g0) eVar).z);
            this.l = iK;
            int iL2 = n.L(this.d, str, n.Y(str) == null);
            this.m = iL2;
            boolean z = iL > 0 || (((g0) eVar).y.isEmpty() && iP > 0) || ((((g0) eVar).y.isEmpty() && iK != Integer.MAX_VALUE) || this.g || ((this.h && iL2 > 0) || ((g0) eVar).x));
            if (i2.B(i3, eVar.I0) && z) {
                i4 = 1;
            }
            this.e = i4;
        }

        public static int d(List<i> list, List<i> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static j0<i> f(int i, e0 e0Var, e eVar, int[] iArr, String str, String str2) {
            j0.a aVarM = j0.m();
            for (int i2 = 0; i2 < e0Var.a; i2++) {
                aVarM.i(new i(i, e0Var, i2, eVar, iArr[i2], str, str2));
            }
            return aVarM.m();
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        public int b() {
            return this.e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(i iVar) {
            com.google.common.collect.u uVarD = com.google.common.collect.u.k().h(this.f, iVar.f).g(Integer.valueOf(this.i), Integer.valueOf(iVar.i), i1.d().i()).d(this.j, iVar.j).d(this.k, iVar.k).g(Integer.valueOf(this.l), Integer.valueOf(iVar.l), i1.d().i()).h(this.g, iVar.g).g(Boolean.valueOf(this.h), Boolean.valueOf(iVar.h), this.j == 0 ? i1.d() : i1.d().i()).d(this.m, iVar.m);
            if (this.k == 0) {
                uVarD = uVarD.i(this.n, iVar.n);
            }
            return uVarD.j();
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean c(i iVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class j<T extends j<T>> {
        public final int a;
        public final e0 b;
        public final int c;
        public final androidx.media3.common.a d;

        public interface a<T extends j<T>> {
            List<T> a(int i, e0 e0Var, int[] iArr);
        }

        public j(int i, e0 e0Var, int i2) {
            this.a = i;
            this.b = e0Var;
            this.c = i2;
            this.d = e0Var.a(i2);
        }

        public abstract int b();

        public abstract boolean c(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k extends j<k> {
        private final boolean e;
        private final e f;
        private final boolean g;
        private final boolean h;
        private final boolean i;
        private final int j;
        private final int k;
        private final int l;
        private final int m;
        private final int n;
        private final int o;
        private final int p;
        private final boolean q;
        private final int r;
        private final boolean s;
        private final int t;
        private final boolean u;
        private final boolean v;
        private final int w;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public k(int i, e0 e0Var, int i2, e eVar, int i3, String str, int i4, boolean z) {
            boolean z2;
            boolean z3;
            int i5;
            int iL;
            androidx.media3.common.a aVar;
            int i10;
            int i11;
            int i12;
            androidx.media3.common.a aVar2;
            int i13;
            int i14;
            int i15;
            super(i, e0Var, i2);
            this.f = eVar;
            int i16 = eVar.z0 ? 24 : 16;
            this.s = eVar.y0 && (i4 & i16) != 0;
            if (!z || (((i13 = (aVar2 = this.d).v) != -1 && i13 > ((g0) eVar).a) || ((i14 = aVar2.w) != -1 && i14 > ((g0) eVar).b))) {
                z2 = false;
            } else {
                float f = aVar2.z;
                if ((f == -1.0f || f <= ((g0) eVar).c) && ((i15 = aVar2.j) == -1 || i15 <= ((g0) eVar).d)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            this.e = z2;
            if (!z || (((i10 = (aVar = this.d).v) != -1 && i10 < ((g0) eVar).e) || ((i11 = aVar.w) != -1 && i11 < ((g0) eVar).f))) {
                z3 = false;
            } else {
                float f2 = aVar.z;
                if ((f2 == -1.0f || f2 >= ((g0) eVar).g) && ((i12 = aVar.j) == -1 || i12 >= ((g0) eVar).h)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.g = z3;
            this.h = i2.B(i3, false);
            androidx.media3.common.a aVar3 = this.d;
            float f3 = aVar3.z;
            this.i = f3 != -1.0f && f3 >= 10.0f;
            this.j = aVar3.j;
            this.k = aVar3.e();
            int i17 = 0;
            while (true) {
                i5 = Integer.MAX_VALUE;
                if (i17 >= ((g0) eVar).o.size()) {
                    i17 = Integer.MAX_VALUE;
                    iL = 0;
                    break;
                } else {
                    iL = n.L(this.d, (String) ((g0) eVar).o.get(i17), false);
                    if (iL > 0) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            this.m = i17;
            this.n = iL;
            this.o = n.P(this.d.f, ((g0) eVar).p);
            int i18 = this.d.f;
            this.q = i18 == 0 || (i18 & 1) != 0;
            this.r = n.L(this.d, str, n.Y(str) == null);
            for (int i19 = 0; i19 < ((g0) eVar).m.size(); i19++) {
                String str2 = this.d.o;
                if (str2 != null && str2.equals(((g0) eVar).m.get(i19))) {
                    i5 = i19;
                    break;
                }
            }
            this.l = i5;
            this.p = n.K(this.d, ((g0) eVar).n);
            this.u = i2.A(i3) == 128;
            this.v = i2.r(i3) == 64;
            this.w = n.Q(this.d.o);
            this.t = l(i3, i16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int f(k kVar, k kVar2) {
            com.google.common.collect.u uVarH = com.google.common.collect.u.k().h(kVar.h, kVar2.h).g(Integer.valueOf(kVar.m), Integer.valueOf(kVar2.m), i1.d().i()).d(kVar.n, kVar2.n).d(kVar.o, kVar2.o).g(Integer.valueOf(kVar.p), Integer.valueOf(kVar2.p), i1.d().i()).h(kVar.q, kVar2.q).d(kVar.r, kVar2.r).h(kVar.i, kVar2.i).h(kVar.e, kVar2.e).h(kVar.g, kVar2.g).g(Integer.valueOf(kVar.l), Integer.valueOf(kVar2.l), i1.d().i()).h(kVar.u, kVar2.u).h(kVar.v, kVar2.v);
            if (kVar.u && kVar.v) {
                uVarH = uVarH.d(kVar.w, kVar2.w);
            }
            return uVarH.j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int g(k kVar, k kVar2) {
            i1 i1VarI = (kVar.e && kVar.h) ? n.l : n.l.i();
            com.google.common.collect.u uVarK = com.google.common.collect.u.k();
            if (((g0) kVar.f).F) {
                uVarK = uVarK.g(Integer.valueOf(kVar.j), Integer.valueOf(kVar2.j), n.l.i());
            }
            return uVarK.g(Integer.valueOf(kVar.k), Integer.valueOf(kVar2.k), i1VarI).g(Integer.valueOf(kVar.j), Integer.valueOf(kVar2.j), i1VarI).j();
        }

        public static int h(List<k> list, List<k> list2) {
            return com.google.common.collect.u.k().g((k) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.k.f((n.k) obj, (n.k) obj2);
                }
            }), (k) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.k.f((n.k) obj, (n.k) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.k.f((n.k) obj, (n.k) obj2);
                }
            }).d(list.size(), list2.size()).g((k) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.q
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.k.g((n.k) obj, (n.k) obj2);
                }
            }), (k) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.q
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.k.g((n.k) obj, (n.k) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.q
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.k.g((n.k) obj, (n.k) obj2);
                }
            }).j();
        }

        public static j0<k> j(int i, e0 e0Var, e eVar, int[] iArr, String str, int i2, Point point) {
            int iM = n.M(e0Var, point != null ? point.x : ((g0) eVar).i, point != null ? point.y : ((g0) eVar).j, ((g0) eVar).l);
            j0.a aVarM = j0.m();
            for (int i3 = 0; i3 < e0Var.a; i3++) {
                int iE = e0Var.a(i3).e();
                aVarM.i(new k(i, e0Var, i3, eVar, iArr[i3], str, i2, iM == Integer.MAX_VALUE || (iE != -1 && iE <= iM)));
            }
            return aVarM.m();
        }

        private int l(int i, int i2) {
            if ((this.d.f & 16384) != 0 || !i2.B(i, this.f.I0)) {
                return 0;
            }
            if (!this.e && !this.f.x0) {
                return 0;
            }
            if (!i2.B(i, false) || !this.g || !this.e || this.d.j == -1) {
                return 1;
            }
            e eVar = this.f;
            return (((g0) eVar).G || ((g0) eVar).F || (i & i2) == 0) ? 1 : 2;
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        public int b() {
            return this.t;
        }

        @Override // androidx.media3.exoplayer.trackselection.n.j
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean c(k kVar) {
            if (!this.s && !Objects.equals(this.d.o, kVar.d.o)) {
                return false;
            }
            if (this.f.A0) {
                return true;
            }
            return this.u == kVar.u && this.v == kVar.v;
        }
    }

    public n(Context context) {
        this(context, new androidx.media3.exoplayer.trackselection.a.b());
    }

    private static void G(u.a aVar, e eVar, r.a[] aVarArr) {
        int iD = aVar.d();
        for (int i2 = 0; i2 < iD; i2++) {
            l1 l1VarF = aVar.f(i2);
            if (eVar.k(i2, l1VarF)) {
                g gVarJ = eVar.j(i2, l1VarF);
                aVarArr[i2] = (gVarJ == null || gVarJ.b.length == 0) ? null : new r.a(l1VarF.b(gVarJ.a), gVarJ.b, gVarJ.d);
            }
        }
    }

    private static void H(u.a aVar, g0 g0Var, r.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < iD; i2++) {
            J(aVar.f(i2), g0Var, map);
        }
        J(aVar.h(), g0Var, map);
        for (int i3 = 0; i3 < iD; i3++) {
            f0 f0Var = (f0) map.get(Integer.valueOf(aVar.e(i3)));
            if (f0Var != null) {
                aVarArr[i3] = (f0Var.b.isEmpty() || aVar.f(i3).d(f0Var.a) == -1) ? null : new r.a(f0Var.a, com.google.common.primitives.g.p(f0Var.b));
            }
        }
    }

    private static void J(l1 l1Var, g0 g0Var, Map<Integer, f0> map) {
        f0 f0Var;
        for (int i2 = 0; i2 < l1Var.a; i2++) {
            f0 f0Var2 = (f0) g0Var.H.get(l1Var.b(i2));
            if (f0Var2 != null && ((f0Var = map.get(Integer.valueOf(f0Var2.a()))) == null || (f0Var.b.isEmpty() && !f0Var2.b.isEmpty()))) {
                map.put(Integer.valueOf(f0Var2.a()), f0Var2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int K(androidx.media3.common.a aVar, j0<String> j0Var) {
        for (int i2 = 0; i2 < j0Var.size(); i2++) {
            for (int i3 = 0; i3 < aVar.c.size(); i3++) {
                if (((x5.q) aVar.c.get(i3)).b.equals(j0Var.get(i2))) {
                    return i2;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    protected static int L(androidx.media3.common.a aVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(aVar.d)) {
            return 4;
        }
        String strY = Y(str);
        String strY2 = Y(aVar.d);
        if (strY2 == null || strY == null) {
            return (z && strY2 == null) ? 1 : 0;
        }
        if (strY2.startsWith(strY) || strY.startsWith(strY2)) {
            return 3;
        }
        return t0.w1(strY2, "-")[0].equals(t0.w1(strY, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int M(e0 e0Var, int i2, int i3, boolean z) {
        int i4;
        int i5 = Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
            for (int i10 = 0; i10 < e0Var.a; i10++) {
                androidx.media3.common.a aVarA = e0Var.a(i10);
                int i11 = aVarA.v;
                if (i11 > 0 && (i4 = aVarA.w) > 0) {
                    Point pointD = w.d(z, i2, i3, i11, i4);
                    int i12 = aVarA.v;
                    int i13 = aVarA.w;
                    int i14 = i12 * i13;
                    if (i12 >= ((int) (pointD.x * 0.98f)) && i13 >= ((int) (pointD.y * 0.98f)) && i14 < i5) {
                        i5 = i14;
                    }
                }
            }
        }
        return i5;
    }

    private static String O(Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return t0.g0(locale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int P(int i2, int i3) {
        if (i2 == 0 || i2 != i3) {
            return Integer.bitCount(i2 & i3);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int Q(String str) {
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
    public boolean R(androidx.media3.common.a aVar, e eVar) {
        int i2;
        h hVar;
        h hVar2;
        if (!eVar.H0) {
            return true;
        }
        Boolean bool = this.k;
        if ((bool != null && bool.booleanValue()) || (i2 = aVar.G) == -1 || i2 <= 2) {
            return true;
        }
        if (!S(aVar) || (Build.VERSION.SDK_INT >= 32 && (hVar2 = this.i) != null && hVar2.d())) {
            return Build.VERSION.SDK_INT >= 32 && (hVar = this.i) != null && hVar.d() && this.i.b() && this.i.c() && this.i.a(this.j, aVar);
        }
        return true;
    }

    private static boolean S(androidx.media3.common.a aVar) {
        String str = aVar.o;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean T(androidx.media3.common.a aVar) {
        String str = aVar.o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac4":
            case "audio/iamf":
                return true;
            default:
                return false;
        }
    }

    private static void U(e eVar, u.a aVar, int[][][] iArr, i0[] i0VarArr, r[] rVarArr) {
        int i2 = -1;
        boolean z = false;
        int i3 = 0;
        for (int i4 = 0; i4 < aVar.d(); i4++) {
            int iE = aVar.e(i4);
            r rVar = rVarArr[i4];
            if (iE != 1 && rVar != null) {
                return;
            }
            if (iE == 1 && rVar != null && rVar.length() == 1) {
                if (Z(eVar, iArr[i4][aVar.f(i4).d(rVar.getTrackGroup())][rVar.getIndexInTrackGroup(0)], rVar.getSelectedFormat())) {
                    i3++;
                    i2 = i4;
                }
            }
        }
        if (i3 == 1) {
            int i5 = ((g0) eVar).w.b ? 1 : 2;
            i0 i0Var = i0VarArr[i2];
            if (i0Var != null && i0Var.b) {
                z = true;
            }
            i0VarArr[i2] = new i0(i5, z);
        }
    }

    private static void V(u.a aVar, int[][][] iArr, i0[] i0VarArr, r[] rVarArr) {
        boolean z;
        int i2 = -1;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            if (i4 >= aVar.d()) {
                z = true;
                break;
            }
            int iE = aVar.e(i4);
            r rVar = rVarArr[i4];
            if ((iE == 1 || iE == 2) && rVar != null && a0(iArr[i4], aVar.f(i4), rVar)) {
                if (iE == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i4;
                }
            }
            i4++;
        }
        if (z && ((i3 == -1 || i2 == -1) ? false : true)) {
            i0 i0Var = new i0(0, true);
            i0VarArr[i3] = i0Var;
            i0VarArr[i2] = i0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        boolean z;
        h hVar;
        synchronized (this.d) {
            try {
                z = this.g.H0 && Build.VERSION.SDK_INT >= 32 && (hVar = this.i) != null && hVar.d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            f();
        }
    }

    private void X(h2 h2Var) {
        boolean z;
        synchronized (this.d) {
            z = this.g.L0;
        }
        if (z) {
            g(h2Var);
        }
    }

    protected static String Y(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Z(e eVar, int i2, androidx.media3.common.a aVar) {
        if (i2.m(i2) == 0) {
            return false;
        }
        if (((g0) eVar).w.c && (i2.m(i2) & 2048) == 0) {
            return false;
        }
        if (((g0) eVar).w.b) {
            boolean z = (aVar.J == 0 && aVar.K == 0) ? false : true;
            boolean z2 = (i2.m(i2) & BmLocated.HALF_TOP) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    private static boolean a0(int[][] iArr, l1 l1Var, r rVar) {
        if (rVar == null) {
            return false;
        }
        int iD = l1Var.d(rVar.getTrackGroup());
        for (int i2 = 0; i2 < rVar.length(); i2++) {
            if (i2.F(iArr[iD][rVar.getIndexInTrackGroup(i2)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private <T extends j<T>> Pair<r.a, Integer> g0(int i2, u.a aVar, int[][][] iArr, j.a<T> aVar2, Comparator<List<T>> comparator) {
        int i3;
        j0 j0VarX;
        u.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar3.d();
        int i4 = 0;
        while (i4 < iD) {
            if (i2 == aVar3.e(i4)) {
                l1 l1VarF = aVar3.f(i4);
                for (int i5 = 0; i5 < l1VarF.a; i5++) {
                    e0 e0VarB = l1VarF.b(i5);
                    List<T> listA = aVar2.a(i4, e0VarB, iArr[i4][i5]);
                    boolean[] zArr = new boolean[e0VarB.a];
                    int i10 = 0;
                    while (i10 < e0VarB.a) {
                        T t = listA.get(i10);
                        int iB = t.b();
                        if (zArr[i10] || iB == 0) {
                            i3 = iD;
                        } else {
                            if (iB == 1) {
                                j0VarX = j0.x(t);
                            } else {
                                j0 arrayList2 = new ArrayList();
                                arrayList2.add(t);
                                int i11 = i10 + 1;
                                while (i11 < e0VarB.a) {
                                    T t2 = listA.get(i11);
                                    int i12 = iD;
                                    if (t2.b() == 2 && t.c(t2)) {
                                        arrayList2.add(t2);
                                        zArr[i11] = true;
                                    }
                                    i11++;
                                    iD = i12;
                                }
                                j0VarX = arrayList2;
                            }
                            i3 = iD;
                            arrayList.add(j0VarX);
                        }
                        i10++;
                        iD = i3;
                    }
                }
            }
            i4++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i13 = 0; i13 < list.size(); i13++) {
            iArr2[i13] = ((j) list.get(i13)).c;
        }
        j jVar = (j) list.get(0);
        return Pair.create(new r.a(jVar.b, iArr2), Integer.valueOf(jVar.a));
    }

    private void j0(e eVar) {
        boolean zEquals;
        com.google.common.base.p.s(eVar);
        synchronized (this.d) {
            zEquals = this.g.equals(eVar);
            this.g = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.H0 && this.e == null) {
            z5.v.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    public static /* synthetic */ List s(final n nVar, final e eVar, boolean z, int[] iArr, int i2, e0 e0Var, int[] iArr2) {
        nVar.getClass();
        return b.f(i2, e0Var, eVar, iArr2, z, new com.google.common.base.q() { // from class: androidx.media3.exoplayer.trackselection.m
            public final boolean apply(Object obj) {
                return this.a.R((androidx.media3.common.a) obj, eVar);
            }
        }, iArr[i2]);
    }

    public static /* synthetic */ int w(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public e.a I() {
        return c().a();
    }

    @Override // androidx.media3.exoplayer.trackselection.x
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public e c() {
        e eVar;
        synchronized (this.d) {
            eVar = this.g;
        }
        return eVar;
    }

    @Override // androidx.media3.exoplayer.i2.a
    public void b(h2 h2Var) {
        X(h2Var);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected r.a[] b0(u.a aVar, int[][][] iArr, int[] iArr2, e eVar) {
        String str;
        int iD = aVar.d();
        r.a[] aVarArr = new r.a[iD];
        Pair<r.a, Integer> pairC0 = c0(aVar, iArr, iArr2, eVar);
        if (pairC0 != null) {
            aVarArr[((Integer) pairC0.second).intValue()] = (r.a) pairC0.first;
        }
        if (pairC0 == null) {
            str = null;
        } else {
            Object obj = pairC0.first;
            str = ((r.a) obj).a.a(((r.a) obj).b[0]).d;
        }
        Pair<r.a, Integer> pairH0 = h0(aVar, iArr, iArr2, eVar, str);
        String str2 = str;
        Pair<r.a, Integer> pairD0 = (((g0) eVar).E || pairH0 == null) ? d0(aVar, iArr, eVar) : null;
        if (pairD0 != null) {
            aVarArr[((Integer) pairD0.second).intValue()] = (r.a) pairD0.first;
        } else if (pairH0 != null) {
            aVarArr[((Integer) pairH0.second).intValue()] = (r.a) pairH0.first;
        }
        Pair<r.a, Integer> pairF0 = f0(aVar, iArr, eVar, str2);
        if (pairF0 != null) {
            aVarArr[((Integer) pairF0.second).intValue()] = (r.a) pairF0.first;
        }
        for (int i2 = 0; i2 < iD; i2++) {
            int iE = aVar.e(i2);
            if (iE != 2 && iE != 1 && iE != 3 && iE != 4) {
                aVarArr[i2] = e0(iE, aVar.f(i2), iArr[i2], eVar);
            }
        }
        return aVarArr;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected Pair<r.a, Integer> c0(u.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) {
        final boolean z = false;
        for (int i2 = 0; i2 < aVar.d(); i2++) {
            if (2 == aVar.e(i2) && aVar.f(i2).a > 0) {
                z = true;
                break;
            }
        }
        return g0(1, aVar, iArr, new j.a() { // from class: androidx.media3.exoplayer.trackselection.i
            @Override // androidx.media3.exoplayer.trackselection.n.j.a
            public final List a(int i3, e0 e0Var, int[] iArr3) {
                return n.s(this.a, eVar, z, iArr2, i3, e0Var, iArr3);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.b.d((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.trackselection.x
    public i2.a d() {
        return this;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected Pair<r.a, Integer> d0(u.a aVar, int[][][] iArr, final e eVar) {
        if (((g0) eVar).w.a == 2) {
            return null;
        }
        return g0(4, aVar, iArr, new j.a() { // from class: androidx.media3.exoplayer.trackselection.e
            @Override // androidx.media3.exoplayer.trackselection.n.j.a
            public final List a(int i2, e0 e0Var, int[] iArr2) {
                return n.c.f(i2, e0Var, eVar, iArr2);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.c.d((List) obj, (List) obj2);
            }
        });
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected r.a e0(int i2, l1 l1Var, int[][] iArr, e eVar) {
        if (((g0) eVar).w.a == 2) {
            return null;
        }
        int i3 = 0;
        e0 e0Var = null;
        d dVar = null;
        for (int i4 = 0; i4 < l1Var.a; i4++) {
            e0 e0VarB = l1Var.b(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < e0VarB.a; i5++) {
                if (i2.B(iArr2[i5], eVar.I0)) {
                    d dVar2 = new d(e0VarB.a(i5), iArr2[i5]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        e0Var = e0VarB;
                        i3 = i5;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (e0Var == null) {
            return null;
        }
        return new r.a(e0Var, i3);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected Pair<r.a, Integer> f0(u.a aVar, int[][][] iArr, final e eVar, final String str) {
        if (((g0) eVar).w.a == 2) {
            return null;
        }
        final String strO = ((g0) eVar).B ? O(this.e) : null;
        return g0(3, aVar, iArr, new j.a() { // from class: androidx.media3.exoplayer.trackselection.k
            @Override // androidx.media3.exoplayer.trackselection.n.j.a
            public final List a(int i2, e0 e0Var, int[] iArr2) {
                return n.i.f(i2, e0Var, eVar, iArr2, str, strO);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.i.d((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.trackselection.x
    public boolean h() {
        return true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected Pair<r.a, Integer> h0(u.a aVar, int[][][] iArr, final int[] iArr2, final e eVar, final String str) {
        Context context;
        final Point pointW = null;
        if (((g0) eVar).w.a == 2) {
            return null;
        }
        if (((g0) eVar).k && (context = this.e) != null) {
            pointW = t0.W(context);
        }
        return g0(2, aVar, iArr, new j.a() { // from class: androidx.media3.exoplayer.trackselection.g
            @Override // androidx.media3.exoplayer.trackselection.n.j.a
            public final List a(int i2, e0 e0Var, int[] iArr3) {
                return n.k.j(i2, e0Var, eVar, iArr3, str, iArr2[i2], pointW);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.k.h((List) obj, (List) obj2);
            }
        });
    }

    public void i0(e.a aVar) {
        j0(aVar.J());
    }

    @Override // androidx.media3.exoplayer.trackselection.x
    public void j() {
        h hVar;
        synchronized (this.d) {
            try {
                Thread thread = this.h;
                if (thread != null) {
                    com.google.common.base.p.z(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (hVar = this.i) != null) {
            hVar.e();
            this.i = null;
        }
        super.j();
    }

    @Override // androidx.media3.exoplayer.trackselection.x
    public void l(x5.c cVar) {
        if (this.j.equals(cVar)) {
            return;
        }
        this.j = cVar;
        W();
    }

    @Override // androidx.media3.exoplayer.trackselection.x
    public void m(g0 g0Var) {
        if (g0Var instanceof e) {
            j0((e) g0Var);
        }
        j0(new e.a().u0(g0Var).J());
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.trackselection.u
    protected final Pair<i0[], r[]> r(u.a aVar, int[][][] iArr, int[] iArr2, d0.b bVar, x5.d0 d0Var) {
        e eVar;
        Context context;
        synchronized (this.d) {
            this.h = Thread.currentThread();
            eVar = this.g;
        }
        if (this.k == null && (context = this.e) != null) {
            this.k = Boolean.valueOf(t0.O0(context));
        }
        if (eVar.H0 && Build.VERSION.SDK_INT >= 32 && this.i == null) {
            this.i = new h(this.e, this, this.k);
        }
        int iD = aVar.d();
        r.a[] aVarArrB0 = b0(aVar, iArr, iArr2, eVar);
        H(aVar, eVar, aVarArrB0);
        G(aVar, eVar, aVarArrB0);
        for (int i2 = 0; i2 < iD; i2++) {
            int iE = aVar.e(i2);
            if (eVar.i(i2) || ((g0) eVar).I.contains(Integer.valueOf(iE))) {
                aVarArrB0[i2] = null;
            }
        }
        r[] rVarArrCreateTrackSelections = this.f.createTrackSelections(aVarArrB0, a(), bVar, d0Var);
        i0[] i0VarArr = new i0[iD];
        for (int i3 = 0; i3 < iD; i3++) {
            i0VarArr[i3] = (eVar.i(i3) || ((g0) eVar).I.contains(Integer.valueOf(aVar.e(i3))) || (aVar.e(i3) != -2 && rVarArrCreateTrackSelections[i3] == null)) ? null : i0.c;
        }
        if (eVar.J0) {
            V(aVar, iArr, i0VarArr, rVarArrCreateTrackSelections);
        }
        if (((g0) eVar).w.a != 0) {
            U(eVar, aVar, iArr, i0VarArr, rVarArrCreateTrackSelections);
        }
        return Pair.create(i0VarArr, rVarArrCreateTrackSelections);
    }

    public n(Context context, r.b bVar) {
        this(context, e.O0, bVar);
    }

    @Deprecated
    public n(g0 g0Var, r.b bVar) {
        this(g0Var, bVar, (Context) null);
    }

    public n(Context context, g0 g0Var, r.b bVar) {
        this(g0Var, bVar, context);
    }

    private n(g0 g0Var, r.b bVar, Context context) {
        this.d = new Object();
        this.e = context != null ? context.getApplicationContext() : null;
        this.f = bVar;
        if (g0Var instanceof e) {
            this.g = (e) g0Var;
        } else {
            this.g = e.O0.a().u0(g0Var).J();
        }
        this.j = x5.c.i;
        if (this.g.H0 && context == null) {
            z5.v.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }
}
