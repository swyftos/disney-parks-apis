package P0;

import K0.v;
import N0.C0574a;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f3635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f3639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f3640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f3645k;

    /* JADX INFO: compiled from: DataSpec.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f3646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f3649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f3650e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f3651f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f3652g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f3653h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3654i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f3655j;

        public g a() {
            C0574a.j(this.f3646a, "The uri must be set.");
            return new g(this.f3646a, this.f3647b, this.f3648c, this.f3649d, this.f3650e, this.f3651f, this.f3652g, this.f3653h, this.f3654i, this.f3655j);
        }

        public b b(int i5) {
            this.f3654i = i5;
            return this;
        }

        public b c(byte[] bArr) {
            this.f3649d = bArr;
            return this;
        }

        public b d(int i5) {
            this.f3648c = i5;
            return this;
        }

        public b e(Map<String, String> map) {
            this.f3650e = map;
            return this;
        }

        public b f(String str) {
            this.f3653h = str;
            return this;
        }

        public b g(long j5) {
            this.f3651f = j5;
            return this;
        }

        public b h(Uri uri) {
            this.f3646a = uri;
            return this;
        }

        public b i(String str) {
            this.f3646a = Uri.parse(str);
            return this;
        }

        public b() {
            this.f3648c = 1;
            this.f3650e = Collections.EMPTY_MAP;
            this.f3652g = -1L;
        }

        private b(g gVar) {
            this.f3646a = gVar.f3635a;
            this.f3647b = gVar.f3636b;
            this.f3648c = gVar.f3637c;
            this.f3649d = gVar.f3638d;
            this.f3650e = gVar.f3639e;
            this.f3651f = gVar.f3641g;
            this.f3652g = gVar.f3642h;
            this.f3653h = gVar.f3643i;
            this.f3654i = gVar.f3644j;
            this.f3655j = gVar.f3645k;
        }
    }

    static {
        v.a("media3.datasource");
    }

    public static String c(int i5) {
        if (i5 == 1) {
            return "GET";
        }
        if (i5 == 2) {
            return "POST";
        }
        if (i5 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f3637c);
    }

    public boolean d(int i5) {
        return (this.f3644j & i5) == i5;
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f3635a + ", " + this.f3641g + ", " + this.f3642h + ", " + this.f3643i + ", " + this.f3644j + "]";
    }

    private g(Uri uri, long j5, int i5, byte[] bArr, Map<String, String> map, long j6, long j7, String str, int i6, Object obj) {
        byte[] bArr2 = bArr;
        long j8 = j5 + j6;
        C0574a.a(j8 >= 0);
        C0574a.a(j6 >= 0);
        C0574a.a(j7 > 0 || j7 == -1);
        this.f3635a = (Uri) C0574a.e(uri);
        this.f3636b = j5;
        this.f3637c = i5;
        this.f3638d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f3639e = Collections.unmodifiableMap(new HashMap(map));
        this.f3641g = j6;
        this.f3640f = j8;
        this.f3642h = j7;
        this.f3643i = str;
        this.f3644j = i6;
        this.f3645k = obj;
    }
}
