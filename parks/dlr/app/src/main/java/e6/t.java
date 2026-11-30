package e6;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$NetworkRequestMetric;
import com.google.common.collect.v0;
import h6.q0;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class t {
    public static final t J = new b().K();
    private static final String K = q0.F0(0);
    private static final String L = q0.F0(1);
    private static final String M = q0.F0(2);
    private static final String N = q0.F0(3);
    private static final String O = q0.F0(4);
    private static final String P = q0.F0(5);
    private static final String Q = q0.F0(6);
    private static final String R = q0.F0(8);
    private static final String S = q0.F0(9);
    private static final String T = q0.F0(10);
    private static final String U = q0.F0(11);
    private static final String V = q0.F0(12);
    private static final String W = q0.F0(13);
    private static final String X = q0.F0(14);
    private static final String Y = q0.F0(15);
    private static final String Z = q0.F0(16);
    private static final String a0 = q0.F0(17);
    private static final String b0 = q0.F0(18);
    private static final String c0 = q0.F0(19);
    private static final String d0 = q0.F0(20);
    private static final String e0 = q0.F0(21);
    private static final String f0 = q0.F0(22);
    private static final String g0 = q0.F0(23);
    private static final String h0 = q0.F0(24);
    private static final String i0 = q0.F0(25);
    private static final String j0 = q0.F0(26);
    private static final String k0 = q0.F0(27);
    private static final String l0 = q0.F0(28);
    private static final String m0 = q0.F0(29);
    private static final String n0 = q0.F0(30);
    private static final String o0 = q0.F0(31);
    private static final String p0 = q0.F0(32);
    private static final String q0 = q0.F0(33);
    private static final String r0 = q0.F0(34);
    private static final String s0 = q0.F0(ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
    public final CharSequence A;
    public final Integer B;
    public final Integer C;
    public final CharSequence D;
    public final CharSequence E;
    public final CharSequence F;
    public final Integer G;
    public final Bundle H;
    public final v0<String> I;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final byte[] i;
    public final Integer j;
    public final Uri k;
    public final Integer l;
    public final Integer m;

    @Deprecated
    public final Integer n;
    public final Boolean o;
    public final Boolean p;

    @Deprecated
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final CharSequence x;
    public final CharSequence y;
    public final CharSequence z;

    public static final class b {
        private Integer A;
        private Integer B;
        private CharSequence C;
        private CharSequence D;
        private CharSequence E;
        private Integer F;
        private Bundle G;
        private v0<String> H;
        private CharSequence a;
        private CharSequence b;
        private CharSequence c;
        private CharSequence d;
        private CharSequence e;
        private CharSequence f;
        private CharSequence g;
        private Long h;
        private byte[] i;
        private Integer j;
        private Uri k;
        private Integer l;
        private Integer m;
        private Integer n;
        private Boolean o;
        private Boolean p;
        private Integer q;
        private Integer r;
        private Integer s;
        private Integer t;
        private Integer u;
        private Integer v;
        private CharSequence w;
        private CharSequence x;
        private CharSequence y;
        private CharSequence z;

        static /* synthetic */ b0 d(b bVar) {
            bVar.getClass();
            return null;
        }

        static /* synthetic */ b0 e(b bVar) {
            bVar.getClass();
            return null;
        }

        public t K() {
            return new t(this);
        }

        public b L(byte[] bArr, int i) {
            if (this.i != null && i != 3 && Objects.equals(this.j, 3)) {
                return this;
            }
            this.i = (byte[]) bArr.clone();
            this.j = Integer.valueOf(i);
            return this;
        }

        public b M(t tVar) {
            if (tVar != null) {
                CharSequence charSequence = tVar.a;
                if (charSequence != null) {
                    q0(charSequence);
                }
                CharSequence charSequence2 = tVar.b;
                if (charSequence2 != null) {
                    R(charSequence2);
                }
                CharSequence charSequence3 = tVar.c;
                if (charSequence3 != null) {
                    Q(charSequence3);
                }
                CharSequence charSequence4 = tVar.d;
                if (charSequence4 != null) {
                    P(charSequence4);
                }
                CharSequence charSequence5 = tVar.e;
                if (charSequence5 != null) {
                    Z(charSequence5);
                }
                CharSequence charSequence6 = tVar.f;
                if (charSequence6 != null) {
                    o0(charSequence6);
                }
                CharSequence charSequence7 = tVar.g;
                if (charSequence7 != null) {
                    X(charSequence7);
                }
                Long l = tVar.h;
                if (l != null) {
                    a0(l);
                }
                Uri uri = tVar.k;
                if (uri != null || tVar.i != null) {
                    T(uri);
                    S(tVar.i, tVar.j);
                }
                Integer num = tVar.l;
                if (num != null) {
                    t0(num);
                }
                Integer num2 = tVar.m;
                if (num2 != null) {
                    s0(num2);
                }
                Integer num3 = tVar.n;
                if (num3 != null) {
                    c0(num3);
                }
                Boolean bool = tVar.o;
                if (bool != null) {
                    e0(bool);
                }
                Boolean bool2 = tVar.p;
                if (bool2 != null) {
                    f0(bool2);
                }
                Integer num4 = tVar.q;
                if (num4 != null) {
                    j0(num4);
                }
                Integer num5 = tVar.r;
                if (num5 != null) {
                    j0(num5);
                }
                Integer num6 = tVar.s;
                if (num6 != null) {
                    i0(num6);
                }
                Integer num7 = tVar.t;
                if (num7 != null) {
                    h0(num7);
                }
                Integer num8 = tVar.u;
                if (num8 != null) {
                    m0(num8);
                }
                Integer num9 = tVar.v;
                if (num9 != null) {
                    l0(num9);
                }
                Integer num10 = tVar.w;
                if (num10 != null) {
                    k0(num10);
                }
                CharSequence charSequence8 = tVar.x;
                if (charSequence8 != null) {
                    u0(charSequence8);
                }
                CharSequence charSequence9 = tVar.z;
                if (charSequence9 != null) {
                    V(charSequence9);
                }
                CharSequence charSequence10 = tVar.A;
                if (charSequence10 != null) {
                    W(charSequence10);
                }
                Integer num11 = tVar.B;
                if (num11 != null) {
                    Y(num11);
                }
                Integer num12 = tVar.C;
                if (num12 != null) {
                    r0(num12);
                }
                CharSequence charSequence11 = tVar.D;
                if (charSequence11 != null) {
                    d0(charSequence11);
                }
                CharSequence charSequence12 = tVar.E;
                if (charSequence12 != null) {
                    U(charSequence12);
                }
                CharSequence charSequence13 = tVar.F;
                if (charSequence13 != null) {
                    n0(charSequence13);
                }
                Integer num13 = tVar.G;
                if (num13 != null) {
                    g0(num13);
                }
                Bundle bundle = tVar.H;
                if (bundle != null) {
                    b0(bundle);
                }
                if (!tVar.I.isEmpty()) {
                    p0(tVar.I);
                }
            }
            return this;
        }

        public b N(u uVar) {
            for (int i = 0; i < uVar.j(); i++) {
                uVar.e(i).a(this);
            }
            return this;
        }

        public b O(List<u> list) {
            for (int i = 0; i < list.size(); i++) {
                u uVar = list.get(i);
                for (int i2 = 0; i2 < uVar.j(); i2++) {
                    uVar.e(i2).a(this);
                }
            }
            return this;
        }

        public b P(CharSequence charSequence) {
            this.d = charSequence;
            return this;
        }

        public b Q(CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }

        public b R(CharSequence charSequence) {
            this.b = charSequence;
            return this;
        }

        public b S(byte[] bArr, Integer num) {
            this.i = bArr == null ? null : (byte[]) bArr.clone();
            this.j = num;
            return this;
        }

        public b T(Uri uri) {
            this.k = uri;
            return this;
        }

        public b U(CharSequence charSequence) {
            this.D = charSequence;
            return this;
        }

        public b V(CharSequence charSequence) {
            this.y = charSequence;
            return this;
        }

        public b W(CharSequence charSequence) {
            this.z = charSequence;
            return this;
        }

        public b X(CharSequence charSequence) {
            this.g = charSequence;
            return this;
        }

        public b Y(Integer num) {
            this.A = num;
            return this;
        }

        public b Z(CharSequence charSequence) {
            this.e = charSequence;
            return this;
        }

        public b a0(Long l) {
            com.google.common.base.s.d(l == null || l.longValue() >= 0);
            this.h = l;
            return this;
        }

        public b b0(Bundle bundle) {
            this.G = bundle;
            return this;
        }

        @Deprecated
        public b c0(Integer num) {
            this.n = num;
            return this;
        }

        public b d0(CharSequence charSequence) {
            this.C = charSequence;
            return this;
        }

        public b e0(Boolean bool) {
            this.o = bool;
            return this;
        }

        public b f0(Boolean bool) {
            this.p = bool;
            return this;
        }

        public b g0(Integer num) {
            this.F = num;
            return this;
        }

        public b h0(Integer num) {
            this.s = num;
            return this;
        }

        public b i0(Integer num) {
            this.r = num;
            return this;
        }

        public b j0(Integer num) {
            this.q = num;
            return this;
        }

        public b k0(Integer num) {
            this.v = num;
            return this;
        }

        public b l0(Integer num) {
            this.u = num;
            return this;
        }

        public b m0(Integer num) {
            this.t = num;
            return this;
        }

        public b n0(CharSequence charSequence) {
            this.E = charSequence;
            return this;
        }

        public b o0(CharSequence charSequence) {
            this.f = charSequence;
            return this;
        }

        public b p0(List<String> list) {
            this.H = v0.r(list);
            return this;
        }

        public b q0(CharSequence charSequence) {
            this.a = charSequence;
            return this;
        }

        public b r0(Integer num) {
            this.B = num;
            return this;
        }

        public b s0(Integer num) {
            this.m = num;
            return this;
        }

        public b t0(Integer num) {
            this.l = num;
            return this;
        }

        public b u0(CharSequence charSequence) {
            this.w = charSequence;
            return this;
        }

        public b() {
            this.H = v0.y();
        }

        private b(t tVar) {
            this.a = tVar.a;
            this.b = tVar.b;
            this.c = tVar.c;
            this.d = tVar.d;
            this.e = tVar.e;
            this.f = tVar.f;
            this.g = tVar.g;
            this.h = tVar.h;
            this.i = tVar.i;
            this.j = tVar.j;
            this.k = tVar.k;
            this.l = tVar.l;
            this.m = tVar.m;
            this.n = tVar.n;
            this.o = tVar.o;
            this.p = tVar.p;
            this.q = tVar.r;
            this.r = tVar.s;
            this.s = tVar.t;
            this.t = tVar.u;
            this.u = tVar.v;
            this.v = tVar.w;
            this.w = tVar.x;
            this.x = tVar.y;
            this.y = tVar.z;
            this.z = tVar.A;
            this.A = tVar.B;
            this.B = tVar.C;
            this.C = tVar.D;
            this.D = tVar.E;
            this.E = tVar.F;
            this.F = tVar.G;
            this.H = tVar.I;
            this.G = tVar.H;
        }
    }

    private static int b(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
                return 1;
            case 20:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return 0;
            case 21:
                return 2;
            case 22:
                return 3;
            case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
                return 4;
            case 24:
                return 5;
            case 25:
                return 6;
        }
    }

    private static int c(int i) {
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 21;
            case 3:
                return 22;
            case 4:
                return 23;
            case 5:
                return 24;
            case 6:
                return 25;
            default:
                return 20;
        }
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (TextUtils.equals(this.a, tVar.a) && TextUtils.equals(this.b, tVar.b) && TextUtils.equals(this.c, tVar.c) && TextUtils.equals(this.d, tVar.d) && TextUtils.equals(this.e, tVar.e) && TextUtils.equals(this.f, tVar.f) && TextUtils.equals(this.g, tVar.g) && Objects.equals(this.h, tVar.h) && Arrays.equals(this.i, tVar.i) && Objects.equals(this.j, tVar.j) && Objects.equals(this.k, tVar.k) && Objects.equals(this.l, tVar.l) && Objects.equals(this.m, tVar.m) && Objects.equals(this.n, tVar.n) && Objects.equals(this.o, tVar.o) && Objects.equals(this.p, tVar.p) && Objects.equals(this.r, tVar.r) && Objects.equals(this.s, tVar.s) && Objects.equals(this.t, tVar.t) && Objects.equals(this.u, tVar.u) && Objects.equals(this.v, tVar.v) && Objects.equals(this.w, tVar.w) && TextUtils.equals(this.x, tVar.x) && TextUtils.equals(this.z, tVar.z) && TextUtils.equals(this.A, tVar.A) && Objects.equals(this.B, tVar.B) && Objects.equals(this.C, tVar.C) && TextUtils.equals(this.D, tVar.D) && TextUtils.equals(this.E, tVar.E) && TextUtils.equals(this.F, tVar.F) && Objects.equals(this.G, tVar.G) && Objects.equals(this.I, tVar.I)) {
                if ((this.H == null) == (tVar.H == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, null, null, Integer.valueOf(Arrays.hashCode(this.i)), this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, Boolean.valueOf(this.H == null), this.I);
    }

    private t(b bVar) {
        Boolean boolValueOf = bVar.o;
        Integer numValueOf = bVar.n;
        Integer numValueOf2 = bVar.F;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(numValueOf2 != null ? b(numValueOf2.intValue()) : 0);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(c(numValueOf.intValue()));
            }
        }
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        b.d(bVar);
        b.e(bVar);
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
        this.m = bVar.m;
        this.n = numValueOf;
        this.o = boolValueOf;
        this.p = bVar.p;
        this.q = bVar.q;
        this.r = bVar.q;
        this.s = bVar.r;
        this.t = bVar.s;
        this.u = bVar.t;
        this.v = bVar.u;
        this.w = bVar.v;
        this.x = bVar.w;
        this.y = bVar.x;
        this.z = bVar.y;
        this.A = bVar.z;
        this.B = bVar.A;
        this.C = bVar.B;
        this.D = bVar.C;
        this.E = bVar.D;
        this.F = bVar.E;
        this.G = numValueOf2;
        this.I = bVar.H;
        this.H = bVar.G;
    }
}
