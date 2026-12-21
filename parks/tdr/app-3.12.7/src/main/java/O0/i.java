package O0;

import M0.C1466a;
import M0.G;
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
import p267u5.AbstractC5169o;
import p267u5.AbstractC5174u;
import p267u5.U;

/* JADX INFO: compiled from: DefaultHttpDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i extends O0.a implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f9415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f9416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l f9417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p254t5.n<String> f9418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f9419m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f9420n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f9421o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f9422p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9423q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9424r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f9425s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f9426t;

    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    public static final class b implements d.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f9428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p254t5.n<String> f9429c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f9430d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f9433g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f9434h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f9435i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f9427a = new l();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9431e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9432f = 8000;

        @Override // O0.d.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i a() {
            i iVar = new i(this.f9430d, this.f9431e, this.f9432f, this.f9433g, this.f9434h, this.f9427a, this.f9429c, this.f9435i);
            o oVar = this.f9428b;
            if (oVar != null) {
                iVar.h(oVar);
            }
            return iVar;
        }

        public b c(String str) {
            this.f9430d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    static class c extends AbstractC5169o<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<String>> f9436a;

        public c(Map<String, List<String>> map) {
            this.f9436a = map;
        }

        public static /* synthetic */ boolean f(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean g(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p267u5.AbstractC5170p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, List<String>> a() {
            return this.f9436a;
        }

        @Override // p267u5.AbstractC5169o, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.c(obj);
        }

        @Override // p267u5.AbstractC5169o, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return U.b(super.entrySet(), new p254t5.n() { // from class: O0.j
                @Override // p254t5.n
                public final boolean apply(Object obj) {
                    return i.c.f((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.d(obj);
        }

        @Override // p267u5.AbstractC5169o, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.e();
        }

        @Override // p267u5.AbstractC5169o, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // p267u5.AbstractC5169o, java.util.Map
        public Set<String> keySet() {
            return U.b(super.keySet(), new p254t5.n() { // from class: O0.k
                @Override // p254t5.n
                public final boolean apply(Object obj) {
                    return i.c.g((String) obj);
                }
            });
        }

        @Override // p267u5.AbstractC5169o, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    private int A(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f9425s;
        if (j10 != -1) {
            long j11 = j10 - this.f9426t;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) G.h(this.f9422p)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f9426t += (long) i12;
        p(i12);
        return i12;
    }

    private void B(long j10, g gVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) G.h(this.f9422p)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), gVar, 2000, 1);
            }
            if (i10 == -1) {
                throw new HttpDataSource$HttpDataSourceException(gVar, 2008, 1);
            }
            j10 -= (long) i10;
            p(i10);
        }
    }

    private void t() {
        HttpURLConnection httpURLConnection = this.f9421o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                M0.m.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f9421o = null;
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
            if (this.f9411e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f9412f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new HttpDataSource$HttpDataSourceException(e10, gVar, 2001, 1);
                }
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", gVar, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new HttpDataSource$HttpDataSourceException(e11, gVar, 2001, 1);
        }
    }

    private static boolean v(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection w(g gVar) throws IOException {
        URL url = new URL(gVar.f9376a.toString());
        int i10 = gVar.f9378c;
        byte[] bArr = gVar.f9379d;
        long j10 = gVar.f9382g;
        long j11 = gVar.f9383h;
        int i11 = 1;
        boolean zD = gVar.d(1);
        if (!this.f9411e && !this.f9412f && !this.f9419m) {
            return x(url, i10, bArr, j10, j11, zD, true, gVar.f9380e);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i13), gVar, 2001, 1);
            }
            HttpURLConnection httpURLConnectionX = x(url, i10, bArr, j10, j11, zD, false, gVar.f9380e);
            int responseCode = httpURLConnectionX.getResponseCode();
            String headerField = httpURLConnectionX.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionX.disconnect();
                url = u(url, headerField, gVar);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionX;
                }
                httpURLConnectionX.disconnect();
                if (!this.f9419m || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = u(url, headerField, gVar);
            }
            i12 = i13;
            i11 = 1;
        }
    }

    private HttpURLConnection x(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionZ = z(url);
        httpURLConnectionZ.setConnectTimeout(this.f9413g);
        httpURLConnectionZ.setReadTimeout(this.f9414h);
        HashMap map2 = new HashMap();
        l lVar = this.f9416j;
        if (lVar != null) {
            map2.putAll(lVar.a());
        }
        map2.putAll(this.f9417k.a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionZ.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = m.a(j10, j11);
        if (strA != null) {
            httpURLConnectionZ.setRequestProperty("Range", strA);
        }
        String str = this.f9415i;
        if (str != null) {
            httpURLConnectionZ.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionZ.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionZ.setInstanceFollowRedirects(z11);
        httpURLConnectionZ.setDoOutput(bArr != null);
        httpURLConnectionZ.setRequestMethod(g.c(i10));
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

    private static void y(HttpURLConnection httpURLConnection, long j10) {
        if (httpURLConnection == null || G.f7399a > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) C1466a.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws HttpDataSource$HttpDataSourceException {
        try {
            return A(bArr, i10, i11);
        } catch (IOException e10) {
            throw HttpDataSource$HttpDataSourceException.c(e10, (g) G.h(this.f9420n), 2);
        }
    }

    @Override // O0.d
    public void close() throws HttpDataSource$HttpDataSourceException {
        try {
            InputStream inputStream = this.f9422p;
            if (inputStream != null) {
                long j10 = this.f9425s;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f9426t;
                }
                y(this.f9421o, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new HttpDataSource$HttpDataSourceException(e10, (g) G.h(this.f9420n), 2000, 3);
                }
            }
            this.f9422p = null;
            t();
            if (this.f9423q) {
                this.f9423q = false;
                q();
            }
        } catch (Throwable th) {
            this.f9422p = null;
            t();
            if (this.f9423q) {
                this.f9423q = false;
                q();
            }
            throw th;
        }
    }

    @Override // O0.d
    public Map<String, List<String>> e() {
        HttpURLConnection httpURLConnection = this.f9421o;
        return httpURLConnection == null ? AbstractC5174u.k() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // O0.d
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f9421o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // O0.d
    public long i(final g gVar) throws HttpDataSource$HttpDataSourceException {
        byte[] bArrB;
        this.f9420n = gVar;
        long j10 = 0;
        this.f9426t = 0L;
        this.f9425s = 0L;
        r(gVar);
        try {
            HttpURLConnection httpURLConnectionW = w(gVar);
            this.f9421o = httpURLConnectionW;
            this.f9424r = httpURLConnectionW.getResponseCode();
            String responseMessage = httpURLConnectionW.getResponseMessage();
            int i10 = this.f9424r;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionW.getHeaderFields();
                if (this.f9424r == 416) {
                    if (gVar.f9382g == m.c(httpURLConnectionW.getHeaderField("Content-Range"))) {
                        this.f9423q = true;
                        s(gVar);
                        long j11 = gVar.f9383h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionW.getErrorStream();
                try {
                    bArrB = errorStream != null ? p280v5.a.b(errorStream) : G.f7404f;
                } catch (IOException unused) {
                    bArrB = G.f7404f;
                }
                byte[] bArr = bArrB;
                t();
                throw new HttpDataSource$InvalidResponseCodeException(this.f9424r, responseMessage, this.f9424r == 416 ? new DataSourceException(2008) : null, headerFields, gVar, bArr);
            }
            final String contentType = httpURLConnectionW.getContentType();
            p254t5.n<String> nVar = this.f9418l;
            if (nVar != null && !nVar.apply(contentType)) {
                t();
                throw new HttpDataSource$HttpDataSourceException(contentType, gVar) { // from class: androidx.media3.datasource.HttpDataSource$InvalidContentTypeException

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final String f19296d;

                    {
                        super("Invalid content type: " + contentType, gVar, 2003, 1);
                        this.f19296d = contentType;
                    }
                };
            }
            if (this.f9424r == 200) {
                long j12 = gVar.f9382g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zV = v(httpURLConnectionW);
            if (zV) {
                this.f9425s = gVar.f9383h;
            } else {
                long j13 = gVar.f9383h;
                if (j13 != -1) {
                    this.f9425s = j13;
                } else {
                    long jB = m.b(httpURLConnectionW.getHeaderField("Content-Length"), httpURLConnectionW.getHeaderField("Content-Range"));
                    this.f9425s = jB != -1 ? jB - j10 : -1L;
                }
            }
            try {
                this.f9422p = httpURLConnectionW.getInputStream();
                if (zV) {
                    this.f9422p = new GZIPInputStream(this.f9422p);
                }
                this.f9423q = true;
                s(gVar);
                try {
                    B(j10, gVar);
                    return this.f9425s;
                } catch (IOException e10) {
                    t();
                    if (e10 instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e10);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e10, gVar, 2000, 1);
                }
            } catch (IOException e11) {
                t();
                throw new HttpDataSource$HttpDataSourceException(e11, gVar, 2000, 1);
            }
        } catch (IOException e12) {
            t();
            throw HttpDataSource$HttpDataSourceException.c(e12, gVar, 1);
        }
    }

    HttpURLConnection z(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    private i(String str, int i10, int i11, boolean z10, boolean z11, l lVar, p254t5.n<String> nVar, boolean z12) {
        super(true);
        this.f9415i = str;
        this.f9413g = i10;
        this.f9414h = i11;
        this.f9411e = z10;
        this.f9412f = z11;
        if (z10 && z11) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f9416j = lVar;
        this.f9418l = nVar;
        this.f9417k = new l();
        this.f9419m = z12;
    }
}
