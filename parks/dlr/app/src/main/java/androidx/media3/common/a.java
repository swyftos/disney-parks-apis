package androidx.media3.common;

import android.text.TextUtils;
import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.s;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import e6.f;
import e6.g;
import e6.q;
import e6.u;
import e6.v;
import h6.q0;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    public final int A;
    public final float B;
    public final byte[] C;
    public final int D;
    public final g E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    private int Q;
    public final String a;
    public final String b;
    public final List<q> c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final String k;
    public final u l;
    public final Object m;
    public final String n;
    public final String o;
    public final int p;
    public final int q;
    public final List<byte[]> r;
    public final DrmInitData s;
    public final long t;
    public final boolean u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final float z;
    private static final a R = new b().P();
    private static final String S = q0.F0(0);
    private static final String T = q0.F0(1);
    private static final String U = q0.F0(2);
    private static final String V = q0.F0(3);
    private static final String W = q0.F0(4);
    private static final String X = q0.F0(5);
    private static final String Y = q0.F0(6);
    private static final String Z = q0.F0(7);
    private static final String a0 = q0.F0(8);
    private static final String b0 = q0.F0(9);
    private static final String c0 = q0.F0(10);
    private static final String d0 = q0.F0(11);
    private static final String e0 = q0.F0(12);
    private static final String f0 = q0.F0(13);
    private static final String g0 = q0.F0(14);
    private static final String h0 = q0.F0(15);
    private static final String i0 = q0.F0(16);
    private static final String j0 = q0.F0(17);
    private static final String k0 = q0.F0(18);
    private static final String l0 = q0.F0(19);
    private static final String m0 = q0.F0(20);
    private static final String n0 = q0.F0(21);
    private static final String o0 = q0.F0(22);
    private static final String p0 = q0.F0(23);
    private static final String q0 = q0.F0(24);
    private static final String r0 = q0.F0(25);
    private static final String s0 = q0.F0(26);
    private static final String t0 = q0.F0(27);
    private static final String u0 = q0.F0(28);
    private static final String v0 = q0.F0(29);
    private static final String w0 = q0.F0(30);
    private static final String x0 = q0.F0(31);
    private static final String y0 = q0.F0(32);
    private static final String z0 = q0.F0(33);
    private static final String A0 = q0.F0(34);
    private static final String B0 = q0.F0(35);
    private static final String C0 = q0.F0(36);

    public static final class b {
        private float A;
        private byte[] B;
        private int C;
        private g D;
        private int E;
        private int F;
        private int G;
        private int H;
        private int I;
        private int J;
        private int K;
        private int L;
        private int M;
        private int N;
        private int O;
        private String a;
        private String b;
        private List<q> c;
        private String d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private String j;
        private u k;
        private Object l;
        private String m;
        private String n;
        private int o;
        private int p;
        private List<byte[]> q;
        private DrmInitData r;
        private long s;
        private boolean t;
        private int u;
        private int v;
        private int w;
        private int x;
        private float y;
        private int z;

        public b A0(int i) {
            this.e = i;
            return this;
        }

        public b B0(int i) {
            this.C = i;
            return this;
        }

        public b C0(long j) {
            this.s = j;
            return this;
        }

        public b D0(int i) {
            this.M = i;
            return this;
        }

        public b E0(int i) {
            this.N = i;
            return this;
        }

        public b F0(int i) {
            this.u = i;
            return this;
        }

        public a P() {
            return new a(this);
        }

        public b Q(int i) {
            this.K = i;
            return this;
        }

        public b R(int i) {
            this.g = i;
            return this;
        }

        public b S(int i) {
            this.h = i;
            return this;
        }

        public b T(int i) {
            this.F = i;
            return this;
        }

        public b U(String str) {
            this.j = str;
            return this;
        }

        public b V(g gVar) {
            this.D = gVar;
            return this;
        }

        public b W(String str) {
            this.m = v.u(str);
            return this;
        }

        public b X(int i) {
            this.O = i;
            return this;
        }

        public b Y(int i) {
            this.L = i;
            return this;
        }

        public b Z(Object obj) {
            this.l = obj;
            return this;
        }

        public b a0(int i) {
            this.x = i;
            return this;
        }

        public b b0(int i) {
            this.w = i;
            return this;
        }

        public b c0(DrmInitData drmInitData) {
            this.r = drmInitData;
            return this;
        }

        public b d0(int i) {
            this.I = i;
            return this;
        }

        public b e0(int i) {
            this.J = i;
            return this;
        }

        public b f0(float f) {
            this.y = f;
            return this;
        }

        public b g0(boolean z) {
            this.t = z;
            return this;
        }

        public b h0(int i) {
            this.v = i;
            return this;
        }

        public b i0(int i) {
            this.a = Integer.toString(i);
            return this;
        }

        public b j0(String str) {
            this.a = str;
            return this;
        }

        public b k0(List<byte[]> list) {
            this.q = list;
            return this;
        }

        public b l0(String str) {
            this.b = str;
            return this;
        }

        public b m0(List<q> list) {
            this.c = v0.r(list);
            return this;
        }

        public b n0(String str) {
            this.d = str;
            return this;
        }

        public b o0(int i) {
            this.o = i;
            return this;
        }

        public b p0(int i) {
            this.p = i;
            return this;
        }

        public b q0(int i) {
            this.E = i;
            return this;
        }

        public b r0(u uVar) {
            this.k = uVar;
            return this;
        }

        public b s0(int i) {
            this.H = i;
            return this;
        }

        public b t0(int i) {
            this.i = i;
            return this;
        }

        public b u0(float f) {
            this.A = f;
            return this;
        }

        public b v0(byte[] bArr) {
            this.B = bArr;
            return this;
        }

        public b w0(int i) {
            this.f = i;
            return this;
        }

        public b x0(int i) {
            this.z = i;
            return this;
        }

        public b y0(String str) {
            this.n = v.u(str);
            return this;
        }

        public b z0(int i) {
            this.G = i;
            return this;
        }

        public b() {
            this.c = v0.y();
            this.h = -1;
            this.i = -1;
            this.o = -1;
            this.p = -1;
            this.s = Long.MAX_VALUE;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1.0f;
            this.A = 1.0f;
            this.C = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.H = -1;
            this.K = -1;
            this.L = 1;
            this.M = -1;
            this.N = -1;
            this.O = 0;
            this.g = 0;
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.k;
            this.k = aVar.l;
            this.l = aVar.m;
            this.m = aVar.n;
            this.n = aVar.o;
            this.o = aVar.p;
            this.p = aVar.q;
            this.q = aVar.r;
            this.r = aVar.s;
            this.s = aVar.t;
            this.t = aVar.u;
            this.u = aVar.v;
            this.v = aVar.w;
            this.w = aVar.x;
            this.x = aVar.y;
            this.y = aVar.z;
            this.z = aVar.A;
            this.A = aVar.B;
            this.B = aVar.C;
            this.C = aVar.D;
            this.D = aVar.E;
            this.E = aVar.F;
            this.F = aVar.G;
            this.G = aVar.H;
            this.H = aVar.I;
            this.I = aVar.J;
            this.J = aVar.K;
            this.K = aVar.L;
            this.L = aVar.M;
            this.M = aVar.N;
            this.N = aVar.O;
            this.O = aVar.P;
        }
    }

    public static /* synthetic */ String a(q qVar) {
        return qVar.a + ": " + qVar.b;
    }

    private static String d(List<q> list, String str) {
        for (q qVar : list) {
            if (TextUtils.equals(qVar.a, str)) {
                return qVar.b;
            }
        }
        return list.get(0).b;
    }

    private static boolean g(b bVar) {
        if (bVar.c.isEmpty() && bVar.b == null) {
            return true;
        }
        for (int i = 0; i < bVar.c.size(); i++) {
            if (((q) bVar.c.get(i)).b.equals(bVar.b)) {
                return true;
            }
        }
        return false;
    }

    public static String h(a aVar) {
        if (aVar == null) {
            return "null";
        }
        l lVarJ = l.j(',');
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(aVar.a);
        sb.append(", mimeType=");
        sb.append(aVar.o);
        if (aVar.n != null) {
            sb.append(", container=");
            sb.append(aVar.n);
        }
        if (aVar.j != -1) {
            sb.append(", bitrate=");
            sb.append(aVar.j);
        }
        if (aVar.k != null) {
            sb.append(", codecs=");
            sb.append(aVar.k);
        }
        if (aVar.s != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (true) {
                DrmInitData drmInitData = aVar.s;
                if (i >= drmInitData.d) {
                    break;
                }
                UUID uuid = drmInitData.e(i).b;
                if (uuid.equals(f.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(f.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(f.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(f.d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(f.a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i++;
            }
            sb.append(", drm=[");
            lVarJ.c(sb, linkedHashSet);
            sb.append(']');
        }
        if (aVar.v != -1 && aVar.w != -1) {
            sb.append(", res=");
            sb.append(aVar.v);
            sb.append("x");
            sb.append(aVar.w);
        }
        if (aVar.x != -1 && aVar.y != -1) {
            sb.append(", decRes=");
            sb.append(aVar.x);
            sb.append("x");
            sb.append(aVar.y);
        }
        if (!ka0.b.a(aVar.B, 1.0d, 0.001d)) {
            sb.append(", par=");
            sb.append(q0.G("%.3f", Float.valueOf(aVar.B)));
        }
        g gVar = aVar.E;
        if (gVar != null && gVar.i()) {
            sb.append(", color=");
            sb.append(aVar.E.m());
        }
        if (aVar.z != -1.0f) {
            sb.append(", fps=");
            sb.append(aVar.z);
        }
        if (aVar.F != -1) {
            sb.append(", maxSubLayers=");
            sb.append(aVar.F);
        }
        if (aVar.G != -1) {
            sb.append(", channels=");
            sb.append(aVar.G);
        }
        if (aVar.H != -1) {
            sb.append(", sample_rate=");
            sb.append(aVar.H);
        }
        if (aVar.d != null) {
            sb.append(", language=");
            sb.append(aVar.d);
        }
        if (!aVar.c.isEmpty()) {
            sb.append(", labels=[");
            lVarJ.c(sb, n1.o(aVar.c, new k() { // from class: e6.o
                public final Object apply(Object obj) {
                    return androidx.media3.common.a.a((q) obj);
                }
            }));
            sb.append("]");
        }
        if (aVar.e != 0) {
            sb.append(", selectionFlags=[");
            lVarJ.c(sb, q0.q0(aVar.e));
            sb.append("]");
        }
        if (aVar.f != 0) {
            sb.append(", roleFlags=[");
            lVarJ.c(sb, q0.p0(aVar.f));
            sb.append("]");
        }
        if (aVar.m != null) {
            sb.append(", customData=");
            sb.append(aVar.m);
        }
        if ((aVar.f & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            sb.append(q0.N(aVar.g));
        }
        return sb.toString();
    }

    public b b() {
        return new b();
    }

    public a c(int i) {
        return b().X(i).P();
    }

    public int e() {
        int i;
        int i2 = this.v;
        if (i2 == -1 || (i = this.w) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            int i2 = this.Q;
            if ((i2 == 0 || (i = aVar.Q) == 0 || i2 == i) && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i && this.p == aVar.p && this.t == aVar.t && this.v == aVar.v && this.w == aVar.w && this.x == aVar.x && this.y == aVar.y && this.A == aVar.A && this.D == aVar.D && this.F == aVar.F && this.G == aVar.G && this.H == aVar.H && this.I == aVar.I && this.J == aVar.J && this.K == aVar.K && this.L == aVar.L && this.N == aVar.N && this.O == aVar.O && this.P == aVar.P && Float.compare(this.z, aVar.z) == 0 && Float.compare(this.B, aVar.B) == 0 && Objects.equals(this.a, aVar.a) && Objects.equals(this.b, aVar.b) && this.c.equals(aVar.c) && Objects.equals(this.k, aVar.k) && Objects.equals(this.n, aVar.n) && Objects.equals(this.o, aVar.o) && Objects.equals(this.d, aVar.d) && Arrays.equals(this.C, aVar.C) && Objects.equals(this.l, aVar.l) && Objects.equals(this.E, aVar.E) && Objects.equals(this.s, aVar.s) && f(aVar) && Objects.equals(this.m, aVar.m)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(a aVar) {
        if (this.r.size() != aVar.r.size()) {
            return false;
        }
        for (int i = 0; i < this.r.size(); i++) {
            if (!Arrays.equals(this.r.get(i), aVar.r.get(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.Q == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c.hashCode()) * 31;
            String str3 = this.d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31;
            String str4 = this.k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            u uVar = this.l;
            int iHashCode5 = (iHashCode4 + (uVar == null ? 0 : uVar.hashCode())) * 31;
            Object obj = this.m;
            int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.n;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.o;
            this.Q = ((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.p) * 31) + ((int) this.t)) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + Float.floatToIntBits(this.z)) * 31) + this.A) * 31) + Float.floatToIntBits(this.B)) * 31) + this.D) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.N) * 31) + this.O) * 31) + this.P;
        }
        return this.Q;
    }

    public a i(a aVar) {
        String str;
        if (this == aVar) {
            return this;
        }
        int iK = v.k(this.o);
        String str2 = aVar.a;
        int i = aVar.N;
        int i2 = aVar.O;
        String str3 = aVar.b;
        if (str3 == null) {
            str3 = this.b;
        }
        List<q> list = !aVar.c.isEmpty() ? aVar.c : this.c;
        String str4 = this.d;
        if ((iK == 3 || iK == 1) && (str = aVar.d) != null) {
            str4 = str;
        }
        int i3 = this.h;
        if (i3 == -1) {
            i3 = aVar.h;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = aVar.i;
        }
        String str5 = this.k;
        if (str5 == null) {
            String strT = q0.T(aVar.k, iK);
            if (q0.u1(strT).length == 1) {
                str5 = strT;
            }
        }
        u uVar = this.l;
        u uVarB = uVar == null ? aVar.l : uVar.b(aVar.l);
        float f = this.z;
        if (f == -1.0f && iK == 2) {
            f = aVar.z;
        }
        return b().j0(str2).l0(str3).m0(list).n0(str4).A0(this.e | aVar.e).w0(this.f | aVar.f).S(i3).t0(i4).U(str5).r0(uVarB).c0(DrmInitData.d(aVar.s, this.s)).f0(f).D0(i).E0(i2).P();
    }

    public String toString() {
        return "Format(" + this.a + ", " + this.b + ", " + this.n + ", " + this.o + ", " + this.k + ", " + this.j + ", " + this.d + ", [" + this.v + ", " + this.w + ", " + this.z + ", " + this.E + "], [" + this.G + ", " + this.H + "])";
    }

    private a(b bVar) {
        this.a = bVar.a;
        String strX0 = q0.X0(bVar.d);
        this.d = strX0;
        if (bVar.c.isEmpty() && bVar.b != null) {
            this.c = v0.z(new q(strX0, bVar.b));
            this.b = bVar.b;
        } else if (bVar.c.isEmpty() || bVar.b != null) {
            s.y(g(bVar));
            this.c = bVar.c;
            this.b = bVar.b;
        } else {
            this.c = bVar.c;
            this.b = d(bVar.c, strX0);
        }
        this.e = bVar.e;
        s.z(bVar.g == 0 || (bVar.f & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f = bVar.f;
        this.g = bVar.g;
        int i = bVar.h;
        this.h = i;
        int i2 = bVar.i;
        this.i = i2;
        this.j = i2 != -1 ? i2 : i;
        this.k = bVar.j;
        this.l = bVar.k;
        this.m = bVar.l;
        this.n = bVar.m;
        this.o = bVar.n;
        this.p = bVar.o;
        this.q = bVar.p;
        this.r = bVar.q == null ? Collections.EMPTY_LIST : bVar.q;
        DrmInitData drmInitData = bVar.r;
        this.s = drmInitData;
        this.t = bVar.s;
        this.u = bVar.t;
        this.v = bVar.u;
        this.w = bVar.v;
        this.x = bVar.w;
        this.y = bVar.x;
        this.z = bVar.y;
        this.A = bVar.z == -1 ? 0 : bVar.z;
        this.B = bVar.A == -1.0f ? 1.0f : bVar.A;
        this.C = bVar.B;
        this.D = bVar.C;
        this.E = bVar.D;
        this.F = bVar.E;
        this.G = bVar.F;
        this.H = bVar.G;
        this.I = bVar.H;
        this.J = bVar.I == -1 ? 0 : bVar.I;
        this.K = bVar.J != -1 ? bVar.J : 0;
        this.L = bVar.K;
        this.M = bVar.L;
        this.N = bVar.M;
        this.O = bVar.N;
        if (bVar.O != 0 || drmInitData == null) {
            this.P = bVar.O;
        } else {
            this.P = 1;
        }
    }
}
