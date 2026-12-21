package J0;

import M0.C1466a;
import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p267u5.AbstractC5173t;
import p267u5.AbstractC5174u;

/* JADX INFO: compiled from: MediaItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f3526i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3527j = M0.G.y0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3528k = M0.G.y0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3529l = M0.G.y0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f3530m = M0.G.y0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f3531n = M0.G.y0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f3532o = M0.G.y0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f3534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final h f3535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f3536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f3537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f3538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final e f3539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f3540h;

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class b {
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f3542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f3544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f3545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<Object> f3546f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3547g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private AbstractC5173t<k> f3548h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Object f3549i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f3550j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private w f3551k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g.a f3552l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private i f3553m;

        public u a() {
            h hVar;
            C1466a.g(this.f3545e.f3595b == null || this.f3545e.f3594a != null);
            Uri uri = this.f3542b;
            if (uri != null) {
                hVar = new h(uri, this.f3543c, this.f3545e.f3594a != null ? this.f3545e.i() : null, null, this.f3546f, this.f3547g, this.f3548h, this.f3549i, this.f3550j);
            } else {
                hVar = null;
            }
            String str = this.f3541a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarG = this.f3544d.g();
            g gVarF = this.f3552l.f();
            w wVar = this.f3551k;
            if (wVar == null) {
                wVar = w.f3668H;
            }
            return new u(str2, eVarG, hVar, gVarF, wVar, this.f3553m);
        }

        public c b(g gVar) {
            this.f3552l = gVar.a();
            return this;
        }

        public c c(String str) {
            this.f3541a = (String) C1466a.e(str);
            return this;
        }

        public c d(List<k> list) {
            this.f3548h = AbstractC5173t.v(list);
            return this;
        }

        public c e(Object obj) {
            this.f3549i = obj;
            return this;
        }

        public c f(Uri uri) {
            this.f3542b = uri;
            return this;
        }

        public c g(String str) {
            return f(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f3544d = new d.a();
            this.f3545e = new f.a();
            this.f3546f = Collections.EMPTY_LIST;
            this.f3548h = AbstractC5173t.B();
            this.f3552l = new g.a();
            this.f3553m = i.f3635d;
            this.f3550j = -9223372036854775807L;
        }

        private c(u uVar) {
            f.a aVar;
            this();
            this.f3544d = uVar.f3538f.a();
            this.f3541a = uVar.f3533a;
            this.f3551k = uVar.f3537e;
            this.f3552l = uVar.f3536d.a();
            this.f3553m = uVar.f3540h;
            h hVar = uVar.f3534b;
            if (hVar != null) {
                this.f3547g = hVar.f3630e;
                this.f3543c = hVar.f3627b;
                this.f3542b = hVar.f3626a;
                this.f3546f = hVar.f3629d;
                this.f3548h = hVar.f3631f;
                this.f3549i = hVar.f3633h;
                f fVar = hVar.f3628c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f3545e = aVar;
                this.f3550j = hVar.f3634i;
            }
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f3554h = new a().f();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3555i = M0.G.y0(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3556j = M0.G.y0(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3557k = M0.G.y0(2);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3558l = M0.G.y0(3);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f3559m = M0.G.y0(4);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f3560n = M0.G.y0(5);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f3561o = M0.G.y0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f3563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f3565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f3566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f3567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f3568g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f3569a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f3570b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f3571c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f3572d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f3573e;

            public d f() {
                return new d(this);
            }

            @Deprecated
            public e g() {
                return new e(this);
            }

            public a() {
                this.f3570b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f3569a = dVar.f3563b;
                this.f3570b = dVar.f3565d;
                this.f3571c = dVar.f3566e;
                this.f3572d = dVar.f3567f;
                this.f3573e = dVar.f3568g;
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
            return this.f3563b == dVar.f3563b && this.f3565d == dVar.f3565d && this.f3566e == dVar.f3566e && this.f3567f == dVar.f3567f && this.f3568g == dVar.f3568g;
        }

        public int hashCode() {
            long j10 = this.f3563b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f3565d;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f3566e ? 1 : 0)) * 31) + (this.f3567f ? 1 : 0)) * 31) + (this.f3568g ? 1 : 0);
        }

        private d(a aVar) {
            this.f3562a = M0.G.h1(aVar.f3569a);
            this.f3564c = M0.G.h1(aVar.f3570b);
            this.f3563b = aVar.f3569a;
            this.f3565d = aVar.f3570b;
            this.f3566e = aVar.f3571c;
            this.f3567f = aVar.f3572d;
            this.f3568g = aVar.f3573e;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final e f3574p = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3575l = M0.G.y0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f3576m = M0.G.y0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f3577n = M0.G.y0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f3578o = M0.G.y0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f3579p = M0.G.y0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f3580q = M0.G.y0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f3581r = M0.G.y0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f3582s = M0.G.y0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f3583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f3584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f3585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final AbstractC5174u<String, String> f3586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AbstractC5174u<String, String> f3587e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f3588f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f3589g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f3590h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public final AbstractC5173t<Integer> f3591i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractC5173t<Integer> f3592j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f3593k;

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.f3593k;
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
            return this.f3583a.equals(fVar.f3583a) && M0.G.c(this.f3585c, fVar.f3585c) && M0.G.c(this.f3587e, fVar.f3587e) && this.f3588f == fVar.f3588f && this.f3590h == fVar.f3590h && this.f3589g == fVar.f3589g && this.f3592j.equals(fVar.f3592j) && Arrays.equals(this.f3593k, fVar.f3593k);
        }

        public int hashCode() {
            int iHashCode = this.f3583a.hashCode() * 31;
            Uri uri = this.f3585c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f3587e.hashCode()) * 31) + (this.f3588f ? 1 : 0)) * 31) + (this.f3590h ? 1 : 0)) * 31) + (this.f3589g ? 1 : 0)) * 31) + this.f3592j.hashCode()) * 31) + Arrays.hashCode(this.f3593k);
        }

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f3594a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f3595b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC5174u<String, String> f3596c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f3597d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f3598e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f3599f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private AbstractC5173t<Integer> f3600g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f3601h;

            public f i() {
                return new f(this);
            }

            @Deprecated
            private a() {
                this.f3596c = AbstractC5174u.k();
                this.f3598e = true;
                this.f3600g = AbstractC5173t.B();
            }

            private a(f fVar) {
                this.f3594a = fVar.f3583a;
                this.f3595b = fVar.f3585c;
                this.f3596c = fVar.f3587e;
                this.f3597d = fVar.f3588f;
                this.f3598e = fVar.f3589g;
                this.f3599f = fVar.f3590h;
                this.f3600g = fVar.f3592j;
                this.f3601h = fVar.f3593k;
            }
        }

        private f(a aVar) {
            C1466a.g((aVar.f3599f && aVar.f3595b == null) ? false : true);
            UUID uuid = (UUID) C1466a.e(aVar.f3594a);
            this.f3583a = uuid;
            this.f3584b = uuid;
            this.f3585c = aVar.f3595b;
            this.f3586d = aVar.f3596c;
            this.f3587e = aVar.f3596c;
            this.f3588f = aVar.f3597d;
            this.f3590h = aVar.f3599f;
            this.f3589g = aVar.f3598e;
            this.f3591i = aVar.f3600g;
            this.f3592j = aVar.f3600g;
            this.f3593k = aVar.f3601h != null ? Arrays.copyOf(aVar.f3601h, aVar.f3601h.length) : null;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f3602f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f3603g = M0.G.y0(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f3604h = M0.G.y0(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3605i = M0.G.y0(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3606j = M0.G.y0(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3607k = M0.G.y0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f3609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f3611d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f3612e;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f3613a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f3614b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f3615c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f3616d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f3617e;

            public g f() {
                return new g(this);
            }

            public a g(long j10) {
                this.f3615c = j10;
                return this;
            }

            public a h(float f10) {
                this.f3617e = f10;
                return this;
            }

            public a i(long j10) {
                this.f3614b = j10;
                return this;
            }

            public a j(float f10) {
                this.f3616d = f10;
                return this;
            }

            public a k(long j10) {
                this.f3613a = j10;
                return this;
            }

            public a() {
                this.f3613a = -9223372036854775807L;
                this.f3614b = -9223372036854775807L;
                this.f3615c = -9223372036854775807L;
                this.f3616d = -3.4028235E38f;
                this.f3617e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f3613a = gVar.f3608a;
                this.f3614b = gVar.f3609b;
                this.f3615c = gVar.f3610c;
                this.f3616d = gVar.f3611d;
                this.f3617e = gVar.f3612e;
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
            return this.f3608a == gVar.f3608a && this.f3609b == gVar.f3609b && this.f3610c == gVar.f3610c && this.f3611d == gVar.f3611d && this.f3612e == gVar.f3612e;
        }

        public int hashCode() {
            long j10 = this.f3608a;
            long j11 = this.f3609b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f3610c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f3611d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f3612e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        private g(a aVar) {
            this(aVar.f3613a, aVar.f3614b, aVar.f3615c, aVar.f3616d, aVar.f3617e);
        }

        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f3608a = j10;
            this.f3609b = j11;
            this.f3610c = j12;
            this.f3611d = f10;
            this.f3612e = f11;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class h {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3618j = M0.G.y0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3619k = M0.G.y0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3620l = M0.G.y0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f3621m = M0.G.y0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f3622n = M0.G.y0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f3623o = M0.G.y0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f3624p = M0.G.y0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f3625q = M0.G.y0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f3628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Object> f3629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f3630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AbstractC5173t<k> f3631f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public final List<j> f3632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f3633h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f3634i;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f3626a.equals(hVar.f3626a) && M0.G.c(this.f3627b, hVar.f3627b) && M0.G.c(this.f3628c, hVar.f3628c) && M0.G.c(null, null) && this.f3629d.equals(hVar.f3629d) && M0.G.c(this.f3630e, hVar.f3630e) && this.f3631f.equals(hVar.f3631f) && M0.G.c(this.f3633h, hVar.f3633h) && M0.G.c(Long.valueOf(this.f3634i), Long.valueOf(hVar.f3634i));
        }

        public int hashCode() {
            int iHashCode = this.f3626a.hashCode() * 31;
            String str = this.f3627b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f3628c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f3629d.hashCode()) * 31;
            String str2 = this.f3630e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f3631f.hashCode()) * 31;
            Object obj = this.f3633h;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f3634i);
        }

        private h(Uri uri, String str, f fVar, b bVar, List<Object> list, String str2, AbstractC5173t<k> abstractC5173t, Object obj, long j10) {
            this.f3626a = uri;
            this.f3627b = y.p(str);
            this.f3628c = fVar;
            this.f3629d = list;
            this.f3630e = str2;
            this.f3631f = abstractC5173t;
            AbstractC5173t.a aVarS = AbstractC5173t.s();
            for (int i10 = 0; i10 < abstractC5173t.size(); i10++) {
                aVarS.a(abstractC5173t.get(i10).a().i());
            }
            this.f3632g = aVarS.k();
            this.f3633h = obj;
            this.f3634i = j10;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f3635d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f3636e = M0.G.y0(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f3637f = M0.G.y0(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f3638g = M0.G.y0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f3641c;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f3642a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f3643b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f3644c;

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
            if (M0.G.c(this.f3639a, iVar.f3639a) && M0.G.c(this.f3640b, iVar.f3640b)) {
                if ((this.f3641c == null) == (iVar.f3641c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f3639a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f3640b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f3641c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f3639a = aVar.f3642a;
            this.f3640b = aVar.f3643b;
            this.f3641c = aVar.f3644c;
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
        private static final String f3645h = M0.G.y0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3646i = M0.G.y0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3647j = M0.G.y0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3648k = M0.G.y0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3649l = M0.G.y0(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f3650m = M0.G.y0(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f3651n = M0.G.y0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3656e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f3657f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f3658g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f3659a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f3660b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f3661c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f3662d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f3663e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f3664f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f3665g;

            /* JADX INFO: Access modifiers changed from: private */
            public j i() {
                return new j(this);
            }

            private a(k kVar) {
                this.f3659a = kVar.f3652a;
                this.f3660b = kVar.f3653b;
                this.f3661c = kVar.f3654c;
                this.f3662d = kVar.f3655d;
                this.f3663e = kVar.f3656e;
                this.f3664f = kVar.f3657f;
                this.f3665g = kVar.f3658g;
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
            return this.f3652a.equals(kVar.f3652a) && M0.G.c(this.f3653b, kVar.f3653b) && M0.G.c(this.f3654c, kVar.f3654c) && this.f3655d == kVar.f3655d && this.f3656e == kVar.f3656e && M0.G.c(this.f3657f, kVar.f3657f) && M0.G.c(this.f3658g, kVar.f3658g);
        }

        public int hashCode() {
            int iHashCode = this.f3652a.hashCode() * 31;
            String str = this.f3653b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f3654c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f3655d) * 31) + this.f3656e) * 31;
            String str3 = this.f3657f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f3658g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f3652a = aVar.f3659a;
            this.f3653b = aVar.f3660b;
            this.f3654c = aVar.f3661c;
            this.f3655d = aVar.f3662d;
            this.f3656e = aVar.f3663e;
            this.f3657f = aVar.f3664f;
            this.f3658g = aVar.f3665g;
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
        return M0.G.c(this.f3533a, uVar.f3533a) && this.f3538f.equals(uVar.f3538f) && M0.G.c(this.f3534b, uVar.f3534b) && M0.G.c(this.f3536d, uVar.f3536d) && M0.G.c(this.f3537e, uVar.f3537e) && M0.G.c(this.f3540h, uVar.f3540h);
    }

    public int hashCode() {
        int iHashCode = this.f3533a.hashCode() * 31;
        h hVar = this.f3534b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f3536d.hashCode()) * 31) + this.f3538f.hashCode()) * 31) + this.f3537e.hashCode()) * 31) + this.f3540h.hashCode();
    }

    private u(String str, e eVar, h hVar, g gVar, w wVar, i iVar) {
        this.f3533a = str;
        this.f3534b = hVar;
        this.f3535c = hVar;
        this.f3536d = gVar;
        this.f3537e = wVar;
        this.f3538f = eVar;
        this.f3539g = eVar;
        this.f3540h = iVar;
    }
}
