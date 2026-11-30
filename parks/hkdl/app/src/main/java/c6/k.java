package c6;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f10896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f10899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f10900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f10901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f10902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f10904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f10906k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f10907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f10908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10909c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f10910d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f10911e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f10912f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f10913g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f10914h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f10915i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f10916j;

        public k a() {
            com.google.common.base.p.t(this.f10907a, "The uri must be set.");
            return new k(this.f10907a, this.f10908b, this.f10909c, this.f10910d, this.f10911e, this.f10912f, this.f10913g, this.f10914h, this.f10915i, this.f10916j);
        }

        public b b(int i6) {
            this.f10915i = i6;
            return this;
        }

        public b c(byte[] bArr) {
            this.f10910d = bArr;
            return this;
        }

        public b d(int i6) {
            this.f10909c = i6;
            return this;
        }

        public b e(Map<String, String> map) {
            this.f10911e = map;
            return this;
        }

        public b f(String str) {
            this.f10914h = str;
            return this;
        }

        public b g(long j6) {
            this.f10913g = j6;
            return this;
        }

        public b h(long j6) {
            this.f10912f = j6;
            return this;
        }

        public b i(Uri uri) {
            this.f10907a = uri;
            return this;
        }

        public b j(String str) {
            this.f10907a = Uri.parse(str);
            return this;
        }

        public b k(long j6) {
            this.f10908b = j6;
            return this;
        }

        public b() {
            this.f10909c = 1;
            this.f10911e = Collections.EMPTY_MAP;
            this.f10913g = -1L;
        }

        private b(k kVar) {
            this.f10907a = kVar.f10896a;
            this.f10908b = kVar.f10897b;
            this.f10909c = kVar.f10898c;
            this.f10910d = kVar.f10899d;
            this.f10911e = kVar.f10900e;
            this.f10912f = kVar.f10902g;
            this.f10913g = kVar.f10903h;
            this.f10914h = kVar.f10904i;
            this.f10915i = kVar.f10905j;
            this.f10916j = kVar.f10906k;
        }
    }

    static {
        x5.s.a("media3.datasource");
    }

    public static String c(int i6) {
        if (i6 == 1) {
            return "GET";
        }
        if (i6 == 2) {
            return "POST";
        }
        if (i6 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f10898c);
    }

    public boolean d(int i6) {
        return (this.f10905j & i6) == i6;
    }

    public k e(long j6) {
        long j7 = this.f10903h;
        return f(j6, j7 != -1 ? j7 - j6 : -1L);
    }

    public k f(long j6, long j7) {
        return (j6 == 0 && this.f10903h == j7) ? this : new k(this.f10896a, this.f10897b, this.f10898c, this.f10899d, this.f10900e, this.f10902g + j6, j7, this.f10904i, this.f10905j, this.f10906k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f10896a + ", " + this.f10902g + ", " + this.f10903h + ", " + this.f10904i + ", " + this.f10905j + "]";
    }

    public k(Uri uri) {
        this(uri, 0L, -1L);
    }

    public k(Uri uri, long j6, long j7) {
        this(uri, j6, j7, null);
    }

    @Deprecated
    public k(Uri uri, long j6, long j7, String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j6, j7, str, 0, null);
    }

    private k(Uri uri, long j6, int i6, byte[] bArr, Map<String, String> map, long j7, long j8, String str, int i7, Object obj) {
        byte[] bArr2 = bArr;
        long j9 = j6 + j7;
        com.google.common.base.p.d(j9 >= 0);
        com.google.common.base.p.d(j7 >= 0);
        com.google.common.base.p.d(j8 > 0 || j8 == -1);
        this.f10896a = (Uri) com.google.common.base.p.s(uri);
        this.f10897b = j6;
        this.f10898c = i6;
        this.f10899d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f10900e = Collections.unmodifiableMap(new HashMap(map));
        this.f10902g = j7;
        this.f10901f = j9;
        this.f10903h = j8;
        this.f10904i = str;
        this.f10905j = i7;
        this.f10906k = obj;
    }
}
