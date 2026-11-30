package j6;

import android.net.TrafficStats;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.i0;
import com.google.common.collect.t2;
import com.google.common.collect.x0;
import h6.q0;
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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class l extends j6.b implements f {
    private final boolean e;
    private final boolean f;
    private final int g;
    private final int h;
    private final String i;
    private final t j;
    private final t k;
    private final com.google.common.base.t<String> l;
    private final boolean m;
    private j n;
    private HttpURLConnection o;
    private InputStream p;
    private boolean q;
    private int r;
    private long s;
    private long t;

    public static final class b implements f.a {
        private x b;
        private com.google.common.base.t<String> c;
        private String d;
        private boolean g;
        private boolean h;
        private boolean i;
        private final t a = new t();
        private int e = 8000;
        private int f = 8000;

        @Override // j6.f.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createDataSource() {
            l lVar = new l(this.d, this.e, this.f, this.g, this.h, this.a, this.c, this.i);
            x xVar = this.b;
            if (xVar != null) {
                lVar.a(xVar);
            }
            return lVar;
        }

        public b b(boolean z) {
            this.g = z;
            return this;
        }

        public b c(int i) {
            this.e = i;
            return this;
        }

        public b d(Map<String, String> map) {
            this.a.a(map);
            return this;
        }

        public b e(int i) {
            this.f = i;
            return this;
        }

        public b f(String str) {
            this.d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends i0<String, List<String>> {
        private final Map<String, List<String>> a;

        public c(Map<String, List<String>> map) {
            this.a = map;
        }

        public static /* synthetic */ boolean j(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean k(String str) {
            return str != null;
        }

        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        public boolean containsValue(Object obj) {
            return super.standardContainsValue(obj);
        }

        public Set<Map.Entry<String, List<String>>> entrySet() {
            return t2.b(super.entrySet(), new com.google.common.base.t() { // from class: j6.m
                public final boolean apply(Object obj) {
                    return l.c.j((Map.Entry) obj);
                }
            });
        }

        public boolean equals(Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        public int hashCode() {
            return super.standardHashCode();
        }

        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey((Object) null));
        }

        public Set<String> keySet() {
            return t2.b(super.keySet(), new com.google.common.base.t() { // from class: j6.n
                public final boolean apply(Object obj) {
                    return l.c.k((String) obj);
                }
            });
        }

        public int size() {
            return super.size() - (super.containsKey((Object) null) ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public Map<String, List<String>> delegate() {
            return this.a;
        }

        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }
    }

    private void j() {
        HttpURLConnection httpURLConnection = this.o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                h6.t.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    private static long k() {
        return Thread.currentThread().getId();
    }

    private URL l(URL url, String str, j jVar) throws q {
        if (str == null) {
            throw new q("Null location redirect", jVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new q("Unsupported protocol redirect: " + protocol, jVar, 2001, 1);
            }
            if (this.e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e) {
                    throw new q(e, jVar, 2001, 1);
                }
            }
            throw new q("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", jVar, 2001, 1);
        } catch (MalformedURLException e2) {
            throw new q(e2, jVar, 2001, 1);
        }
    }

    private static boolean m(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection n(j jVar) throws IOException {
        URL url = new URL(jVar.a.toString());
        int i = jVar.c;
        byte[] bArr = jVar.d;
        long j = jVar.g;
        long j2 = jVar.h;
        int i2 = 1;
        boolean zD = jVar.d(1);
        if (!this.e && !this.f && !this.m) {
            return o(url, i, bArr, j, j2, zD, true, jVar.e);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new q(new NoRouteToHostException("Too many redirects: " + i4), jVar, 2001, 1);
            }
            HttpURLConnection httpURLConnectionO = o(url, i, bArr, j, j2, zD, false, jVar.e);
            int responseCode = httpURLConnectionO.getResponseCode();
            String headerField = httpURLConnectionO.getHeaderField(com.disney.wdpro.analytics.f.ACTION_TRACK_LOCATION);
            if ((i == i2 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionO.disconnect();
                url = l(url, headerField, jVar);
            } else {
                if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionO;
                }
                httpURLConnectionO.disconnect();
                if (!this.m || responseCode != 302) {
                    bArr = null;
                    i = 1;
                }
                url = l(url, headerField, jVar);
            }
            i3 = i4;
            i2 = 1;
        }
    }

    private HttpURLConnection o(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionP = p(url);
        httpURLConnectionP.setConnectTimeout(this.g);
        httpURLConnectionP.setReadTimeout(this.h);
        HashMap map2 = new HashMap();
        t tVar = this.j;
        if (tVar != null) {
            map2.putAll(tVar.b());
        }
        map2.putAll(this.k.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionP.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = u.a(j, j2);
        if (strA != null) {
            httpURLConnectionP.setRequestProperty("Range", strA);
        }
        String str = this.i;
        if (str != null) {
            httpURLConnectionP.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionP.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnectionP.setInstanceFollowRedirects(z2);
        httpURLConnectionP.setDoOutput(bArr != null);
        httpURLConnectionP.setRequestMethod(j.c(i));
        if (bArr == null) {
            httpURLConnectionP.connect();
            return httpURLConnectionP;
        }
        httpURLConnectionP.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionP.connect();
        OutputStream outputStream = httpURLConnectionP.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionP;
    }

    private int q(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.s;
        if (j != -1) {
            long j2 = j - this.t;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) q0.i(this.p)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.t += (long) i3;
        f(i3);
        return i3;
    }

    private void r(long j, j jVar) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT];
        while (j > 0) {
            int i = ((InputStream) q0.i(this.p)).read(bArr, 0, (int) Math.min(j, RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT));
            if (Thread.currentThread().isInterrupted()) {
                throw new q(new InterruptedIOException(), jVar, 2000, 1);
            }
            if (i == -1) {
                throw new q(jVar, 2008, 1);
            }
            j -= (long) i;
            f(i);
        }
    }

    @Override // j6.f
    public long b(j jVar) throws q {
        byte[] bArrB;
        this.n = jVar;
        long j = 0;
        this.t = 0L;
        this.s = 0L;
        h(jVar);
        try {
            TrafficStats.setThreadStatsTag((int) k());
            HttpURLConnection httpURLConnectionN = n(jVar);
            this.o = httpURLConnectionN;
            this.r = httpURLConnectionN.getResponseCode();
            String responseMessage = httpURLConnectionN.getResponseMessage();
            int i = this.r;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionN.getHeaderFields();
                if (this.r == 416) {
                    if (jVar.g == u.c(httpURLConnectionN.getHeaderField("Content-Range"))) {
                        this.q = true;
                        i(jVar);
                        long j2 = jVar.h;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionN.getErrorStream();
                try {
                    bArrB = errorStream != null ? ja0.c.b(errorStream) : q0.f;
                } catch (IOException unused) {
                    bArrB = q0.f;
                }
                byte[] bArr = bArrB;
                j();
                throw new s(this.r, responseMessage, this.r == 416 ? new g(2008) : null, headerFields, jVar, bArr);
            }
            String contentType = httpURLConnectionN.getContentType();
            com.google.common.base.t<String> tVar = this.l;
            if (tVar != null && !tVar.apply(contentType)) {
                j();
                throw new r(contentType, jVar);
            }
            if (this.r == 200) {
                long j3 = jVar.g;
                if (j3 != 0) {
                    j = j3;
                }
            }
            boolean zM = m(httpURLConnectionN);
            if (zM) {
                this.s = jVar.h;
            } else {
                long j4 = jVar.h;
                if (j4 != -1) {
                    this.s = j4;
                } else {
                    long jB = u.b(httpURLConnectionN.getHeaderField("Content-Length"), httpURLConnectionN.getHeaderField("Content-Range"));
                    this.s = jB != -1 ? jB - j : -1L;
                }
            }
            try {
                this.p = httpURLConnectionN.getInputStream();
                if (zM) {
                    this.p = new GZIPInputStream(this.p);
                }
                this.q = true;
                i(jVar);
                try {
                    r(j, jVar);
                    return this.s;
                } catch (IOException e) {
                    j();
                    if (e instanceof q) {
                        throw ((q) e);
                    }
                    throw new q(e, jVar, 2000, 1);
                }
            } catch (IOException e2) {
                j();
                throw new q(e2, jVar, 2000, 1);
            }
        } catch (IOException e3) {
            j();
            throw q.b(e3, jVar, 1);
        }
    }

    @Override // j6.f
    public void close() throws q {
        try {
            InputStream inputStream = this.p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new q(e, (j) q0.i(this.n), 2000, 3);
                }
            }
            this.p = null;
            j();
            if (this.q) {
                this.q = false;
                g();
            }
            this.o = null;
            this.n = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            this.p = null;
            j();
            if (this.q) {
                this.q = false;
                g();
            }
            this.o = null;
            this.n = null;
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    @Override // j6.f
    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.o;
        return httpURLConnection == null ? x0.p() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // j6.f
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        j jVar = this.n;
        if (jVar != null) {
            return jVar.a;
        }
        return null;
    }

    HttpURLConnection p(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) throws q {
        try {
            return q(bArr, i, i2);
        } catch (IOException e) {
            throw q.b(e, (j) q0.i(this.n), 2);
        }
    }

    private l(String str, int i, int i2, boolean z, boolean z2, t tVar, com.google.common.base.t<String> tVar2, boolean z3) {
        super(true);
        this.i = str;
        this.g = i;
        this.h = i2;
        this.e = z;
        this.f = z2;
        if (z && z2) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.j = tVar;
        this.l = tVar2;
        this.k = new t();
        this.m = z3;
    }
}
