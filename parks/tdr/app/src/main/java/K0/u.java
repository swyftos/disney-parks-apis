package K0;

import N0.C0574a;
import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MediaItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f1971i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f1972j = N0.G.y0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1973k = N0.G.y0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1974l = N0.G.y0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f1975m = N0.G.y0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f1976n = N0.G.y0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f1977o = N0.G.y0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f1979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final h f1980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f1981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f1982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f1983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final e f1984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f1985h;

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class b {
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f1987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f1989d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f1990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<Object> f1991f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f1992g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private v5.t<k> f1993h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Object f1994i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f1995j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private w f1996k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g.a f1997l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private i f1998m;

        public u a() {
            h hVar;
            C0574a.g(this.f1990e.f2040b == null || this.f1990e.f2039a != null);
            Uri uri = this.f1987b;
            if (uri != null) {
                hVar = new h(uri, this.f1988c, this.f1990e.f2039a != null ? this.f1990e.i() : null, null, this.f1991f, this.f1992g, this.f1993h, this.f1994i, this.f1995j);
            } else {
                hVar = null;
            }
            String str = this.f1986a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarG = this.f1989d.g();
            g gVarF = this.f1997l.f();
            w wVar = this.f1996k;
            if (wVar == null) {
                wVar = w.f2113H;
            }
            return new u(str2, eVarG, hVar, gVarF, wVar, this.f1998m);
        }

        public c b(g gVar) {
            this.f1997l = gVar.a();
            return this;
        }

        public c c(String str) {
            this.f1986a = (String) C0574a.e(str);
            return this;
        }

        public c d(List<k> list) {
            this.f1993h = v5.t.v(list);
            return this;
        }

        public c e(Object obj) {
            this.f1994i = obj;
            return this;
        }

        public c f(Uri uri) {
            this.f1987b = uri;
            return this;
        }

        public c g(String str) {
            return f(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f1989d = new d.a();
            this.f1990e = new f.a();
            this.f1991f = Collections.EMPTY_LIST;
            this.f1993h = v5.t.z();
            this.f1997l = new g.a();
            this.f1998m = i.f2080d;
            this.f1995j = -9223372036854775807L;
        }

        private c(u uVar) {
            f.a aVar;
            this();
            this.f1989d = uVar.f1983f.a();
            this.f1986a = uVar.f1978a;
            this.f1996k = uVar.f1982e;
            this.f1997l = uVar.f1981d.a();
            this.f1998m = uVar.f1985h;
            h hVar = uVar.f1979b;
            if (hVar != null) {
                this.f1992g = hVar.f2075e;
                this.f1988c = hVar.f2072b;
                this.f1987b = hVar.f2071a;
                this.f1991f = hVar.f2074d;
                this.f1993h = hVar.f2076f;
                this.f1994i = hVar.f2078h;
                f fVar = hVar.f2073c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f1990e = aVar;
                this.f1995j = hVar.f2079i;
            }
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f1999h = new a().f();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f2000i = N0.G.y0(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2001j = N0.G.y0(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2002k = N0.G.y0(2);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2003l = N0.G.y0(3);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2004m = N0.G.y0(4);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f2005n = N0.G.y0(5);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f2006o = N0.G.y0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f2010d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2011e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f2012f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f2013g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f2014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f2015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f2016c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f2017d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f2018e;

            public d f() {
                return new d(this);
            }

            @Deprecated
            public e g() {
                return new e(this);
            }

            public a() {
                this.f2015b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f2014a = dVar.f2008b;
                this.f2015b = dVar.f2010d;
                this.f2016c = dVar.f2011e;
                this.f2017d = dVar.f2012f;
                this.f2018e = dVar.f2013g;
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
            return this.f2008b == dVar.f2008b && this.f2010d == dVar.f2010d && this.f2011e == dVar.f2011e && this.f2012f == dVar.f2012f && this.f2013g == dVar.f2013g;
        }

        public int hashCode() {
            long j5 = this.f2008b;
            int i5 = ((int) (j5 ^ (j5 >>> 32))) * 31;
            long j6 = this.f2010d;
            return ((((((i5 + ((int) ((j6 >>> 32) ^ j6))) * 31) + (this.f2011e ? 1 : 0)) * 31) + (this.f2012f ? 1 : 0)) * 31) + (this.f2013g ? 1 : 0);
        }

        private d(a aVar) {
            this.f2007a = N0.G.h1(aVar.f2014a);
            this.f2009c = N0.G.h1(aVar.f2015b);
            this.f2008b = aVar.f2014a;
            this.f2010d = aVar.f2015b;
            this.f2011e = aVar.f2016c;
            this.f2012f = aVar.f2017d;
            this.f2013g = aVar.f2018e;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final e f2019p = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2020l = N0.G.y0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2021m = N0.G.y0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2022n = N0.G.y0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f2023o = N0.G.y0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f2024p = N0.G.y0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f2025q = N0.G.y0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f2026r = N0.G.y0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f2027s = N0.G.y0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f2028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f2029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f2030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final v5.u<String, String> f2031d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final v5.u<String, String> f2032e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f2033f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f2034g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2035h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public final v5.t<Integer> f2036i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final v5.t<Integer> f2037j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f2038k;

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.f2038k;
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
            return this.f2028a.equals(fVar.f2028a) && N0.G.c(this.f2030c, fVar.f2030c) && N0.G.c(this.f2032e, fVar.f2032e) && this.f2033f == fVar.f2033f && this.f2035h == fVar.f2035h && this.f2034g == fVar.f2034g && this.f2037j.equals(fVar.f2037j) && Arrays.equals(this.f2038k, fVar.f2038k);
        }

        public int hashCode() {
            int iHashCode = this.f2028a.hashCode() * 31;
            Uri uri = this.f2030c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f2032e.hashCode()) * 31) + (this.f2033f ? 1 : 0)) * 31) + (this.f2035h ? 1 : 0)) * 31) + (this.f2034g ? 1 : 0)) * 31) + this.f2037j.hashCode()) * 31) + Arrays.hashCode(this.f2038k);
        }

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f2039a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f2040b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private v5.u<String, String> f2041c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f2042d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f2043e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f2044f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private v5.t<Integer> f2045g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f2046h;

            public f i() {
                return new f(this);
            }

            @Deprecated
            private a() {
                this.f2041c = v5.u.l();
                this.f2043e = true;
                this.f2045g = v5.t.z();
            }

            private a(f fVar) {
                this.f2039a = fVar.f2028a;
                this.f2040b = fVar.f2030c;
                this.f2041c = fVar.f2032e;
                this.f2042d = fVar.f2033f;
                this.f2043e = fVar.f2034g;
                this.f2044f = fVar.f2035h;
                this.f2045g = fVar.f2037j;
                this.f2046h = fVar.f2038k;
            }
        }

        private f(a aVar) {
            C0574a.g((aVar.f2044f && aVar.f2040b == null) ? false : true);
            UUID uuid = (UUID) C0574a.e(aVar.f2039a);
            this.f2028a = uuid;
            this.f2029b = uuid;
            this.f2030c = aVar.f2040b;
            this.f2031d = aVar.f2041c;
            this.f2032e = aVar.f2041c;
            this.f2033f = aVar.f2042d;
            this.f2035h = aVar.f2044f;
            this.f2034g = aVar.f2043e;
            this.f2036i = aVar.f2045g;
            this.f2037j = aVar.f2045g;
            this.f2038k = aVar.f2046h != null ? Arrays.copyOf(aVar.f2046h, aVar.f2046h.length) : null;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f2047f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f2048g = N0.G.y0(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f2049h = N0.G.y0(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f2050i = N0.G.y0(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2051j = N0.G.y0(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2052k = N0.G.y0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f2056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f2057e;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f2058a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f2059b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f2060c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f2061d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f2062e;

            public g f() {
                return new g(this);
            }

            public a g(long j5) {
                this.f2060c = j5;
                return this;
            }

            public a h(float f5) {
                this.f2062e = f5;
                return this;
            }

            public a i(long j5) {
                this.f2059b = j5;
                return this;
            }

            public a j(float f5) {
                this.f2061d = f5;
                return this;
            }

            public a k(long j5) {
                this.f2058a = j5;
                return this;
            }

            public a() {
                this.f2058a = -9223372036854775807L;
                this.f2059b = -9223372036854775807L;
                this.f2060c = -9223372036854775807L;
                this.f2061d = -3.4028235E38f;
                this.f2062e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f2058a = gVar.f2053a;
                this.f2059b = gVar.f2054b;
                this.f2060c = gVar.f2055c;
                this.f2061d = gVar.f2056d;
                this.f2062e = gVar.f2057e;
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
            return this.f2053a == gVar.f2053a && this.f2054b == gVar.f2054b && this.f2055c == gVar.f2055c && this.f2056d == gVar.f2056d && this.f2057e == gVar.f2057e;
        }

        public int hashCode() {
            long j5 = this.f2053a;
            long j6 = this.f2054b;
            int i5 = ((((int) (j5 ^ (j5 >>> 32))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f2055c;
            int i6 = (i5 + ((int) ((j7 >>> 32) ^ j7))) * 31;
            float f5 = this.f2056d;
            int iFloatToIntBits = (i6 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f2057e;
            return iFloatToIntBits + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0);
        }

        private g(a aVar) {
            this(aVar.f2058a, aVar.f2059b, aVar.f2060c, aVar.f2061d, aVar.f2062e);
        }

        @Deprecated
        public g(long j5, long j6, long j7, float f5, float f6) {
            this.f2053a = j5;
            this.f2054b = j6;
            this.f2055c = j7;
            this.f2056d = f5;
            this.f2057e = f6;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class h {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2063j = N0.G.y0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2064k = N0.G.y0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2065l = N0.G.y0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2066m = N0.G.y0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2067n = N0.G.y0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f2068o = N0.G.y0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f2069p = N0.G.y0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f2070q = N0.G.y0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f2073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Object> f2074d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f2075e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final v5.t<k> f2076f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public final List<j> f2077g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f2078h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f2079i;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f2071a.equals(hVar.f2071a) && N0.G.c(this.f2072b, hVar.f2072b) && N0.G.c(this.f2073c, hVar.f2073c) && N0.G.c(null, null) && this.f2074d.equals(hVar.f2074d) && N0.G.c(this.f2075e, hVar.f2075e) && this.f2076f.equals(hVar.f2076f) && N0.G.c(this.f2078h, hVar.f2078h) && N0.G.c(Long.valueOf(this.f2079i), Long.valueOf(hVar.f2079i));
        }

        public int hashCode() {
            int iHashCode = this.f2071a.hashCode() * 31;
            String str = this.f2072b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f2073c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f2074d.hashCode()) * 31;
            String str2 = this.f2075e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f2076f.hashCode()) * 31;
            Object obj = this.f2078h;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f2079i);
        }

        private h(Uri uri, String str, f fVar, b bVar, List<Object> list, String str2, v5.t<k> tVar, Object obj, long j5) {
            this.f2071a = uri;
            this.f2072b = y.p(str);
            this.f2073c = fVar;
            this.f2074d = list;
            this.f2075e = str2;
            this.f2076f = tVar;
            v5.t.a aVarS = v5.t.s();
            for (int i5 = 0; i5 < tVar.size(); i5++) {
                aVarS.h(((k) tVar.get(i5)).a().i());
            }
            this.f2077g = aVarS.k();
            this.f2078h = obj;
            this.f2079i = j5;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f2080d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f2081e = N0.G.y0(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f2082f = N0.G.y0(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f2083g = N0.G.y0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f2086c;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f2087a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f2088b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f2089c;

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
            if (N0.G.c(this.f2084a, iVar.f2084a) && N0.G.c(this.f2085b, iVar.f2085b)) {
                if ((this.f2086c == null) == (iVar.f2086c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f2084a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f2085b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f2086c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f2084a = aVar.f2087a;
            this.f2085b = aVar.f2088b;
            this.f2086c = aVar.f2089c;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @Deprecated
    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f2090h = N0.G.y0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f2091i = N0.G.y0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2092j = N0.G.y0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2093k = N0.G.y0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2094l = N0.G.y0(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2095m = N0.G.y0(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2096n = N0.G.y0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f2102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f2103g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f2104a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f2105b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f2106c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f2107d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f2108e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f2109f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f2110g;

            /* JADX INFO: Access modifiers changed from: private */
            public j i() {
                return new j(this);
            }

            private a(k kVar) {
                this.f2104a = kVar.f2097a;
                this.f2105b = kVar.f2098b;
                this.f2106c = kVar.f2099c;
                this.f2107d = kVar.f2100d;
                this.f2108e = kVar.f2101e;
                this.f2109f = kVar.f2102f;
                this.f2110g = kVar.f2103g;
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
            return this.f2097a.equals(kVar.f2097a) && N0.G.c(this.f2098b, kVar.f2098b) && N0.G.c(this.f2099c, kVar.f2099c) && this.f2100d == kVar.f2100d && this.f2101e == kVar.f2101e && N0.G.c(this.f2102f, kVar.f2102f) && N0.G.c(this.f2103g, kVar.f2103g);
        }

        public int hashCode() {
            int iHashCode = this.f2097a.hashCode() * 31;
            String str = this.f2098b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f2099c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f2100d) * 31) + this.f2101e) * 31;
            String str3 = this.f2102f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f2103g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f2097a = aVar.f2104a;
            this.f2098b = aVar.f2105b;
            this.f2099c = aVar.f2106c;
            this.f2100d = aVar.f2107d;
            this.f2101e = aVar.f2108e;
            this.f2102f = aVar.f2109f;
            this.f2103g = aVar.f2110g;
        }
    }

    public static u b(Uri uri) {
        return new c().f(uri).a();
    }

    public static u c(String str) {
        return new c().g(str).a();
    }

    public c a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return N0.G.c(this.f1978a, uVar.f1978a) && this.f1983f.equals(uVar.f1983f) && N0.G.c(this.f1979b, uVar.f1979b) && N0.G.c(this.f1981d, uVar.f1981d) && N0.G.c(this.f1982e, uVar.f1982e) && N0.G.c(this.f1985h, uVar.f1985h);
    }

    public int hashCode() {
        int iHashCode = this.f1978a.hashCode() * 31;
        h hVar = this.f1979b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f1981d.hashCode()) * 31) + this.f1983f.hashCode()) * 31) + this.f1982e.hashCode()) * 31) + this.f1985h.hashCode();
    }

    private u(String str, e eVar, h hVar, g gVar, w wVar, i iVar) {
        this.f1978a = str;
        this.f1979b = hVar;
        this.f1980c = hVar;
        this.f1981d = gVar;
        this.f1982e = wVar;
        this.f1983f = eVar;
        this.f1984g = eVar;
        this.f1985h = iVar;
    }
}
