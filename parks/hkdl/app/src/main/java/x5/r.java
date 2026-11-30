package x5;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f23181i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f23182j = t0.F0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f23183k = t0.F0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f23184l = t0.F0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f23185m = t0.F0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f23186n = t0.F0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f23187o = t0.F0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f23189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final h f23190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f23191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f23192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f23193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final e f23194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f23195h;

    public static final class b {
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f23197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f23198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f23199d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f23200e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<StreamKey> f23201f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f23202g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.google.common.collect.j0<k> f23203h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Object f23204i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f23205j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private t f23206k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g.a f23207l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private i f23208m;

        public r a() {
            h hVar;
            com.google.common.base.p.y(this.f23200e.f23253b == null || this.f23200e.f23252a != null);
            Uri uri = this.f23197b;
            if (uri != null) {
                hVar = new h(uri, this.f23198c, this.f23200e.f23252a != null ? this.f23200e.i() : null, null, this.f23201f, this.f23202g, this.f23203h, this.f23204i, this.f23205j);
            } else {
                hVar = null;
            }
            String str = this.f23196a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarH = this.f23199d.h();
            g gVarF = this.f23207l.f();
            t tVar = this.f23206k;
            if (tVar == null) {
                tVar = t.J;
            }
            return new r(str2, eVarH, hVar, gVarF, tVar, this.f23208m);
        }

        public c b(String str) {
            this.f23202g = str;
            return this;
        }

        public c c(g gVar) {
            this.f23207l = gVar.a();
            return this;
        }

        public c d(String str) {
            this.f23196a = (String) com.google.common.base.p.s(str);
            return this;
        }

        public c e(String str) {
            this.f23198c = str;
            return this;
        }

        public c f(List<StreamKey> list) {
            this.f23201f = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public c g(List<k> list) {
            this.f23203h = com.google.common.collect.j0.q(list);
            return this;
        }

        public c h(Object obj) {
            this.f23204i = obj;
            return this;
        }

        public c i(Uri uri) {
            this.f23197b = uri;
            return this;
        }

        public c j(String str) {
            return i(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f23199d = new d.a();
            this.f23200e = new f.a();
            this.f23201f = Collections.EMPTY_LIST;
            this.f23203h = com.google.common.collect.j0.w();
            this.f23207l = new g.a();
            this.f23208m = i.f23293d;
            this.f23205j = -9223372036854775807L;
        }

        private c(r rVar) {
            f.a aVar;
            this();
            this.f23199d = rVar.f23193f.a();
            this.f23196a = rVar.f23188a;
            this.f23206k = rVar.f23192e;
            this.f23207l = rVar.f23191d.a();
            this.f23208m = rVar.f23195h;
            h hVar = rVar.f23189b;
            if (hVar != null) {
                this.f23202g = hVar.f23288e;
                this.f23198c = hVar.f23285b;
                this.f23197b = hVar.f23284a;
                this.f23201f = hVar.f23287d;
                this.f23203h = hVar.f23289f;
                this.f23204i = hVar.f23291h;
                f fVar = hVar.f23286c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f23200e = aVar;
                this.f23205j = hVar.f23292i;
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final d f23209i = new a().g();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f23210j = t0.F0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f23211k = t0.F0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f23212l = t0.F0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f23213m = t0.F0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f23214n = t0.F0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f23215o = t0.F0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f23216p = t0.F0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f23217q = t0.F0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f23220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f23221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f23222e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f23223f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f23224g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f23225h;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f23226a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f23227b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f23228c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f23229d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f23230e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f23231f;

            public d g() {
                return new d(this);
            }

            @Deprecated
            public e h() {
                return new e(this);
            }

            public a() {
                this.f23227b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f23226a = dVar.f23219b;
                this.f23227b = dVar.f23221d;
                this.f23228c = dVar.f23222e;
                this.f23229d = dVar.f23223f;
                this.f23230e = dVar.f23224g;
                this.f23231f = dVar.f23225h;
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
            return this.f23219b == dVar.f23219b && this.f23221d == dVar.f23221d && this.f23222e == dVar.f23222e && this.f23223f == dVar.f23223f && this.f23224g == dVar.f23224g && this.f23225h == dVar.f23225h;
        }

        public int hashCode() {
            long j6 = this.f23219b;
            int i6 = ((int) (j6 ^ (j6 >>> 32))) * 31;
            long j7 = this.f23221d;
            return ((((((((i6 + ((int) ((j7 >>> 32) ^ j7))) * 31) + (this.f23222e ? 1 : 0)) * 31) + (this.f23223f ? 1 : 0)) * 31) + (this.f23224g ? 1 : 0)) * 31) + (this.f23225h ? 1 : 0);
        }

        private d(a aVar) {
            this.f23218a = t0.F1(aVar.f23226a);
            this.f23220c = t0.F1(aVar.f23227b);
            this.f23219b = aVar.f23226a;
            this.f23221d = aVar.f23227b;
            this.f23222e = aVar.f23228c;
            this.f23223f = aVar.f23229d;
            this.f23224g = aVar.f23230e;
            this.f23225h = aVar.f23231f;
        }
    }

    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f23232r = new d.a().h();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f23233l = t0.F0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f23234m = t0.F0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f23235n = t0.F0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f23236o = t0.F0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f23237p = t0.F0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f23238q = t0.F0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f23239r = t0.F0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f23240s = t0.F0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f23241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f23242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f23243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final com.google.common.collect.l0<String, String> f23244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.google.common.collect.l0<String, String> f23245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f23246f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f23247g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f23248h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public final com.google.common.collect.j0<Integer> f23249i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final com.google.common.collect.j0<Integer> f23250j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f23251k;

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.f23251k;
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
            return this.f23241a.equals(fVar.f23241a) && Objects.equals(this.f23243c, fVar.f23243c) && Objects.equals(this.f23245e, fVar.f23245e) && this.f23246f == fVar.f23246f && this.f23248h == fVar.f23248h && this.f23247g == fVar.f23247g && this.f23250j.equals(fVar.f23250j) && Arrays.equals(this.f23251k, fVar.f23251k);
        }

        public int hashCode() {
            int iHashCode = this.f23241a.hashCode() * 31;
            Uri uri = this.f23243c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f23245e.hashCode()) * 31) + (this.f23246f ? 1 : 0)) * 31) + (this.f23248h ? 1 : 0)) * 31) + (this.f23247g ? 1 : 0)) * 31) + this.f23250j.hashCode()) * 31) + Arrays.hashCode(this.f23251k);
        }

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f23252a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f23253b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private com.google.common.collect.l0<String, String> f23254c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f23255d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f23256e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f23257f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private com.google.common.collect.j0<Integer> f23258g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f23259h;

            public f i() {
                return new f(this);
            }

            @Deprecated
            private a() {
                this.f23254c = com.google.common.collect.l0.n();
                this.f23256e = true;
                this.f23258g = com.google.common.collect.j0.w();
            }

            private a(f fVar) {
                this.f23252a = fVar.f23241a;
                this.f23253b = fVar.f23243c;
                this.f23254c = fVar.f23245e;
                this.f23255d = fVar.f23246f;
                this.f23256e = fVar.f23247g;
                this.f23257f = fVar.f23248h;
                this.f23258g = fVar.f23250j;
                this.f23259h = fVar.f23251k;
            }
        }

        private f(a aVar) {
            com.google.common.base.p.y((aVar.f23257f && aVar.f23253b == null) ? false : true);
            UUID uuid = (UUID) com.google.common.base.p.s(aVar.f23252a);
            this.f23241a = uuid;
            this.f23242b = uuid;
            this.f23243c = aVar.f23253b;
            this.f23244d = aVar.f23254c;
            this.f23245e = aVar.f23254c;
            this.f23246f = aVar.f23255d;
            this.f23248h = aVar.f23257f;
            this.f23247g = aVar.f23256e;
            this.f23249i = aVar.f23258g;
            this.f23250j = aVar.f23258g;
            this.f23251k = aVar.f23259h != null ? Arrays.copyOf(aVar.f23259h, aVar.f23259h.length) : null;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f23260f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f23261g = t0.F0(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f23262h = t0.F0(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f23263i = t0.F0(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f23264j = t0.F0(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f23265k = t0.F0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f23268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f23269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f23270e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f23271a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f23272b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f23273c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f23274d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f23275e;

            public g f() {
                return new g(this);
            }

            public a g(long j6) {
                this.f23273c = j6;
                return this;
            }

            public a h(float f6) {
                this.f23275e = f6;
                return this;
            }

            public a i(long j6) {
                this.f23272b = j6;
                return this;
            }

            public a j(float f6) {
                this.f23274d = f6;
                return this;
            }

            public a k(long j6) {
                this.f23271a = j6;
                return this;
            }

            public a() {
                this.f23271a = -9223372036854775807L;
                this.f23272b = -9223372036854775807L;
                this.f23273c = -9223372036854775807L;
                this.f23274d = -3.4028235E38f;
                this.f23275e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f23271a = gVar.f23266a;
                this.f23272b = gVar.f23267b;
                this.f23273c = gVar.f23268c;
                this.f23274d = gVar.f23269d;
                this.f23275e = gVar.f23270e;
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
            return this.f23266a == gVar.f23266a && this.f23267b == gVar.f23267b && this.f23268c == gVar.f23268c && this.f23269d == gVar.f23269d && this.f23270e == gVar.f23270e;
        }

        public int hashCode() {
            long j6 = this.f23266a;
            long j7 = this.f23267b;
            int i6 = ((((int) (j6 ^ (j6 >>> 32))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31;
            long j8 = this.f23268c;
            int i7 = (i6 + ((int) ((j8 >>> 32) ^ j8))) * 31;
            float f6 = this.f23269d;
            int iFloatToIntBits = (i7 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f23270e;
            return iFloatToIntBits + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0);
        }

        private g(a aVar) {
            this(aVar.f23271a, aVar.f23272b, aVar.f23273c, aVar.f23274d, aVar.f23275e);
        }

        @Deprecated
        public g(long j6, long j7, long j8, float f6, float f7) {
            this.f23266a = j6;
            this.f23267b = j7;
            this.f23268c = j8;
            this.f23269d = f6;
            this.f23270e = f7;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f23276j = t0.F0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f23277k = t0.F0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f23278l = t0.F0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f23279m = t0.F0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f23280n = t0.F0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f23281o = t0.F0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f23282p = t0.F0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f23283q = t0.F0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f23284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f23286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<StreamKey> f23287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f23288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.google.common.collect.j0<k> f23289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public final List<j> f23290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f23291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f23292i;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f23284a.equals(hVar.f23284a) && Objects.equals(this.f23285b, hVar.f23285b) && Objects.equals(this.f23286c, hVar.f23286c) && this.f23287d.equals(hVar.f23287d) && Objects.equals(this.f23288e, hVar.f23288e) && this.f23289f.equals(hVar.f23289f) && Objects.equals(this.f23291h, hVar.f23291h) && this.f23292i == hVar.f23292i;
        }

        public int hashCode() {
            int iHashCode = this.f23284a.hashCode() * 31;
            String str = this.f23285b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f23286c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f23287d.hashCode()) * 31;
            String str2 = this.f23288e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f23289f.hashCode()) * 31;
            Object obj = this.f23291h;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f23292i);
        }

        private h(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, com.google.common.collect.j0<k> j0Var, Object obj, long j6) {
            this.f23284a = uri;
            this.f23285b = v.u(str);
            this.f23286c = fVar;
            this.f23287d = list;
            this.f23288e = str2;
            this.f23289f = j0Var;
            com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
            for (int i6 = 0; i6 < j0Var.size(); i6++) {
                aVarM.i(((k) j0Var.get(i6)).a().j());
            }
            this.f23290g = aVarM.m();
            this.f23291h = obj;
            this.f23292i = j6;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f23293d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f23294e = t0.F0(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f23295f = t0.F0(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f23296g = t0.F0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f23297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f23299c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f23300a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f23301b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f23302c;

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
            if (Objects.equals(this.f23297a, iVar.f23297a) && Objects.equals(this.f23298b, iVar.f23298b)) {
                if ((this.f23299c == null) == (iVar.f23299c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f23297a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f23298b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f23299c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f23297a = aVar.f23300a;
            this.f23298b = aVar.f23301b;
            this.f23299c = aVar.f23302c;
        }
    }

    @Deprecated
    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    public static class k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f23303h = t0.F0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f23304i = t0.F0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f23305j = t0.F0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f23306k = t0.F0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f23307l = t0.F0(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f23308m = t0.F0(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f23309n = t0.F0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f23310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f23312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23314e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f23315f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f23316g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f23317a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f23318b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f23319c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f23320d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f23321e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f23322f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f23323g;

            /* JADX INFO: Access modifiers changed from: private */
            public j j() {
                return new j(this);
            }

            public k i() {
                return new k(this);
            }

            public a(Uri uri) {
                this.f23317a = uri;
            }

            private a(k kVar) {
                this.f23317a = kVar.f23310a;
                this.f23318b = kVar.f23311b;
                this.f23319c = kVar.f23312c;
                this.f23320d = kVar.f23313d;
                this.f23321e = kVar.f23314e;
                this.f23322f = kVar.f23315f;
                this.f23323g = kVar.f23316g;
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
            return this.f23310a.equals(kVar.f23310a) && Objects.equals(this.f23311b, kVar.f23311b) && Objects.equals(this.f23312c, kVar.f23312c) && this.f23313d == kVar.f23313d && this.f23314e == kVar.f23314e && Objects.equals(this.f23315f, kVar.f23315f) && Objects.equals(this.f23316g, kVar.f23316g);
        }

        public int hashCode() {
            int iHashCode = this.f23310a.hashCode() * 31;
            String str = this.f23311b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f23312c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f23313d) * 31) + this.f23314e) * 31;
            String str3 = this.f23315f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f23316g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f23310a = aVar.f23317a;
            this.f23311b = aVar.f23318b;
            this.f23312c = aVar.f23319c;
            this.f23313d = aVar.f23320d;
            this.f23314e = aVar.f23321e;
            this.f23315f = aVar.f23322f;
            this.f23316g = aVar.f23323g;
        }
    }

    public static r b(Uri uri) {
        return new c().i(uri).a();
    }

    public static r c(String str) {
        return new c().j(str).a();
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
        return Objects.equals(this.f23188a, rVar.f23188a) && this.f23193f.equals(rVar.f23193f) && Objects.equals(this.f23189b, rVar.f23189b) && Objects.equals(this.f23191d, rVar.f23191d) && Objects.equals(this.f23192e, rVar.f23192e) && Objects.equals(this.f23195h, rVar.f23195h);
    }

    public int hashCode() {
        int iHashCode = this.f23188a.hashCode() * 31;
        h hVar = this.f23189b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f23191d.hashCode()) * 31) + this.f23193f.hashCode()) * 31) + this.f23192e.hashCode()) * 31) + this.f23195h.hashCode();
    }

    private r(String str, e eVar, h hVar, g gVar, t tVar, i iVar) {
        this.f23188a = str;
        this.f23189b = hVar;
        this.f23190c = hVar;
        this.f23191d = gVar;
        this.f23192e = tVar;
        this.f23193f = eVar;
        this.f23194g = eVar;
        this.f23195h = iVar;
    }
}
