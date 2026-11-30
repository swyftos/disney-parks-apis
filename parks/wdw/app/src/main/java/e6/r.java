package e6;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.StreamKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.a1;
import com.google.common.collect.y0;
import h6.q0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
public final class r {
    public static final r i = new c().a();
    private static final String j = q0.F0(0);
    private static final String k = q0.F0(1);
    private static final String l = q0.F0(2);
    private static final String m = q0.F0(3);
    private static final String n = q0.F0(4);
    private static final String o = q0.F0(5);
    public final String a;
    public final h b;

    @Deprecated
    public final h c;
    public final g d;
    public final t e;
    public final d f;

    @Deprecated
    public final e g;
    public final i h;

    public static final class b {
    }

    public static final class c {
        private String a;
        private Uri b;
        private String c;
        private d.a d;
        private f.a e;
        private List<StreamKey> f;
        private String g;
        private y0<k> h;
        private Object i;
        private long j;
        private t k;
        private g.a l;
        private i m;

        public r a() {
            h hVar;
            com.google.common.base.s.y(this.e.b == null || this.e.a != null);
            Uri uri = this.b;
            if (uri != null) {
                hVar = new h(uri, this.c, this.e.a != null ? this.e.i() : null, null, this.f, this.g, this.h, this.i, this.j);
            } else {
                hVar = null;
            }
            String str = this.a;
            if (str == null) {
                str = ResidentOffersDataFactory.EMPTY_STRING;
            }
            String str2 = str;
            e eVarH = this.d.h();
            g gVarF = this.l.f();
            t tVar = this.k;
            if (tVar == null) {
                tVar = t.J;
            }
            return new r(str2, eVarH, hVar, gVarF, tVar, this.m);
        }

        public c b(g gVar) {
            this.l = gVar.a();
            return this;
        }

        public c c(String str) {
            this.a = (String) com.google.common.base.s.s(str);
            return this;
        }

        public c d(String str) {
            this.c = str;
            return this;
        }

        public c e(List<k> list) {
            this.h = y0.s(list);
            return this;
        }

        public c f(Object obj) {
            this.i = obj;
            return this;
        }

        public c g(Uri uri) {
            this.b = uri;
            return this;
        }

        public c h(String str) {
            return g(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.d = new d.a();
            this.e = new f.a();
            this.f = Collections.EMPTY_LIST;
            this.h = y0.x();
            this.l = new g.a();
            this.m = i.d;
            this.j = -9223372036854775807L;
        }

        private c(r rVar) {
            f.a aVar;
            this();
            this.d = rVar.f.a();
            this.a = rVar.a;
            this.k = rVar.e;
            this.l = rVar.d.a();
            this.m = rVar.h;
            h hVar = rVar.b;
            if (hVar != null) {
                this.g = hVar.e;
                this.c = hVar.b;
                this.b = hVar.a;
                this.f = hVar.d;
                this.h = hVar.f;
                this.i = hVar.h;
                f fVar = hVar.c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.e = aVar;
                this.j = hVar.i;
            }
        }
    }

    public static class d {
        public static final d i = new a().g();
        private static final String j = q0.F0(0);
        private static final String k = q0.F0(1);
        private static final String l = q0.F0(2);
        private static final String m = q0.F0(3);
        private static final String n = q0.F0(4);
        static final String o = q0.F0(5);
        static final String p = q0.F0(6);
        private static final String q = q0.F0(7);
        public final long a;
        public final long b;
        public final long c;
        public final long d;
        public final boolean e;
        public final boolean f;
        public final boolean g;
        public final boolean h;

        public static final class a {
            private long a;
            private long b;
            private boolean c;
            private boolean d;
            private boolean e;
            private boolean f;

            public d g() {
                return new d(this);
            }

            @Deprecated
            public e h() {
                return new e(this);
            }

            public a() {
                this.b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.a = dVar.b;
                this.b = dVar.d;
                this.c = dVar.e;
                this.d = dVar.f;
                this.e = dVar.g;
                this.f = dVar.h;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.b == dVar.b && this.d == dVar.d && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h;
        }

        public int hashCode() {
            long j2 = this.b;
            int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
            long j3 = this.d;
            return ((((((((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
        }

        private d(a aVar) {
            this.a = q0.A1(aVar.a);
            this.c = q0.A1(aVar.b);
            this.b = aVar.a;
            this.d = aVar.b;
            this.e = aVar.c;
            this.f = aVar.d;
            this.g = aVar.e;
            this.h = aVar.f;
        }
    }

    @Deprecated
    public static final class e extends d {
        public static final e r = new d.a().h();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {
        private static final String l = q0.F0(0);
        private static final String m = q0.F0(1);
        private static final String n = q0.F0(2);
        private static final String o = q0.F0(3);
        static final String p = q0.F0(4);
        private static final String q = q0.F0(5);
        private static final String r = q0.F0(6);
        private static final String s = q0.F0(7);
        public final UUID a;

        @Deprecated
        public final UUID b;
        public final Uri c;

        @Deprecated
        public final a1<String, String> d;
        public final a1<String, String> e;
        public final boolean f;
        public final boolean g;
        public final boolean h;

        @Deprecated
        public final y0<Integer> i;
        public final y0<Integer> j;
        private final byte[] k;

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.a.equals(fVar.a) && Objects.equals(this.c, fVar.c) && Objects.equals(this.e, fVar.e) && this.f == fVar.f && this.h == fVar.h && this.g == fVar.g && this.j.equals(fVar.j) && Arrays.equals(this.k, fVar.k);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            Uri uri = this.c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + (this.f ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + this.j.hashCode()) * 31) + Arrays.hashCode(this.k);
        }

        public static final class a {
            private UUID a;
            private Uri b;
            private a1<String, String> c;
            private boolean d;
            private boolean e;
            private boolean f;
            private y0<Integer> g;
            private byte[] h;

            public f i() {
                return new f(this);
            }

            @Deprecated
            private a() {
                this.c = a1.p();
                this.e = true;
                this.g = y0.x();
            }

            private a(f fVar) {
                this.a = fVar.a;
                this.b = fVar.c;
                this.c = fVar.e;
                this.d = fVar.f;
                this.e = fVar.g;
                this.f = fVar.h;
                this.g = fVar.j;
                this.h = fVar.k;
            }
        }

        private f(a aVar) {
            com.google.common.base.s.y((aVar.f && aVar.b == null) ? false : true);
            UUID uuid = (UUID) com.google.common.base.s.s(aVar.a);
            this.a = uuid;
            this.b = uuid;
            this.c = aVar.b;
            this.d = aVar.c;
            this.e = aVar.c;
            this.f = aVar.d;
            this.h = aVar.f;
            this.g = aVar.e;
            this.i = aVar.g;
            this.j = aVar.g;
            this.k = aVar.h != null ? Arrays.copyOf(aVar.h, aVar.h.length) : null;
        }
    }

    public static final class g {
        public static final g f = new a().f();
        private static final String g = q0.F0(0);
        private static final String h = q0.F0(1);
        private static final String i = q0.F0(2);
        private static final String j = q0.F0(3);
        private static final String k = q0.F0(4);
        public final long a;
        public final long b;
        public final long c;
        public final float d;
        public final float e;

        public static final class a {
            private long a;
            private long b;
            private long c;
            private float d;
            private float e;

            public g f() {
                return new g(this);
            }

            public a g(long j) {
                this.c = j;
                return this;
            }

            public a h(float f) {
                this.e = f;
                return this;
            }

            public a i(long j) {
                this.b = j;
                return this;
            }

            public a j(float f) {
                this.d = f;
                return this;
            }

            public a k(long j) {
                this.a = j;
                return this;
            }

            public a() {
                this.a = -9223372036854775807L;
                this.b = -9223372036854775807L;
                this.c = -9223372036854775807L;
                this.d = -3.4028235E38f;
                this.e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.a = gVar.a;
                this.b = gVar.b;
                this.c = gVar.c;
                this.d = gVar.d;
                this.e = gVar.e;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.e == gVar.e;
        }

        public int hashCode() {
            long j2 = this.a;
            long j3 = this.b;
            int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.c;
            int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
            float f2 = this.d;
            int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.e;
            return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
        }

        private g(a aVar) {
            this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e);
        }

        @Deprecated
        public g(long j2, long j3, long j4, float f2, float f3) {
            this.a = j2;
            this.b = j3;
            this.c = j4;
            this.d = f2;
            this.e = f3;
        }
    }

    public static final class h {
        private static final String j = q0.F0(0);
        private static final String k = q0.F0(1);
        private static final String l = q0.F0(2);
        private static final String m = q0.F0(3);
        private static final String n = q0.F0(4);
        private static final String o = q0.F0(5);
        private static final String p = q0.F0(6);
        private static final String q = q0.F0(7);
        public final Uri a;
        public final String b;
        public final f c;
        public final List<StreamKey> d;
        public final String e;
        public final y0<k> f;

        @Deprecated
        public final List<j> g;
        public final Object h;
        public final long i;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.a.equals(hVar.a) && Objects.equals(this.b, hVar.b) && Objects.equals(this.c, hVar.c) && this.d.equals(hVar.d) && Objects.equals(this.e, hVar.e) && this.f.equals(hVar.f) && Objects.equals(this.h, hVar.h) && this.i == hVar.i;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.d.hashCode()) * 31;
            String str2 = this.e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f.hashCode()) * 31;
            Object obj = this.h;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.i);
        }

        private h(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, y0<k> y0Var, Object obj, long j2) {
            this.a = uri;
            this.b = v.u(str);
            this.c = fVar;
            this.d = list;
            this.e = str2;
            this.f = y0Var;
            y0.a aVarO = y0.o();
            for (int i = 0; i < y0Var.size(); i++) {
                aVarO.i(((k) y0Var.get(i)).a().i());
            }
            this.g = aVarO.m();
            this.h = obj;
            this.i = j2;
        }
    }

    public static final class i {
        public static final i d = new a().d();
        private static final String e = q0.F0(0);
        private static final String f = q0.F0(1);
        private static final String g = q0.F0(2);
        public final Uri a;
        public final String b;
        public final Bundle c;

        public static final class a {
            private Uri a;
            private String b;
            private Bundle c;

            public i d() {
                return new i(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.a, iVar.a) && Objects.equals(this.b, iVar.b)) {
                if ((this.c == null) == (iVar.c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
        }
    }

    @Deprecated
    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    public static class k {
        private static final String h = q0.F0(0);
        private static final String i = q0.F0(1);
        private static final String j = q0.F0(2);
        private static final String k = q0.F0(3);
        private static final String l = q0.F0(4);
        private static final String m = q0.F0(5);
        private static final String n = q0.F0(6);
        public final Uri a;
        public final String b;
        public final String c;
        public final int d;
        public final int e;
        public final String f;
        public final String g;

        public static final class a {
            private Uri a;
            private String b;
            private String c;
            private int d;
            private int e;
            private String f;
            private String g;

            /* JADX INFO: Access modifiers changed from: private */
            public j i() {
                return new j(this);
            }

            private a(k kVar) {
                this.a = kVar.a;
                this.b = kVar.b;
                this.c = kVar.c;
                this.d = kVar.d;
                this.e = kVar.e;
                this.f = kVar.f;
                this.g = kVar.g;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.a.equals(kVar.a) && Objects.equals(this.b, kVar.b) && Objects.equals(this.c, kVar.c) && this.d == kVar.d && this.e == kVar.e && Objects.equals(this.f, kVar.f) && Objects.equals(this.g, kVar.g);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
            String str3 = this.f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    public static r b(Uri uri) {
        return new c().g(uri).a();
    }

    public static r c(String str) {
        return new c().h(str).a();
    }

    public c a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Objects.equals(this.a, rVar.a) && this.f.equals(rVar.f) && Objects.equals(this.b, rVar.b) && Objects.equals(this.d, rVar.d) && Objects.equals(this.e, rVar.e) && Objects.equals(this.h, rVar.h);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        h hVar = this.b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + this.f.hashCode()) * 31) + this.e.hashCode()) * 31) + this.h.hashCode();
    }

    private r(String str, e eVar, h hVar, g gVar, t tVar, i iVar) {
        this.a = str;
        this.b = hVar;
        this.c = hVar;
        this.d = gVar;
        this.e = tVar;
        this.f = eVar;
        this.g = eVar;
        this.h = iVar;
    }
}
