package androidx.media3.common;

import android.text.TextUtils;
import com.google.common.base.h;
import com.google.common.base.i;
import com.google.common.base.p;
import com.google.common.collect.j0;
import com.google.common.collect.u0;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import x5.f;
import x5.g;
import x5.q;
import x5.u;
import x5.v;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<q> f8715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f8723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f8724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f8725m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f8726n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f8727o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8728p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8729q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<byte[]> f8730r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final DrmInitData f8731s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f8732t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f8733u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8734v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8735w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f8736x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f8737y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f8738z;
    private static final a R = new b().P();
    private static final String S = t0.F0(0);
    private static final String T = t0.F0(1);
    private static final String U = t0.F0(2);
    private static final String V = t0.F0(3);
    private static final String W = t0.F0(4);
    private static final String X = t0.F0(5);
    private static final String Y = t0.F0(6);
    private static final String Z = t0.F0(7);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f8687a0 = t0.F0(8);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f8688b0 = t0.F0(9);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f8689c0 = t0.F0(10);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f8690d0 = t0.F0(11);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f8691e0 = t0.F0(12);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f8692f0 = t0.F0(13);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f8693g0 = t0.F0(14);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f8694h0 = t0.F0(15);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f8695i0 = t0.F0(16);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f8696j0 = t0.F0(17);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f8697k0 = t0.F0(18);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f8698l0 = t0.F0(19);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f8699m0 = t0.F0(20);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final String f8700n0 = t0.F0(21);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final String f8701o0 = t0.F0(22);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f8702p0 = t0.F0(23);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final String f8703q0 = t0.F0(24);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final String f8704r0 = t0.F0(25);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f8705s0 = t0.F0(26);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final String f8706t0 = t0.F0(27);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final String f8707u0 = t0.F0(28);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final String f8708v0 = t0.F0(29);

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final String f8709w0 = t0.F0(30);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f8710x0 = t0.F0(31);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String f8711y0 = t0.F0(32);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final String f8712z0 = t0.F0(33);
    private static final String A0 = t0.F0(34);
    private static final String B0 = t0.F0(35);
    private static final String C0 = t0.F0(36);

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<q> f8741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f8742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f8744f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8745g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f8746h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f8747i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f8748j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private u f8749k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Object f8750l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f8751m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f8752n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f8753o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f8754p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private List<byte[]> f8755q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private DrmInitData f8756r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f8757s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f8758t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f8759u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f8760v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f8761w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f8762x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private float f8763y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f8764z;

        public b A0(int i6) {
            this.f8743e = i6;
            return this;
        }

        public b B0(int i6) {
            this.C = i6;
            return this;
        }

        public b C0(long j6) {
            this.f8757s = j6;
            return this;
        }

        public b D0(int i6) {
            this.M = i6;
            return this;
        }

        public b E0(int i6) {
            this.N = i6;
            return this;
        }

        public b F0(int i6) {
            this.f8759u = i6;
            return this;
        }

        public a P() {
            return new a(this);
        }

        public b Q(int i6) {
            this.K = i6;
            return this;
        }

        public b R(int i6) {
            this.f8745g = i6;
            return this;
        }

        public b S(int i6) {
            this.f8746h = i6;
            return this;
        }

        public b T(int i6) {
            this.F = i6;
            return this;
        }

        public b U(String str) {
            this.f8748j = str;
            return this;
        }

        public b V(g gVar) {
            this.D = gVar;
            return this;
        }

        public b W(String str) {
            this.f8751m = v.u(str);
            return this;
        }

        public b X(int i6) {
            this.O = i6;
            return this;
        }

        public b Y(int i6) {
            this.L = i6;
            return this;
        }

        public b Z(Object obj) {
            this.f8750l = obj;
            return this;
        }

        public b a0(int i6) {
            this.f8762x = i6;
            return this;
        }

        public b b0(int i6) {
            this.f8761w = i6;
            return this;
        }

        public b c0(DrmInitData drmInitData) {
            this.f8756r = drmInitData;
            return this;
        }

        public b d0(int i6) {
            this.I = i6;
            return this;
        }

        public b e0(int i6) {
            this.J = i6;
            return this;
        }

        public b f0(float f6) {
            this.f8763y = f6;
            return this;
        }

        public b g0(boolean z6) {
            this.f8758t = z6;
            return this;
        }

        public b h0(int i6) {
            this.f8760v = i6;
            return this;
        }

        public b i0(int i6) {
            this.f8739a = Integer.toString(i6);
            return this;
        }

        public b j0(String str) {
            this.f8739a = str;
            return this;
        }

        public b k0(List<byte[]> list) {
            this.f8755q = list;
            return this;
        }

        public b l0(String str) {
            this.f8740b = str;
            return this;
        }

        public b m0(List<q> list) {
            this.f8741c = j0.q(list);
            return this;
        }

        public b n0(String str) {
            this.f8742d = str;
            return this;
        }

        public b o0(int i6) {
            this.f8753o = i6;
            return this;
        }

        public b p0(int i6) {
            this.f8754p = i6;
            return this;
        }

        public b q0(int i6) {
            this.E = i6;
            return this;
        }

        public b r0(u uVar) {
            this.f8749k = uVar;
            return this;
        }

        public b s0(int i6) {
            this.H = i6;
            return this;
        }

        public b t0(int i6) {
            this.f8747i = i6;
            return this;
        }

        public b u0(float f6) {
            this.A = f6;
            return this;
        }

        public b v0(byte[] bArr) {
            this.B = bArr;
            return this;
        }

        public b w0(int i6) {
            this.f8744f = i6;
            return this;
        }

        public b x0(int i6) {
            this.f8764z = i6;
            return this;
        }

        public b y0(String str) {
            this.f8752n = v.u(str);
            return this;
        }

        public b z0(int i6) {
            this.G = i6;
            return this;
        }

        public b() {
            this.f8741c = j0.w();
            this.f8746h = -1;
            this.f8747i = -1;
            this.f8753o = -1;
            this.f8754p = -1;
            this.f8757s = Long.MAX_VALUE;
            this.f8759u = -1;
            this.f8760v = -1;
            this.f8761w = -1;
            this.f8762x = -1;
            this.f8763y = -1.0f;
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
            this.f8745g = 0;
        }

        private b(a aVar) {
            this.f8739a = aVar.f8713a;
            this.f8740b = aVar.f8714b;
            this.f8741c = aVar.f8715c;
            this.f8742d = aVar.f8716d;
            this.f8743e = aVar.f8717e;
            this.f8744f = aVar.f8718f;
            this.f8746h = aVar.f8720h;
            this.f8747i = aVar.f8721i;
            this.f8748j = aVar.f8723k;
            this.f8749k = aVar.f8724l;
            this.f8750l = aVar.f8725m;
            this.f8751m = aVar.f8726n;
            this.f8752n = aVar.f8727o;
            this.f8753o = aVar.f8728p;
            this.f8754p = aVar.f8729q;
            this.f8755q = aVar.f8730r;
            this.f8756r = aVar.f8731s;
            this.f8757s = aVar.f8732t;
            this.f8758t = aVar.f8733u;
            this.f8759u = aVar.f8734v;
            this.f8760v = aVar.f8735w;
            this.f8761w = aVar.f8736x;
            this.f8762x = aVar.f8737y;
            this.f8763y = aVar.f8738z;
            this.f8764z = aVar.A;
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
        return qVar.f23179a + ": " + qVar.f23180b;
    }

    private static String d(List<q> list, String str) {
        for (q qVar : list) {
            if (TextUtils.equals(qVar.f23179a, str)) {
                return qVar.f23180b;
            }
        }
        return list.get(0).f23180b;
    }

    private static boolean g(b bVar) {
        if (bVar.f8741c.isEmpty() && bVar.f8740b == null) {
            return true;
        }
        for (int i6 = 0; i6 < bVar.f8741c.size(); i6++) {
            if (((q) bVar.f8741c.get(i6)).f23180b.equals(bVar.f8740b)) {
                return true;
            }
        }
        return false;
    }

    public static String h(a aVar) {
        if (aVar == null) {
            return "null";
        }
        i iVarH = i.h(',');
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(aVar.f8713a);
        sb.append(", mimeType=");
        sb.append(aVar.f8727o);
        if (aVar.f8726n != null) {
            sb.append(", container=");
            sb.append(aVar.f8726n);
        }
        if (aVar.f8722j != -1) {
            sb.append(", bitrate=");
            sb.append(aVar.f8722j);
        }
        if (aVar.f8723k != null) {
            sb.append(", codecs=");
            sb.append(aVar.f8723k);
        }
        if (aVar.f8731s != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i6 = 0;
            while (true) {
                DrmInitData drmInitData = aVar.f8731s;
                if (i6 >= drmInitData.f8675d) {
                    break;
                }
                UUID uuid = drmInitData.e(i6).f8677b;
                if (uuid.equals(f.f23021b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(f.f23022c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(f.f23024e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(f.f23023d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(f.f23020a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i6++;
            }
            sb.append(", drm=[");
            iVarH.c(sb, linkedHashSet);
            sb.append(']');
        }
        if (aVar.f8734v != -1 && aVar.f8735w != -1) {
            sb.append(", res=");
            sb.append(aVar.f8734v);
            sb.append("x");
            sb.append(aVar.f8735w);
        }
        if (aVar.f8736x != -1 && aVar.f8737y != -1) {
            sb.append(", decRes=");
            sb.append(aVar.f8736x);
            sb.append("x");
            sb.append(aVar.f8737y);
        }
        if (!lb0.b.a(aVar.B, 1.0d, 0.001d)) {
            sb.append(", par=");
            sb.append(t0.G("%.3f", Float.valueOf(aVar.B)));
        }
        g gVar = aVar.E;
        if (gVar != null && gVar.i()) {
            sb.append(", color=");
            sb.append(aVar.E.m());
        }
        if (aVar.f8738z != -1.0f) {
            sb.append(", fps=");
            sb.append(aVar.f8738z);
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
        if (aVar.f8716d != null) {
            sb.append(", language=");
            sb.append(aVar.f8716d);
        }
        if (!aVar.f8715c.isEmpty()) {
            sb.append(", labels=[");
            iVarH.c(sb, u0.n(aVar.f8715c, new h() { // from class: x5.o
                public final Object apply(Object obj) {
                    return androidx.media3.common.a.a((q) obj);
                }
            }));
            sb.append("]");
        }
        if (aVar.f8717e != 0) {
            sb.append(", selectionFlags=[");
            iVarH.c(sb, t0.q0(aVar.f8717e));
            sb.append("]");
        }
        if (aVar.f8718f != 0) {
            sb.append(", roleFlags=[");
            iVarH.c(sb, t0.p0(aVar.f8718f));
            sb.append("]");
        }
        if (aVar.f8725m != null) {
            sb.append(", customData=");
            sb.append(aVar.f8725m);
        }
        if ((aVar.f8718f & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            sb.append(t0.N(aVar.f8719g));
        }
        return sb.toString();
    }

    public b b() {
        return new b();
    }

    public a c(int i6) {
        return b().X(i6).P();
    }

    public int e() {
        int i6;
        int i7 = this.f8734v;
        if (i7 == -1 || (i6 = this.f8735w) == -1) {
            return -1;
        }
        return i7 * i6;
    }

    public boolean equals(Object obj) {
        int i6;
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            int i7 = this.Q;
            if ((i7 == 0 || (i6 = aVar.Q) == 0 || i7 == i6) && this.f8717e == aVar.f8717e && this.f8718f == aVar.f8718f && this.f8719g == aVar.f8719g && this.f8720h == aVar.f8720h && this.f8721i == aVar.f8721i && this.f8728p == aVar.f8728p && this.f8732t == aVar.f8732t && this.f8734v == aVar.f8734v && this.f8735w == aVar.f8735w && this.f8736x == aVar.f8736x && this.f8737y == aVar.f8737y && this.A == aVar.A && this.D == aVar.D && this.F == aVar.F && this.G == aVar.G && this.H == aVar.H && this.I == aVar.I && this.J == aVar.J && this.K == aVar.K && this.L == aVar.L && this.N == aVar.N && this.O == aVar.O && this.P == aVar.P && Float.compare(this.f8738z, aVar.f8738z) == 0 && Float.compare(this.B, aVar.B) == 0 && Objects.equals(this.f8713a, aVar.f8713a) && Objects.equals(this.f8714b, aVar.f8714b) && this.f8715c.equals(aVar.f8715c) && Objects.equals(this.f8723k, aVar.f8723k) && Objects.equals(this.f8726n, aVar.f8726n) && Objects.equals(this.f8727o, aVar.f8727o) && Objects.equals(this.f8716d, aVar.f8716d) && Arrays.equals(this.C, aVar.C) && Objects.equals(this.f8724l, aVar.f8724l) && Objects.equals(this.E, aVar.E) && Objects.equals(this.f8731s, aVar.f8731s) && f(aVar) && Objects.equals(this.f8725m, aVar.f8725m)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(a aVar) {
        if (this.f8730r.size() != aVar.f8730r.size()) {
            return false;
        }
        for (int i6 = 0; i6 < this.f8730r.size(); i6++) {
            if (!Arrays.equals(this.f8730r.get(i6), aVar.f8730r.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.Q == 0) {
            String str = this.f8713a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f8714b;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f8715c.hashCode()) * 31;
            String str3 = this.f8716d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f8717e) * 31) + this.f8718f) * 31) + this.f8719g) * 31) + this.f8720h) * 31) + this.f8721i) * 31;
            String str4 = this.f8723k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            u uVar = this.f8724l;
            int iHashCode5 = (iHashCode4 + (uVar == null ? 0 : uVar.hashCode())) * 31;
            Object obj = this.f8725m;
            int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.f8726n;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f8727o;
            this.Q = ((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f8728p) * 31) + ((int) this.f8732t)) * 31) + this.f8734v) * 31) + this.f8735w) * 31) + this.f8736x) * 31) + this.f8737y) * 31) + Float.floatToIntBits(this.f8738z)) * 31) + this.A) * 31) + Float.floatToIntBits(this.B)) * 31) + this.D) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.N) * 31) + this.O) * 31) + this.P;
        }
        return this.Q;
    }

    public a i(a aVar) {
        String str;
        if (this == aVar) {
            return this;
        }
        int iK = v.k(this.f8727o);
        String str2 = aVar.f8713a;
        int i6 = aVar.N;
        int i7 = aVar.O;
        String str3 = aVar.f8714b;
        if (str3 == null) {
            str3 = this.f8714b;
        }
        List<q> list = !aVar.f8715c.isEmpty() ? aVar.f8715c : this.f8715c;
        String str4 = this.f8716d;
        if ((iK == 3 || iK == 1) && (str = aVar.f8716d) != null) {
            str4 = str;
        }
        int i8 = this.f8720h;
        if (i8 == -1) {
            i8 = aVar.f8720h;
        }
        int i9 = this.f8721i;
        if (i9 == -1) {
            i9 = aVar.f8721i;
        }
        String str5 = this.f8723k;
        if (str5 == null) {
            String strT = t0.T(aVar.f8723k, iK);
            if (t0.x1(strT).length == 1) {
                str5 = strT;
            }
        }
        u uVar = this.f8724l;
        u uVarB = uVar == null ? aVar.f8724l : uVar.b(aVar.f8724l);
        float f6 = this.f8738z;
        if (f6 == -1.0f && iK == 2) {
            f6 = aVar.f8738z;
        }
        return b().j0(str2).l0(str3).m0(list).n0(str4).A0(this.f8717e | aVar.f8717e).w0(this.f8718f | aVar.f8718f).S(i8).t0(i9).U(str5).r0(uVarB).c0(DrmInitData.d(aVar.f8731s, this.f8731s)).f0(f6).D0(i6).E0(i7).P();
    }

    public String toString() {
        return "Format(" + this.f8713a + ", " + this.f8714b + ", " + this.f8726n + ", " + this.f8727o + ", " + this.f8723k + ", " + this.f8722j + ", " + this.f8716d + ", [" + this.f8734v + ", " + this.f8735w + ", " + this.f8738z + ", " + this.E + "], [" + this.G + ", " + this.H + "])";
    }

    private a(b bVar) {
        this.f8713a = bVar.f8739a;
        String strX0 = t0.X0(bVar.f8742d);
        this.f8716d = strX0;
        if (bVar.f8741c.isEmpty() && bVar.f8740b != null) {
            this.f8715c = j0.x(new q(strX0, bVar.f8740b));
            this.f8714b = bVar.f8740b;
        } else if (bVar.f8741c.isEmpty() || bVar.f8740b != null) {
            p.y(g(bVar));
            this.f8715c = bVar.f8741c;
            this.f8714b = bVar.f8740b;
        } else {
            this.f8715c = bVar.f8741c;
            this.f8714b = d(bVar.f8741c, strX0);
        }
        this.f8717e = bVar.f8743e;
        p.z(bVar.f8745g == 0 || (bVar.f8744f & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f8718f = bVar.f8744f;
        this.f8719g = bVar.f8745g;
        int i6 = bVar.f8746h;
        this.f8720h = i6;
        int i7 = bVar.f8747i;
        this.f8721i = i7;
        this.f8722j = i7 != -1 ? i7 : i6;
        this.f8723k = bVar.f8748j;
        this.f8724l = bVar.f8749k;
        this.f8725m = bVar.f8750l;
        this.f8726n = bVar.f8751m;
        this.f8727o = bVar.f8752n;
        this.f8728p = bVar.f8753o;
        this.f8729q = bVar.f8754p;
        this.f8730r = bVar.f8755q == null ? Collections.EMPTY_LIST : bVar.f8755q;
        DrmInitData drmInitData = bVar.f8756r;
        this.f8731s = drmInitData;
        this.f8732t = bVar.f8757s;
        this.f8733u = bVar.f8758t;
        this.f8734v = bVar.f8759u;
        this.f8735w = bVar.f8760v;
        this.f8736x = bVar.f8761w;
        this.f8737y = bVar.f8762x;
        this.f8738z = bVar.f8763y;
        this.A = bVar.f8764z == -1 ? 0 : bVar.f8764z;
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
