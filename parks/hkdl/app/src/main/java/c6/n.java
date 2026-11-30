package c6;

import android.net.TrafficStats;
import android.net.Uri;
import com.google.common.collect.l0;
import com.google.common.collect.u1;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n extends c6.b implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f10934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f10935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f10936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f10937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f10938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f10939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f10940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.common.base.q<String> f10941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f10942m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f10943n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f10944o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f10945p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10946q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10947r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f10948s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f10949t;

    public static final class b implements g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d0 f10951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.common.base.q<String> f10952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f10953d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f10956g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f10957h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f10958i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f10950a = new v();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10954e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10955f = 8000;

        @Override // c6.g.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createDataSource() {
            n nVar = new n(this.f10953d, this.f10954e, this.f10955f, this.f10956g, this.f10957h, this.f10950a, this.f10952c, this.f10958i);
            d0 d0Var = this.f10951b;
            if (d0Var != null) {
                nVar.addTransferListener(d0Var);
            }
            return nVar;
        }

        public b b(boolean z6) {
            this.f10956g = z6;
            return this;
        }

        public b c(int i6) {
            this.f10954e = i6;
            return this;
        }

        public b d(Map<String, String> map) {
            this.f10950a.a(map);
            return this;
        }

        public b e(int i6) {
            this.f10955f = i6;
            return this;
        }

        public b f(d0 d0Var) {
            this.f10951b = d0Var;
            return this;
        }

        public b g(String str) {
            this.f10953d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends com.google.common.collect.z<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<String>> f10959a;

        public c(Map<String, List<String>> map) {
            this.f10959a = map;
        }

        public static /* synthetic */ boolean o(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean p(String str) {
            return str != null;
        }

        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        public boolean containsValue(Object obj) {
            return super.j(obj);
        }

        public Set<Map.Entry<String, List<String>>> entrySet() {
            return u1.b(super.entrySet(), new com.google.common.base.q() { // from class: c6.o
                public final boolean apply(Object obj) {
                    return n.c.o((Map.Entry) obj);
                }
            });
        }

        public boolean equals(Object obj) {
            return obj != null && super.m(obj);
        }

        public int hashCode() {
            return super.n();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map<String, List<String>> h() {
            return this.f10959a;
        }

        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey((Object) null));
        }

        public Set<String> keySet() {
            return u1.b(super.keySet(), new com.google.common.base.q() { // from class: c6.p
                public final boolean apply(Object obj) {
                    return n.c.p((String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        public int size() {
            return super.size() - (super.containsKey((Object) null) ? 1 : 0);
        }
    }

    private int B(byte[] bArr, int i6, int i7) throws IOException {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f10948s;
        if (j6 != -1) {
            long j7 = j6 - this.f10949t;
            if (j7 == 0) {
                return -1;
            }
            i7 = (int) Math.min(i7, j7);
        }
        int i8 = ((InputStream) t0.i(this.f10945p)).read(bArr, i6, i7);
        if (i8 == -1) {
            return -1;
        }
        this.f10949t += (long) i8;
        q(i8);
        return i8;
    }

    private void C(long j6, k kVar) throws IOException {
        if (j6 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j6 > 0) {
            int i6 = ((InputStream) t0.i(this.f10945p)).read(bArr, 0, (int) Math.min(j6, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new s(new InterruptedIOException(), kVar, 2000, 1);
            }
            if (i6 == -1) {
                throw new s(kVar, 2008, 1);
            }
            j6 -= (long) i6;
            q(i6);
        }
    }

    private void u() {
        HttpURLConnection httpURLConnection = this.f10944o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e7) {
                z5.v.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e7);
            }
        }
    }

    private static long v() {
        return Thread.currentThread().getId();
    }

    private URL w(URL url, String str, k kVar) throws s {
        if (str == null) {
            throw new s("Null location redirect", kVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new s("Unsupported protocol redirect: " + protocol, kVar, 2001, 1);
            }
            if (this.f10934e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f10935f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e7) {
                    throw new s(e7, kVar, 2001, 1);
                }
            }
            throw new s("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", kVar, 2001, 1);
        } catch (MalformedURLException e8) {
            throw new s(e8, kVar, 2001, 1);
        }
    }

    private static boolean x(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection y(k kVar) throws IOException {
        URL url = new URL(kVar.f10896a.toString());
        int i6 = kVar.f10898c;
        byte[] bArr = kVar.f10899d;
        long j6 = kVar.f10902g;
        long j7 = kVar.f10903h;
        int i7 = 1;
        boolean zD = kVar.d(1);
        if (!this.f10934e && !this.f10935f && !this.f10942m) {
            return z(url, i6, bArr, j6, j7, zD, true, kVar.f10900e);
        }
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            if (i8 > 20) {
                throw new s(new NoRouteToHostException("Too many redirects: " + i9), kVar, 2001, 1);
            }
            HttpURLConnection httpURLConnectionZ = z(url, i6, bArr, j6, j7, zD, false, kVar.f10900e);
            int responseCode = httpURLConnectionZ.getResponseCode();
            String headerField = httpURLConnectionZ.getHeaderField("Location");
            if ((i6 == i7 || i6 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionZ.disconnect();
                url = w(url, headerField, kVar);
            } else {
                if (i6 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionZ;
                }
                httpURLConnectionZ.disconnect();
                if (!this.f10942m || responseCode != 302) {
                    bArr = null;
                    i6 = 1;
                }
                url = w(url, headerField, kVar);
            }
            i8 = i9;
            i7 = 1;
        }
    }

    private HttpURLConnection z(URL url, int i6, byte[] bArr, long j6, long j7, boolean z6, boolean z7, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionA = A(url);
        httpURLConnectionA.setConnectTimeout(this.f10936g);
        httpURLConnectionA.setReadTimeout(this.f10937h);
        HashMap map2 = new HashMap();
        v vVar = this.f10939j;
        if (vVar != null) {
            map2.putAll(vVar.b());
        }
        map2.putAll(this.f10940k.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionA.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = w.a(j6, j7);
        if (strA != null) {
            httpURLConnectionA.setRequestProperty("Range", strA);
        }
        String str = this.f10938i;
        if (str != null) {
            httpURLConnectionA.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionA.setRequestProperty("Accept-Encoding", z6 ? "gzip" : "identity");
        httpURLConnectionA.setInstanceFollowRedirects(z7);
        httpURLConnectionA.setDoOutput(bArr != null);
        httpURLConnectionA.setRequestMethod(k.c(i6));
        if (bArr == null) {
            httpURLConnectionA.connect();
            return httpURLConnectionA;
        }
        httpURLConnectionA.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionA.connect();
        OutputStream outputStream = httpURLConnectionA.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionA;
    }

    HttpURLConnection A(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // c6.g
    public void close() throws s {
        try {
            InputStream inputStream = this.f10945p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e7) {
                    throw new s(e7, (k) t0.i(this.f10943n), 2000, 3);
                }
            }
            this.f10945p = null;
            u();
            if (this.f10946q) {
                this.f10946q = false;
                r();
            }
            this.f10944o = null;
            this.f10943n = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.f10945p = null;
            u();
            if (this.f10946q) {
                this.f10946q = false;
                r();
            }
            this.f10944o = null;
            this.f10943n = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    @Override // c6.g
    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f10944o;
        return httpURLConnection == null ? l0.n() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // c6.g
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f10944o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        k kVar = this.f10943n;
        if (kVar != null) {
            return kVar.f10896a;
        }
        return null;
    }

    @Override // c6.g
    public long open(k kVar) throws s {
        byte[] bArrB;
        this.f10943n = kVar;
        long j6 = 0;
        this.f10949t = 0L;
        this.f10948s = 0L;
        s(kVar);
        try {
            TrafficStats.setThreadStatsTag((int) v());
            HttpURLConnection httpURLConnectionY = y(kVar);
            this.f10944o = httpURLConnectionY;
            this.f10947r = httpURLConnectionY.getResponseCode();
            String responseMessage = httpURLConnectionY.getResponseMessage();
            int i6 = this.f10947r;
            if (i6 < 200 || i6 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionY.getHeaderFields();
                if (this.f10947r == 416) {
                    if (kVar.f10902g == w.c(httpURLConnectionY.getHeaderField("Content-Range"))) {
                        this.f10946q = true;
                        t(kVar);
                        long j7 = kVar.f10903h;
                        if (j7 != -1) {
                            return j7;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionY.getErrorStream();
                try {
                    bArrB = errorStream != null ? kb0.c.b(errorStream) : t0.f24896f;
                } catch (IOException unused) {
                    bArrB = t0.f24896f;
                }
                byte[] bArr = bArrB;
                u();
                throw new u(this.f10947r, responseMessage, this.f10947r == 416 ? new h(2008) : null, headerFields, kVar, bArr);
            }
            String contentType = httpURLConnectionY.getContentType();
            com.google.common.base.q<String> qVar = this.f10941l;
            if (qVar != null && !qVar.apply(contentType)) {
                u();
                throw new t(contentType, kVar);
            }
            if (this.f10947r == 200) {
                long j8 = kVar.f10902g;
                if (j8 != 0) {
                    j6 = j8;
                }
            }
            boolean zX = x(httpURLConnectionY);
            if (zX) {
                this.f10948s = kVar.f10903h;
            } else {
                long j9 = kVar.f10903h;
                if (j9 != -1) {
                    this.f10948s = j9;
                } else {
                    long jB = w.b(httpURLConnectionY.getHeaderField("Content-Length"), httpURLConnectionY.getHeaderField("Content-Range"));
                    this.f10948s = jB != -1 ? jB - j6 : -1L;
                }
            }
            try {
                this.f10945p = httpURLConnectionY.getInputStream();
                if (zX) {
                    this.f10945p = new GZIPInputStream(this.f10945p);
                }
                this.f10946q = true;
                t(kVar);
                try {
                    C(j6, kVar);
                    return this.f10948s;
                } catch (IOException e7) {
                    u();
                    if (e7 instanceof s) {
                        throw ((s) e7);
                    }
                    throw new s(e7, kVar, 2000, 1);
                }
            } catch (IOException e8) {
                u();
                throw new s(e8, kVar, 2000, 1);
            }
        } catch (IOException e9) {
            u();
            throw s.b(e9, kVar, 1);
        }
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws s {
        try {
            return B(bArr, i6, i7);
        } catch (IOException e7) {
            throw s.b(e7, (k) t0.i(this.f10943n), 2);
        }
    }

    private n(String str, int i6, int i7, boolean z6, boolean z7, v vVar, com.google.common.base.q<String> qVar, boolean z8) {
        super(true);
        this.f10938i = str;
        this.f10936g = i6;
        this.f10937h = i7;
        this.f10934e = z6;
        this.f10935f = z7;
        if (z6 && z7) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f10939j = vVar;
        this.f10941l = qVar;
        this.f10940k = new v();
        this.f10942m = z8;
    }
}
