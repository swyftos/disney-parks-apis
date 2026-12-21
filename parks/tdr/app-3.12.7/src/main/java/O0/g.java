package O0;

import J0.v;
import M0.C1466a;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f9376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f9379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f9380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f9381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f9386k;

    /* JADX INFO: compiled from: DataSpec.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f9387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f9388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f9390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f9391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f9392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f9393g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f9394h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9395i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f9396j;

        public g a() {
            C1466a.j(this.f9387a, "The uri must be set.");
            return new g(this.f9387a, this.f9388b, this.f9389c, this.f9390d, this.f9391e, this.f9392f, this.f9393g, this.f9394h, this.f9395i, this.f9396j);
        }

        public b b(int i10) {
            this.f9395i = i10;
            return this;
        }

        public b c(byte[] bArr) {
            this.f9390d = bArr;
            return this;
        }

        public b d(int i10) {
            this.f9389c = i10;
            return this;
        }

        public b e(Map<String, String> map) {
            this.f9391e = map;
            return this;
        }

        public b f(String str) {
            this.f9394h = str;
            return this;
        }

        public b g(long j10) {
            this.f9392f = j10;
            return this;
        }

        public b h(Uri uri) {
            this.f9387a = uri;
            return this;
        }

        public b i(String str) {
            this.f9387a = Uri.parse(str);
            return this;
        }

        public b() {
            this.f9389c = 1;
            this.f9391e = Collections.EMPTY_MAP;
            this.f9393g = -1L;
        }

        private b(g gVar) {
            this.f9387a = gVar.f9376a;
            this.f9388b = gVar.f9377b;
            this.f9389c = gVar.f9378c;
            this.f9390d = gVar.f9379d;
            this.f9391e = gVar.f9380e;
            this.f9392f = gVar.f9382g;
            this.f9393g = gVar.f9383h;
            this.f9394h = gVar.f9384i;
            this.f9395i = gVar.f9385j;
            this.f9396j = gVar.f9386k;
        }
    }

    static {
        v.a("media3.datasource");
    }

    public static String c(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f9378c);
    }

    public boolean d(int i10) {
        return (this.f9385j & i10) == i10;
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f9376a + ", " + this.f9382g + ", " + this.f9383h + ", " + this.f9384i + ", " + this.f9385j + "]";
    }

    private g(Uri uri, long j10, int i10, byte[] bArr, Map<String, String> map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        C1466a.a(j13 >= 0);
        C1466a.a(j11 >= 0);
        C1466a.a(j12 > 0 || j12 == -1);
        this.f9376a = (Uri) C1466a.e(uri);
        this.f9377b = j10;
        this.f9378c = i10;
        this.f9379d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f9380e = Collections.unmodifiableMap(new HashMap(map));
        this.f9382g = j11;
        this.f9381f = j13;
        this.f9383h = j12;
        this.f9384i = str;
        this.f9385j = i11;
        this.f9386k = obj;
    }
}
