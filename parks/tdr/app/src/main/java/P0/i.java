package P0;

import N0.C0574a;
import N0.G;
import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import v5.U;
import v5.u;

/* JADX INFO: compiled from: DefaultHttpDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends P0.a implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f3675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l f3676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final u5.n<String> f3677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f3678m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f3679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f3680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f3681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3683r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f3684s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3685t;

    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    public static final class b implements d.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f3687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u5.n<String> f3688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3689d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f3692g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f3693h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f3694i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f3686a = new l();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3690e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3691f = 8000;

        @Override // P0.d.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i a() {
            i iVar = new i(this.f3689d, this.f3690e, this.f3691f, this.f3692g, this.f3693h, this.f3686a, this.f3688c, this.f3694i);
            o oVar = this.f3687b;
            if (oVar != null) {
                iVar.d(oVar);
            }
            return iVar;
        }

        public b c(String str) {
            this.f3689d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    static class c extends v5.o<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<String>> f3695a;

        public c(Map<String, List<String>> map) {
            this.f3695a = map;
        }

        public static /* synthetic */ boolean f(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean g(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, List<String>> a() {
            return this.f3695a;
        }

        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        public boolean containsValue(Object obj) {
            return super.c(obj);
        }

        public Set<Map.Entry<String, List<String>>> entrySet() {
            return U.b(super.entrySet(), new u5.n() { // from class: P0.j
                public final boolean apply(Object obj) {
                    return i.c.f((Map.Entry) obj);
                }
            });
        }

        public boolean equals(Object obj) {
            return obj != null && super.d(obj);
        }

        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        public int hashCode() {
            return super.e();
        }

        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey((Object) null));
        }

        public Set<String> keySet() {
            return U.b(super.keySet(), new u5.n() { // from class: P0.k
                public final boolean apply(Object obj) {
                    return i.c.g((String) obj);
                }
            });
        }

        public int size() {
            return super.size() - (super.containsKey((Object) null) ? 1 : 0);
        }
    }

    private int A(byte[] bArr, int i5, int i6) throws IOException {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f3684s;
        if (j5 != -1) {
            long j6 = j5 - this.f3685t;
            if (j6 == 0) {
                return -1;
            }
            i6 = (int) Math.min(i6, j6);
        }
        int i7 = ((InputStream) G.h(this.f3681p)).read(bArr, i5, i6);
        if (i7 == -1) {
            return -1;
        }
        this.f3685t += (long) i7;
        p(i7);
        return i7;
    }

    private void B(long j5, g gVar) throws IOException {
        if (j5 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j5 > 0) {
            int i5 = ((InputStream) G.h(this.f3681p)).read(bArr, 0, (int) Math.min(j5, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), gVar, 2000, 1);
            }
            if (i5 == -1) {
                throw new HttpDataSource$HttpDataSourceException(gVar, 2008, 1);
            }
            j5 -= (long) i5;
            p(i5);
        }
    }

    private void t() {
        HttpURLConnection httpURLConnection = this.f3680o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e5) {
                N0.m.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e5);
            }
            this.f3680o = null;
        }
    }

    private URL u(URL url, String str, g gVar) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", gVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException("Unsupported protocol redirect: " + protocol, gVar, 2001, 1);
            }
            if (this.f3670e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f3671f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e5) {
                    throw new HttpDataSource$HttpDataSourceException(e5, gVar, 2001, 1);
                }
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", gVar, 2001, 1);
        } catch (MalformedURLException e6) {
            throw new HttpDataSource$HttpDataSourceException(e6, gVar, 2001, 1);
        }
    }

    private static boolean v(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection w(g gVar) throws IOException {
        URL url = new URL(gVar.f3635a.toString());
        int i5 = gVar.f3637c;
        byte[] bArr = gVar.f3638d;
        long j5 = gVar.f3641g;
        long j6 = gVar.f3642h;
        int i6 = 1;
        boolean zD = gVar.d(1);
        if (!this.f3670e && !this.f3671f && !this.f3678m) {
            return x(url, i5, bArr, j5, j6, zD, true, gVar.f3639e);
        }
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            if (i7 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i8), gVar, 2001, 1);
            }
            HttpURLConnection httpURLConnectionX = x(url, i5, bArr, j5, j6, zD, false, gVar.f3639e);
            int responseCode = httpURLConnectionX.getResponseCode();
            String headerField = httpURLConnectionX.getHeaderField("Location");
            if ((i5 == i6 || i5 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionX.disconnect();
                url = u(url, headerField, gVar);
            } else {
                if (i5 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionX;
                }
                httpURLConnectionX.disconnect();
                if (!this.f3678m || responseCode != 302) {
                    bArr = null;
                    i5 = 1;
                }
                url = u(url, headerField, gVar);
            }
            i7 = i8;
            i6 = 1;
        }
    }

    private HttpURLConnection x(URL url, int i5, byte[] bArr, long j5, long j6, boolean z4, boolean z5, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionZ = z(url);
        httpURLConnectionZ.setConnectTimeout(this.f3672g);
        httpURLConnectionZ.setReadTimeout(this.f3673h);
        HashMap map2 = new HashMap();
        l lVar = this.f3675j;
        if (lVar != null) {
            map2.putAll(lVar.a());
        }
        map2.putAll(this.f3676k.a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionZ.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = m.a(j5, j6);
        if (strA != null) {
            httpURLConnectionZ.setRequestProperty("Range", strA);
        }
        String str = this.f3674i;
        if (str != null) {
            httpURLConnectionZ.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionZ.setRequestProperty("Accept-Encoding", z4 ? "gzip" : "identity");
        httpURLConnectionZ.setInstanceFollowRedirects(z5);
        httpURLConnectionZ.setDoOutput(bArr != null);
        httpURLConnectionZ.setRequestMethod(g.c(i5));
        if (bArr == null) {
            httpURLConnectionZ.connect();
            return httpURLConnectionZ;
        }
        httpURLConnectionZ.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionZ.connect();
        OutputStream outputStream = httpURLConnectionZ.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionZ;
    }

    private static void y(HttpURLConnection httpURLConnection, long j5) {
        if (httpURLConnection == null || G.f3052a > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j5 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j5 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) C0574a.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws HttpDataSource$HttpDataSourceException {
        try {
            return A(bArr, i5, i6);
        } catch (IOException e5) {
            throw HttpDataSource$HttpDataSourceException.c(e5, (g) G.h(this.f3679n), 2);
        }
    }

    @Override // P0.d
    public void close() throws HttpDataSource$HttpDataSourceException {
        try {
            InputStream inputStream = this.f3681p;
            if (inputStream != null) {
                long j5 = this.f3684s;
                long j6 = -1;
                if (j5 != -1) {
                    j6 = j5 - this.f3685t;
                }
                y(this.f3680o, j6);
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    throw new HttpDataSource$HttpDataSourceException(e5, (g) G.h(this.f3679n), 2000, 3);
                }
            }
            this.f3681p = null;
            t();
            if (this.f3682q) {
                this.f3682q = false;
                q();
            }
        } catch (Throwable th) {
            this.f3681p = null;
            t();
            if (this.f3682q) {
                this.f3682q = false;
                q();
            }
            throw th;
        }
    }

    @Override // P0.d
    public Map<String, List<String>> f() {
        HttpURLConnection httpURLConnection = this.f3680o;
        return httpURLConnection == null ? u.l() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // P0.d
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f3680o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // P0.d
    public long h(final g gVar) throws HttpDataSource$HttpDataSourceException {
        byte[] bArrB;
        this.f3679n = gVar;
        long j5 = 0;
        this.f3685t = 0L;
        this.f3684s = 0L;
        r(gVar);
        try {
            HttpURLConnection httpURLConnectionW = w(gVar);
            this.f3680o = httpURLConnectionW;
            this.f3683r = httpURLConnectionW.getResponseCode();
            String responseMessage = httpURLConnectionW.getResponseMessage();
            int i5 = this.f3683r;
            if (i5 < 200 || i5 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionW.getHeaderFields();
                if (this.f3683r == 416) {
                    if (gVar.f3641g == m.c(httpURLConnectionW.getHeaderField("Content-Range"))) {
                        this.f3682q = true;
                        s(gVar);
                        long j6 = gVar.f3642h;
                        if (j6 != -1) {
                            return j6;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionW.getErrorStream();
                try {
                    bArrB = errorStream != null ? w5.a.b(errorStream) : G.f3057f;
                } catch (IOException unused) {
                    bArrB = G.f3057f;
                }
                byte[] bArr = bArrB;
                t();
                throw new HttpDataSource$InvalidResponseCodeException(this.f3683r, responseMessage, this.f3683r == 416 ? new DataSourceException(2008) : null, headerFields, gVar, bArr);
            }
            final String contentType = httpURLConnectionW.getContentType();
            u5.n<String> nVar = this.f3677l;
            if (nVar != null && !nVar.apply(contentType)) {
                t();
                throw new HttpDataSource$HttpDataSourceException(contentType, gVar) { // from class: androidx.media3.datasource.HttpDataSource$InvalidContentTypeException

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final String f9944d;

                    {
                        super("Invalid content type: " + contentType, gVar, 2003, 1);
                        this.f9944d = contentType;
                    }
                };
            }
            if (this.f3683r == 200) {
                long j7 = gVar.f3641g;
                if (j7 != 0) {
                    j5 = j7;
                }
            }
            boolean zV = v(httpURLConnectionW);
            if (zV) {
                this.f3684s = gVar.f3642h;
            } else {
                long j8 = gVar.f3642h;
                if (j8 != -1) {
                    this.f3684s = j8;
                } else {
                    long jB = m.b(httpURLConnectionW.getHeaderField("Content-Length"), httpURLConnectionW.getHeaderField("Content-Range"));
                    this.f3684s = jB != -1 ? jB - j5 : -1L;
                }
            }
            try {
                this.f3681p = httpURLConnectionW.getInputStream();
                if (zV) {
                    this.f3681p = new GZIPInputStream(this.f3681p);
                }
                this.f3682q = true;
                s(gVar);
                try {
                    B(j5, gVar);
                    return this.f3684s;
                } catch (IOException e5) {
                    t();
                    if (e5 instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e5);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e5, gVar, 2000, 1);
                }
            } catch (IOException e6) {
                t();
                throw new HttpDataSource$HttpDataSourceException(e6, gVar, 2000, 1);
            }
        } catch (IOException e7) {
            t();
            throw HttpDataSource$HttpDataSourceException.c(e7, gVar, 1);
        }
    }

    HttpURLConnection z(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    private i(String str, int i5, int i6, boolean z4, boolean z5, l lVar, u5.n<String> nVar, boolean z6) {
        super(true);
        this.f3674i = str;
        this.f3672g = i5;
        this.f3673h = i6;
        this.f3670e = z4;
        this.f3671f = z5;
        if (z4 && z5) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f3675j = lVar;
        this.f3677l = nVar;
        this.f3676k = new l();
        this.f3678m = z6;
    }
}
